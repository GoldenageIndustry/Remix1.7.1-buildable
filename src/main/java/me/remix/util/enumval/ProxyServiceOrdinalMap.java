package me.remix.util.enumval;

import xyz.vladymyr.velix.http.ProxyType;

public class ProxyServiceOrdinalMap {
   public static final int[] ORDINALS = new int[ProxyType.values().length];

   static {
      try {
         ORDINALS[ProxyType.enumSelf1.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINALS[ProxyType.enumSelf2.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
