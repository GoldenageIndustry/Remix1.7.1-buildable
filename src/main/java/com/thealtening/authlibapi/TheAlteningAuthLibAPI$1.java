package com.thealtening.authlibapi;

class TheAlteningAuthLibAPI$1 {
   static final int[] a = new int[EnumAltService.values().length];

   static {
      try {
         a[EnumAltService.MOJANG.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[EnumAltService.THEALTENING.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
