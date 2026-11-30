package com.thealtening.authlibapi;

public enum EnumAltService {
   MOJANG,
   THEALTENING;

   private static final EnumAltService[] a = new EnumAltService[]{MOJANG, THEALTENING};
   private static String[] b;

   public static String[] b() {
      return b;
   }

   public static void b(String[] arr) {
      b = arr;
   }

   static {
      b(null);
   }
}
