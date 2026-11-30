package me.remix.setting;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import me.remix.module.ClientModule;

public final class SettingManager {
   private static boolean enabled;
   private final List<Setting> settings = new ArrayList<>();
   private static final Map<ClientModule, List<Setting>> MODULE_SETTINGS_CACHE = new WeakHashMap<>();

   public List<Setting> getSettingsByModule(ClientModule y) {
      if (MODULE_SETTINGS_CACHE.containsKey(y)) {
         return MODULE_SETTINGS_CACHE.get(y);
      }

      ArrayList var3 = new ArrayList();
      List var4 = this.settings;
      int var5 = 0;

      for (int var6 = var4.size(); var5 < var6; var5++) {
         Setting var7 = (Setting)var4.get(var5);
         if (var7.getOwner().equals(y)) {
            var3.add(var7);
         }
      }

      MODULE_SETTINGS_CACHE.put(y, var3);
      return var3;
   }

   public Setting findModuleSetting(ClientModule y, String string) {
      List var4 = y.getSettings();
      validate();
      int var5 = 0;

      for (int var6 = var4.size(); var5 < var6; var5++) {
         Setting var7 = (Setting)var4.get(var5);
         if (var7.getName().equalsIgnoreCase(string)) {
            return var7;
         }
      }

      return null;
   }

   public List<Setting> getSettings() {
      return this.settings;
   }

   public static void setEnabled(boolean boolean1) {
      enabled = boolean1;
   }

   public static boolean validate() {
      return true;
   }

   public static boolean isEnabled() {
      return enabled;
   }

   public void registerSetting(Setting aA) {
      this.settings.add(aA);
   }

   public Setting findRegisteredSetting(ClientModule y, String string) {
      validate();
      int var4 = 0;

      for (int var5 = this.settings.size(); var4 < var5; var4++) {
         Setting var6 = this.settings.get(var4);
         if (var6.getOwner().equals(y) && var6.getName().equalsIgnoreCase(string)) {
            return var6;
         }
      }

      return null;
   }

   private SettingManager() {
   }

   static {
      setEnabled(false);
   }
}
