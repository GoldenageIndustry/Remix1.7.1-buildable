package me.remix.client;

import java.io.File;
import java.io.Serializable;
import me.remix.alt.AltManager;
import me.remix.alt.AlteningServiceManager;
import me.remix.alt.ProxyManager;
import me.remix.anticheat.CheatDetectionManager;
import me.remix.client.security.FourDigitDirectoryPredicate;
import me.remix.client.security.FourDigitIdentifierPredicate;
import me.remix.client.security.ReloadConfigsAndSaveTokenTask;
import me.remix.command.CommandManager;
import me.remix.config.ConfigConsumerRegistry;
import me.remix.config.NameAliasRegistry;
import me.remix.module.ModuleManager;
import me.remix.setting.SettingManager;
import me.remix.ui.clickgui.ClickGuiScreen;
import me.remix.util.network.PortScanner;
import net.minecraft.client.Minecraft;
import xyz.vladymyr.velix.auth.InvalidHwidFailureRecorder;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.crypto.CryptographicResult;
import xyz.vladymyr.velix.util.SerializableRunnable;
import xyz.vladymyr.velix.util.SerializableTuple;
import xyz.vladymyr.velix.util.function.AbstractDirectoryPredicate;
import xyz.vladymyr.velix.util.function.AbstractIdentifierPredicate;
import xyz.vladymyr.velix.util.function.EnabledRunnablePredicate;
import xyz.vladymyr.velix.util.function.PairSerializablePredicate;
import xyz.vladymyr.velix.util.function.PairSerializablePredicateAet;
import xyz.vladymyr.velix.util.function.SupportedRunnablePredicate;

public class RemixClientBootstrap extends SerializableTuple implements Serializable {
   public static String CLIENT_VERSION = "1.7.1";
   public String dataDirectoryName;
   public static ModuleManager moduleManager;
   public static SettingManager settingManager;
   private final PairSerializablePredicateAet supportedRunnablePredicate;
   private final PairSerializablePredicate enabledRunnablePredicate;
   private final SerializableRunnable shutdownHookRunnable = new ShutdownHookRunnable(this);
   private final AbstractIdentifierPredicate identifierPredicate;
   public static ConfigConsumerRegistry configConsumerRegistry;
   public static AlteningServiceManager alteningServiceManager;
   public static String DECRYPTED_CLIENT_NAME = "Remix";
   private final AbstractDirectoryPredicate directoryPredicate;
   public static PortScanner portScanner;
   private InvalidHwidFailureRecorder invalidHwidFailureRecorder;
   private final SerializableRunnable reloadConfigsTask;
   private int identifierChecksum;
   public static ClickGuiScreen clickGuiScreen;
   public static ProxyManager proxyManager;
   public static AltManager altManager;
   public static NameAliasRegistry nameAliasRegistry;
   public static CheatDetectionManager cheatDetectionManager;
   private static int[] identifierDigits;
   public static CommandManager commandManager;

   public static void setIdentifierDigits(int[] arr) {
      identifierDigits = arr;
   }

   public static int[] getIdentifierDigits() {
      return identifierDigits;
   }

   RemixClientBootstrap() {
      this.dataDirectoryName = ".";
      this.reloadConfigsTask = new ReloadConfigsAndSaveTokenTask(this);
      this.identifierChecksum = -13710223;
      this.enabledRunnablePredicate = new EnabledRunnablePredicate(this.reloadConfigsTask);
      this.supportedRunnablePredicate = new SupportedRunnablePredicate(this.shutdownHookRunnable);
      this.identifierPredicate = new FourDigitIdentifierPredicate(this, DECRYPTED_CLIENT_NAME, "1.7.1", new String[]{"Mees", "Vladymyr", "Aidan"});
      this.directoryPredicate = new FourDigitDirectoryPredicate(
         this, new File(Minecraft.getMinecraft().mcDataDir, this.identifierPredicate.getIdentifierValue())
      );
      this.invalidHwidFailureRecorder = new InvalidHwidFailureRecorder(this);
   }

   @Override
   public PairSerializablePredicate getEnabledRunnablePredicate() {
      return this.enabledRunnablePredicate;
   }

   @Override
   public InvalidHwidFailureRecorder getInvalidHwidFailureRecorder() {
      return this.invalidHwidFailureRecorder;
   }

   public void setIdentifierChecksum(int integer) {
      this.identifierChecksum = integer;
   }

   @Override
   public SecurityPermissionEntry getSecurityPermissionEntry() {
      return this.invalidHwidFailureRecorder.getCryptographicResult() != CryptographicResult.FAILURE_4
         ? null
         : this.invalidHwidFailureRecorder.getSecurityPermissionEntry();
   }

   @Override
   public AbstractIdentifierPredicate getIdentifierPredicate() {
      return this.identifierPredicate;
   }

   @Override
   public AbstractDirectoryPredicate getDirectoryPredicate() {
      return this.directoryPredicate;
   }

   @Override
   public PairSerializablePredicateAet getSupportedRunnablePredicate() {
      return this.supportedRunnablePredicate;
   }

   public int getIdentifierChecksum() {
      return this.identifierChecksum;
   }

   static {
      setIdentifierDigits(null);
   }
}
