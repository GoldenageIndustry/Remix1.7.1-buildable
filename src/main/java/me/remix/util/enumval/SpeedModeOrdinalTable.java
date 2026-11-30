package me.remix.util.enumval;

import me.remix.util.enums.SpeedBypassMode;

public class SpeedModeOrdinalTable {
   public static final int[] SPEED_MODE_ORDINALS = new int[SpeedBypassMode.values().length];

   static {
      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.OLDPORT.ordinal()] = 1;
      } catch (NoSuchFieldError var11) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.AAC.ordinal()] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.HYPIXEL.ordinal()] = 3;
      } catch (NoSuchFieldError var9) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.BHOP.ordinal()] = 4;
      } catch (NoSuchFieldError var8) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.ONGROUND.ordinal()] = 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.VANILLAHOP.ordinal()] = 6;
      } catch (NoSuchFieldError var6) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.VANILLA.ordinal()] = 7;
      } catch (NoSuchFieldError var5) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.LOWHOP.ordinal()] = 8;
      } catch (NoSuchFieldError var4) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.MINEPLEX.ordinal()] = 9;
      } catch (NoSuchFieldError var3) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.OLDHOP.ordinal()] = 10;
      } catch (NoSuchFieldError var2) {
      }

      try {
         SPEED_MODE_ORDINALS[SpeedBypassMode.GUARDIAN.ordinal()] = 11;
      } catch (NoSuchFieldError var1) {
      }
   }
}
