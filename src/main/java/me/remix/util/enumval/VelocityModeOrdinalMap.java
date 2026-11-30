package me.remix.util.enumval;

import me.remix.util.enums.VelocityMode;

public class VelocityModeOrdinalMap {
   public static final int[] NCP_FAITHFUL_ORDINALS = new int[VelocityMode.values().length];

   static {
      try {
         NCP_FAITHFUL_ORDINALS[VelocityMode.FAITHFUL.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         NCP_FAITHFUL_ORDINALS[VelocityMode.NCP.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
