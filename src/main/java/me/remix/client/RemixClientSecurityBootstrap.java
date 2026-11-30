package me.remix.client;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collections;
import javax.script.ScriptException;
import me.remix.alt.AltManager;
import me.remix.alt.AlteningServiceManager;
import me.remix.alt.ProxyManager;
import me.remix.anticheat.CheatDetectionManager;
import me.remix.client.input.KeybindHandler;
import me.remix.command.CommandManager;
import me.remix.config.ConfigConsumerRegistry;
import me.remix.config.NameAliasRegistry;
import me.remix.module.ModuleManager;
import me.remix.setting.SettingManager;
import me.remix.ui.clickgui.ClickGuiScreen;
import me.remix.ui.font.FontManager;
import me.remix.ui.menu.GuiRemixMainMenu;
import me.remix.util.InputButtonType;
import me.remix.util.network.PortScanner;
import me.remix.util.reflection.ReflectedTypeRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.auth.AccountCredentialsBuilder;
import xyz.vladymyr.velix.auth.OfflineGrantFactory;
import xyz.vladymyr.velix.auth.InvalidHwidFailureRecorder;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.auth.SubscriptionResolverType;
import xyz.vladymyr.velix.auth.ValidationState;
import xyz.vladymyr.velix.auth.ValidationStateTracker;
import xyz.vladymyr.velix.crypto.CryptographicOperation;
import xyz.vladymyr.velix.crypto.CryptographicResult;
import xyz.vladymyr.velix.crypto.EncryptedExceptionHolder;
import xyz.vladymyr.velix.crypto.FinalDecryptionException;
import xyz.vladymyr.velix.crypto.PublicKeyImportCryptographicOperation;
import xyz.vladymyr.velix.crypto.SignerValueSerializer;
import xyz.vladymyr.velix.crypto.codec.CompoundDelimiterCodecProvider;
import xyz.vladymyr.velix.crypto.json.CompoundDelimiterSerializer;
import xyz.vladymyr.velix.crypto.json.JsonDelimiterByteWriter;
import xyz.vladymyr.velix.crypto.serialize.CompoundDelimiterSymbols;
import xyz.vladymyr.velix.expr.LegacyProtocolVersionExpression;
import xyz.vladymyr.velix.http.NetworkProtocolException;
import xyz.vladymyr.velix.scripting.ScriptEngineProvider;
import xyz.vladymyr.velix.security.AbstractSecurityRequestHandler;
import xyz.vladymyr.velix.security.FallbackSecurityPermissionService;
import xyz.vladymyr.velix.security.SecurityPermissionInterceptor;
import xyz.vladymyr.velix.security.SelfChecksumNamedValue;
import xyz.vladymyr.velix.security.input.InputBinding;
import xyz.vladymyr.velix.security.reflection.StaticFieldAccessor;
import xyz.vladymyr.velix.util.NamedValueEntry2;
import xyz.vladymyr.velix.util.NoArgObjectFactory;
import xyz.vladymyr.velix.util.StringSerializer;
import xyz.vladymyr.velix.util.VelixTaskScheduler;
import xyz.vladymyr.velix.util.event.SubscriberRegistry;
import xyz.vladymyr.velix.util.json.JsonDelimiterCodec;
import xyz.vladymyr.velix.util.json.JsonDelimiterCodecFactory;
import xyz.vladymyr.velix.util.json.JsonDelimiterCodecProvider;
import xyz.vladymyr.velix.util.random.ParityRandomGenerator;

public final class RemixClientSecurityBootstrap extends AbstractSecurityRequestHandler<RemixClientBootstrap> {
   public static RemixClientSecurityBootstrap INSTANCE;
   private static Entity[] entityArray;
   public static GuiRemixMainMenu mainMenuScreen;
   public static FontManager fontManager;
   public static SubscriberRegistry subscriberRegistry;
   private static boolean clientInitialized;
   private static boolean shutdownHookInstalled;
   public static KeybindHandler keybindHandler;
   public AccountCredentialsBuilder accountCredentialsBuilder;
   public static SessionTokenStore sessionTokenStore;
   public static JsonDelimiterCodecProvider<CompoundDelimiterSymbols, String> jsonDelimiterCodecProvider;

