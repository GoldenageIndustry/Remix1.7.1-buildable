package me.remix.util.enums;

public class EspModeOrdinalTable {
   public static final int[] MODE_ORDINALS = new int[OutlineRenderMode.values().length];

   static {
      try {
         MODE_ORDINALS[OutlineRenderMode.lastValue.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         MODE_ORDINALS[OutlineRenderMode.defaultValue.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
