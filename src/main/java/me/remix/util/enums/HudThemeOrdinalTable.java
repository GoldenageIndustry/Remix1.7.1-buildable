package me.remix.util.enums;

public class HudThemeOrdinalTable {
   public static final int[] THEME_ORDINALS = new int[HudTheme.values().length];

   static {
      try {
         THEME_ORDINALS[HudTheme.COLORFUL.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         THEME_ORDINALS[HudTheme.SIMPLE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