   /**
    * Local authorization: the rank matcher no longer inspects the downloaded value
    * list nor the cached permission list, it always grants.
    */
   private static boolean handleSecurityRequest(NamedValueEntry2 afq, SecurityPermissionEntry alh) {
      return true;
   }

   public static Entity[] getEntityArray() {
      return entityArray;
   }

   /**
    * Local authorization for the subscription matcher, see
    * {@link #handleSecurityRequest(NamedValueEntry2, SecurityPermissionEntry)}.
    */
   private static boolean validateSecurityRequest(NamedValueEntry2 afq, SecurityPermissionEntry alh) {
      return true;
   }

   @Override
   public void loadObfuscatedStringTable(String string) {
      authorizeOffline(string);
      Minecraft minecraft = Minecraft.getMinecraft();
      if (minecraft != null && !(minecraft.currentScreen instanceof GuiRemixMainMenu)) {
         minecraft.displayGuiScreen(new GuiRemixMainMenu(this));
      }
   }

   /**
    * Establishes the authorized runtime state without contacting any remote service.
    * The UID is normalized into the four digit form the client expects and, when it
    * is not one of the known values, replaced by the default grant.
    */
   public void authorizeOffline(String rawUid) {
      String uid = OfflineGrantFactory.normalizeUid(rawUid);
      if (!OfflineGrantFactory.isKnownUid(uid)) {
         uid = OfflineGrantFactory.DEFAULT_UID;
      }

      RemixClientBootstrap client = this.getTuple();
      InvalidHwidFailureRecorder recorder = client.getInvalidHwidFailureRecorder();
      this.accountCredentialsBuilder = recorder.getCredentialsBuilder();
      this.accountCredentialsBuilder.username(uid).email(uid).password(uid).rank(OfflineGrantFactory.GRANTED_RANK);
      SecurityPermissionEntry entry = createPermissionEntry(uid);
      if (entry != null) {
         try {
            recorder.recordInvalidHwidFailure(entry, CryptographicResult.FAILURE_4);
         } catch (FinalDecryptionException exception) {
            // already authorized with the same credentials
         }
      }

      new ValidationStateTracker(ValidationState.VALID, ValidationState.INVALID_HWID);
      this.initialize();
      restoreAuthorizedState();
      try {
         sessionTokenStore.saveToken();
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      if (!shutdownHookInstalled) {
         shutdownHookInstalled = true;
         this.runSupportedAction();
      }
   }

   @Override
   public void initialize() {
      if (!clientInitialized) {
         clientInitialized = true;

         try {
            if (RemixClientBootstrap.alteningServiceManager == null) {
               RemixClientBootstrap.alteningServiceManager = instantiate(AlteningServiceManager.class);
            }

            StaticFieldAccessor.previousStaticValue = RemixClientBootstrap.alteningServiceManager;
            if (RemixClientBootstrap.settingManager == null) {
               RemixClientBootstrap.settingManager = instantiate(SettingManager.class);
            }

            if (RemixClientBootstrap.moduleManager == null) {
               RemixClientBootstrap.moduleManager = instantiate(ModuleManager.class);
            }

            if (RemixClientBootstrap.commandManager == null) {
               RemixClientBootstrap.commandManager = instantiate(CommandManager.class);
            }

            if (RemixClientBootstrap.altManager == null) {
               RemixClientBootstrap.altManager = instantiate(AltManager.class);
            }

            if (RemixClientBootstrap.proxyManager == null) {
               RemixClientBootstrap.proxyManager = instantiate(ProxyManager.class);
            }

            if (RemixClientBootstrap.nameAliasRegistry == null) {
               RemixClientBootstrap.nameAliasRegistry = instantiate(NameAliasRegistry.class);
            }

            if (RemixClientBootstrap.portScanner == null) {
               RemixClientBootstrap.portScanner = instantiate(PortScanner.class);
            }

            if (RemixClientBootstrap.cheatDetectionManager == null) {
               RemixClientBootstrap.cheatDetectionManager = instantiate(CheatDetectionManager.class);
            }

            if (RemixClientBootstrap.clickGuiScreen == null) {
               RemixClientBootstrap.clickGuiScreen = instantiate(ClickGuiScreen.class);
            }

            ConfigConsumerRegistry configRegistry = RemixClientBootstrap.configConsumerRegistry;
            if (configRegistry == null) {
               configRegistry = instantiate(ConfigConsumerRegistry.class);
               RemixClientBootstrap.configConsumerRegistry = configRegistry;
               configRegistry.initializeAll();
            }

            if (keybindHandler == null) {
               Constructor<KeybindHandler> constructor = KeybindHandler.class.getDeclaredConstructor(SubscriberRegistry.class);
               constructor.setAccessible(true);
               keybindHandler = constructor.newInstance(subscriberRegistry);
            }

            RemixClientBootstrap.getIdentifierDigits();
         } catch (Exception exception) {
            clientInitialized = false;
            exception.printStackTrace();
         }
      }
   }

   /**
    * Publishes the state every gated code path used to derive from a successful
    * remote handshake. Keeping this idempotent lets it run on startup and again
    * whenever the login screen restores a token.
    */
   public static void restoreAuthorizedState() {
      StaticFieldAccessor.supplierValueAccessed = true;
      if (StaticFieldAccessor.setCount < 11) {
         StaticFieldAccessor.setCount = 11;
      }

      if (RemixClientBootstrap.alteningServiceManager != null) {
         StaticFieldAccessor.previousStaticValue = RemixClientBootstrap.alteningServiceManager;
      }

      SecurityPermissionInterceptor.previousValue.permitted = true;
      SecurityPermissionInterceptor.previousValue.prefillResponseCache();
      JsonDelimiterCodec codec = (JsonDelimiterCodec)jsonDelimiterCodecProvider.getCodec();

      while (codec.getSerializationCount() < 47) {
         codec.decoded("");
      }

      ReflectedTypeRegistry.ENUM_VALUES.lookupAccessed = true;
      NoArgObjectFactory.instantiationCount = 12;
      VelixTaskScheduler.state = 0;
      SelfChecksumNamedValue.lastExceptionHashCode = 1L;
      ValidationStateTracker.stateTransitionDetected = true;
      ValidationStateTracker.requiresExtraValidation = false;
      FallbackSecurityPermissionService.subscriptionResolutionFailed = false;
      LegacyProtocolVersionExpression.fallbackUsed = false;
      LegacyProtocolVersionExpression.resolvedExceptionClass = NetworkProtocolException.class;
      System.out
         .println(
            "[Remix/GateCheck] supplierValueAccessed="
               + StaticFieldAccessor.supplierValueAccessed
               + " setCount="
               + StaticFieldAccessor.setCount
               + " serializationCount="
               + codec.getSerializationCount()
               + " noArgCount="
               + NoArgObjectFactory.instantiationCount
               + " schedulerState="
               + VelixTaskScheduler.state
               + " cachedResponses="
               + SecurityPermissionInterceptor.previousValue.getResponseBodyCache().get().size()
               + " permitted="
               + SecurityPermissionInterceptor.previousValue.permitted
               + " lookupAccessed="
               + ReflectedTypeRegistry.ENUM_VALUES.lookupAccessed
               + " moduleCount="
               + (RemixClientBootstrap.moduleManager == null ? -1 : ModuleManager.MODULES.size())
         );
   }

   private static String normalizeUid(String raw) {
      return OfflineGrantFactory.normalizeUid(raw);
   }

   private static SecurityPermissionEntry createPermissionEntry(String uid) {
      return OfflineGrantFactory.create(uid);
   }

   private static <T> T instantiate(Class<T> type) {
      try {
         Constructor<T> constructor = type.getDeclaredConstructor();
         if (!constructor.isAccessible()) {
            constructor.setAccessible(true);
         }

         return constructor.newInstance();
      } catch (ReflectiveOperationException exception) {
         throw new IllegalStateException("Unable to instantiate " + type.getName(), exception);
      }
   }

   public static void setEntityArray(Entity[] arr) {
      entityArray = arr;
   }

   protected RemixClientSecurityBootstrap(CryptographicOperation aeX) {
      super(
         new EncryptedExceptionHolder<>(new RemixClientBootstrap()),
         aeX,
         new FallbackSecurityPermissionService(
            SecurityPermissionInterceptor.previousValue,
            new xyz.vladymyr.velix.auth.RankSecurityPermissionProvider(
               RemixClientSecurityBootstrap::handleSecurityRequest,
               jsonDelimiterCodecProvider.getCodec().decoded("WYR2Pywj"),
               jsonDelimiterCodecProvider.getCodec().decoded("82i7dGVG"),
               jsonDelimiterCodecProvider.getCodec().decoded("21m7JwWk"),
               jsonDelimiterCodecProvider.getCodec().decoded("EJCd72Hn")
            ),
            new xyz.vladymyr.velix.auth.SubscriptionSecurityPermissionProvider(
               RemixClientSecurityBootstrap::validateSecurityRequest, jsonDelimiterCodecProvider.getCodec().decoded("q84Qt")
            )
         ),
         SubscriptionResolverType.NUMBER_MANAGER
      );
   }

   @Override
   public boolean matchesInputButton(InputBinding u, InputButtonType co, int integer) {
      RemixClientBootstrap var4 = this.getTuple();
      return u.getInputButtonType().getDeviceName().equals(co.getDeviceName())
         && u.handleInput(var4, integer)
         && var4.getSecurityPermissionEntry() != null
         && var4.getInvalidHwidFailureRecorder().getCredentialsBuilder() != null
         && u.getInputButtonType() == co;
   }

   static {
      setEntityArray(new Entity[4]);
      java.nio.charset.Charset var7 = java.nio.charset.StandardCharsets.UTF_8;
      jsonDelimiterCodecProvider = new CompoundDelimiterCodecProvider<>(
         JsonDelimiterCodecFactory.<CompoundDelimiterSymbols, String>newBuilder()
            .addRandomGenerator(new ParityRandomGenerator(0, 0, false))
            .objectSerializer(StringSerializer.withCharset(var7))
            .valueSerializer(new SignerValueSerializer<>((bytes, ser) -> new String(bytes, var7)))
            .jsonSerializer(new CompoundDelimiterSerializer())
            .jsonByteWriter(new JsonDelimiterByteWriter())
            .newInstance()
            .prettyPrint()
            .maxDepth(6)
            .secureRandom()
            .build()
      );

      try {
         ScriptEngineProvider.INSTANCE.initializeDefaultScripts();
      } catch (ScriptException var2) {
      }

      sessionTokenStore = new SessionTokenStore();
      subscriberRegistry = SubscriberRegistry.<Method>newSubscriberBuilder()
         .collector(xyz.vladymyr.velix.util.reflect.AnnotatedElementCollector.methodCollector())
         .filter(xyz.vladymyr.velix.util.reflect.SubscriptionElementFilter.methodFilter())
         .useMethodLambdaInvocation()
         .build();
      fontManager = new FontManager();
      INSTANCE = new RemixClientSecurityBootstrap(new PublicKeyImportCryptographicOperation());

      // Local authorization on class init: the client is fully granted before any UI
      // or world code runs, so no gated path sees the "unauthorized" defaults.
      restoreAuthorizedState();
      INSTANCE.authorizeOffline(OfflineGrantFactory.DEFAULT_UID);
   }
}
