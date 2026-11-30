package me.remix.util.render;

public enum RenderPriority {
   LOW,
   NORMAL,
   HIGH;

   private static boolean initialized;
   private static final RenderPriority[] VALUES = new RenderPriority[]{LOW, NORMAL, HIGH};

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public static boolean isInitialized() {
      return initialized;
   }

   public static boolean isSupported() {
      return false;
   }

   static {
      setInitialized(true);
   }
}
