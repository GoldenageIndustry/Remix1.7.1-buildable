package me.remix.setting;

public enum SettingType {
   BOOLEAN("Check"),
   NUMBER("Number"),
   SELECTION("Selection");

   private static final SettingType[] VALUES = new SettingType[]{BOOLEAN, NUMBER, SELECTION};
   public String id;

   SettingType(String string3) {
      this.id = string3;
   }
}
