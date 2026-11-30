package me.remix.util.enumval;

import me.remix.util.enums.BlinkMode;
import me.remix.util.enums.NoSlowProfile;

public class RotationModeOrdinalMap {
   public static final int[] POSITION_MODE_ORDINALS = new int[BlinkMode.values().length];
   public static int[] ROTATION_MODE_ORDINALS;

   static {
      try {
         POSITION_MODE_ORDINALS[BlinkMode.LASTPOS.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         POSITION_MODE_ORDINALS[BlinkMode.FLAG.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      ROTATION_MODE_ORDINALS = new int[NoSlowProfile.values().length];

      try {
         ROTATION_MODE_ORDINALS[NoSlowProfile.EDIT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ROTATION_MODE_ORDINALS[NoSlowProfile.HYPIXEL.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ROTATION_MODE_ORDINALS[NoSlowProfile.PACKET.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
