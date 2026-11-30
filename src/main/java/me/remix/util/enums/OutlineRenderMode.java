package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum OutlineRenderMode implements StringSupplier {
   lastValue("Check"),
   defaultValue("Box");

   private final String displayName;
   private static boolean initialized;
   private static final OutlineRenderMode[] ENUM_VALUES = new OutlineRenderMode[]{lastValue, defaultValue};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   OutlineRenderMode(String string3) {
      this.displayName = string3;
   }

   public static boolean isInitialized() {
      return false;
   }

   public static boolean isBox() {
      return initialized;
   }

   static {
      setInitialized(true);
   }
}
