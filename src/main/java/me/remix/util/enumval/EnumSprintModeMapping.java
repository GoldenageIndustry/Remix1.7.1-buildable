package me.remix.util.enumval;

import me.remix.util.enums.WTapMode;

public class EnumSprintModeMapping {
   public static final int[] ORDINAL_LOOKUP = new int[WTapMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[WTapMode.GENERIC.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[WTapMode.W_TAP.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[WTapMode.FAITHFUL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
