package me.remix.util.enumval;

import me.remix.module.render.enums.FullbrightMode;

public class FullbrightModeEnumOrdinals {
   public static final int[] FULLBRIGHT_MODE_ORDINALS = new int[FullbrightMode.values().length];

   static {
      try {
         FULLBRIGHT_MODE_ORDINALS[FullbrightMode.WORLD.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         FULLBRIGHT_MODE_ORDINALS[FullbrightMode.NIGHT_VISION.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
