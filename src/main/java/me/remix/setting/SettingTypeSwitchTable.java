package me.remix.setting;

public class SettingTypeSwitchTable {
   public static final int[] SETTING_TYPE_TABLE = new int[SettingType.values().length];

   static {
      try {
         SETTING_TYPE_TABLE[SettingType.BOOLEAN.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         SETTING_TYPE_TABLE[SettingType.NUMBER.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         SETTING_TYPE_TABLE[SettingType.SELECTION.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
