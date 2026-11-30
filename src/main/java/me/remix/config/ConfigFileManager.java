package me.remix.config;

import java.io.File;
import java.io.IOException;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.setting.SettingManager;

public final class ConfigFileManager {
   public static final File CONFIG_DIRECTORY = new File(RemixClientSecurityBootstrap.INSTANCE.getTuple().getDirectoryPredicate().resolveDirectory(), "/Config");

   public static boolean deleteConfig(String string) {
      ensureConfigDirectory();
      SettingManager.isEnabled();
      File var2 = new File(CONFIG_DIRECTORY, string + ".json");
      if (var2.exists()) {
         new NonRenderModuleConfigStore(var2).initialize();
         return true;
      } else {
         return false;
      }
   }

   public static void createConfig(String string) throws IOException {
      SettingManager.isEnabled();
      ensureConfigDirectory();
      new NonRenderModuleConfigStore(new File(CONFIG_DIRECTORY, string + ".json")).reload();
   }

   private static void ensureConfigDirectory() {
      if (!CONFIG_DIRECTORY.exists()) {
         CONFIG_DIRECTORY.mkdir();
         CONFIG_DIRECTORY.mkdirs();
      }
   }

   static {
      ensureConfigDirectory();
   }
}
