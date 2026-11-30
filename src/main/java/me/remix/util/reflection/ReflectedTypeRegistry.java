package me.remix.util.reflection;

import java.util.Optional;
import me.remix.alt.AltManager;
import me.remix.alt.AlteningServiceManager;
import me.remix.alt.ProxyManager;
import me.remix.anticheat.CheatDetectionManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.client.creativetab.ExploitsCreativeTab;
import me.remix.client.input.KeybindHandler;
import me.remix.command.CommandManager;
import me.remix.config.ConfigConsumerRegistry;
import me.remix.config.NameAliasRegistry;
import me.remix.module.ModuleManager;
import me.remix.setting.SettingManager;
import me.remix.ui.clickgui.ClickGuiScreen;
import me.remix.util.network.PortScanner;
import org.lwjgl.opengl.Display;
import sun.misc.Unsafe;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;

public enum ReflectedTypeRegistry {
   ENUM_VALUES;

   private static final ReflectedTypeRegistry[] ENUM_VALUE_ARRAY = new ReflectedTypeRegistry[]{ENUM_VALUES};
   public static final ReflectedTypeAccessor<?> unsafeAccessor;
   public static final ReflectedTypeAccessor<?> minecraftAccessor;
   public boolean lookupAccessed;
   public static final ReflectedTypeAccessor<?> packetHandlerAccessor;
   private static final ManagedMap<Integer, ReflectedTypeAccessor<?>> typeAccessorMap = ManagedCollectionFactory.createManagedMap();

   public Optional<ReflectedTypeAccessor<?>> findTypeAccessor(Integer integer) {
      this.lookupAccessed = true;
      return typeAccessorMap.findValue(integer);
   }

   static {
      typeAccessorMap.put(10927, minecraftAccessor = new ReflectedTypeAccessor<>(RemixClientBootstrap.class));
      typeAccessorMap.put(25523387, packetHandlerAccessor = new ReflectedTypeAccessor<>(RemixClientSecurityBootstrap.class));
      typeAccessorMap.put(239075, new ReflectedTypeAccessor<>(ModuleManager.class));
      typeAccessorMap.put(690273, new ReflectedTypeAccessor<>(CommandManager.class));
      typeAccessorMap.put(473092578, new ReflectedTypeAccessor<>(NameAliasRegistry.class));
      typeAccessorMap.put(98799793, new ReflectedTypeAccessor<>(ConfigConsumerRegistry.class));
      typeAccessorMap.put(890632321, new ReflectedTypeAccessor<>(CheatDetectionManager.class));
      typeAccessorMap.put(578, new ReflectedTypeAccessor<>(ProxyManager.class));
      typeAccessorMap.put(39423, new ReflectedTypeAccessor<>(AlteningServiceManager.class));
      typeAccessorMap.put(239802382, unsafeAccessor = new ReflectedTypeAccessor<>(Unsafe.class));
      typeAccessorMap.put(8364591, new ReflectedTypeAccessor<>(SettingManager.class));
      typeAccessorMap.put(739457204, new ReflectedTypeAccessor<>(KeybindHandler.class));
      typeAccessorMap.put(35289129, new ReflectedTypeAccessor<>(Display.class));
      typeAccessorMap.put(92640, new ReflectedTypeAccessor<>(ExploitsCreativeTab.class));
      typeAccessorMap.put(826236236, new ReflectedTypeAccessor<>(AltManager.class));
      typeAccessorMap.put(29836752, new ReflectedTypeAccessor<>(ClickGuiScreen.class));
      typeAccessorMap.put(498156, new ReflectedTypeAccessor<>(PortScanner.class));
   }
}
