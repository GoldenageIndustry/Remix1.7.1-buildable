package me.remix.util.enumval;

import me.remix.util.enums.FreecamMode;

public class EnumNametagModeMapping {
   public static final int[] ORDINAL_LOOKUP = new int[FreecamMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[FreecamMode.INVISIBLE.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[FreecamMode.WURST.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
