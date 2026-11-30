package me.remix.util;

import me.remix.util.enums.BlockUpdateMode;

public class RotationModeOrdinalMap {
   public static final int[] ORDINAL_LOOKUP = new int[BlockUpdateMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[BlockUpdateMode.CUSTOM.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[BlockUpdateMode.REAL.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
