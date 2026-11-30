package me.remix.util;

import me.remix.util.block.BlockSearchMode;

public class TargetModeOrdinalMap {
   public static final int[] ORDINAL_LOOKUP = new int[BlockSearchMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[BlockSearchMode.RAYTRACE.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[BlockSearchMode.SCAN.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
