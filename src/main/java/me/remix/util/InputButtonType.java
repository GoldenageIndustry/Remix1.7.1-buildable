package me.remix.util;

public enum InputButtonType {
   ENUM_2("Keyboard", 1),
   ENUM_4("Mouse", 2),
   ENUM_1("Mouse", 3),
   ENUM_3("Mouse", 4);

   private int buttonCode;
   private static String[] ENUM_NAMES;
   private static final InputButtonType[] VALUES = new InputButtonType[]{ENUM_2, ENUM_4, ENUM_1, ENUM_3};
   private String deviceName;

   public int getButtonCode() {
      return this.buttonCode;
   }

   public static String[] getEnumNames() {
      return ENUM_NAMES;
   }

   InputButtonType(String string3, int integer4) {
      this.buttonCode = integer4;
      this.deviceName = string3;
   }

   public static void initEnumNames(String[] arr) {
      ENUM_NAMES = arr;
   }

   public String getDeviceName() {
      return this.deviceName;
   }

   static {
      initEnumNames(null);
   }
}
