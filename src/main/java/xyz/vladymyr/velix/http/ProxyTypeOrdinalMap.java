package xyz.vladymyr.velix.http;

public class ProxyTypeOrdinalMap {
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
