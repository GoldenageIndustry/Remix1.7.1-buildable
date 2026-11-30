package me.remix.util.enumval;

import me.remix.util.enums.SpeedMode;

public class MovementModeOrdinalMap {
   public static final int[] ORDINALS = new int[SpeedMode.values().length];

   static {
      try {
         ORDINALS[SpeedMode.normal.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINALS[SpeedMode.dolphin.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINALS[SpeedMode.ncp.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
