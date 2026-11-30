package me.remix.config;

public enum ConfigElementType {
   enumSelf1,
   enumSelf2,
   enumSelf3;

   private static final ConfigElementType[] VALUES = new ConfigElementType[]{enumSelf1, enumSelf2, enumSelf3};
   private static int[] ORDINALS;

   public static void setOrdinals(int[] arr) {
      ORDINALS = arr;
   }

   public static int[] getOrdinals() {
      return ORDINALS;
   }

   static {
      setOrdinals(null);
   }
}
