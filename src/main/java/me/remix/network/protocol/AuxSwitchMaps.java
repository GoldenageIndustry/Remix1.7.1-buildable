package me.remix.network.protocol;

import me.remix.util.enums.DisablerMode;

public class AuxSwitchMaps {
   public static final int[] DISABLER_MODE_ORDINALS = new int[DisablerMode.values().length];

   static {
      try {
         DISABLER_MODE_ORDINALS[DisablerMode.FLY.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.NCP.ordinal()] = 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.PLACE.ordinal()] = 3;
      } catch (NoSuchFieldError var7) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.PAYLOAD.ordinal()] = 4;
      } catch (NoSuchFieldError var6) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.UP.ordinal()] = 5;
      } catch (NoSuchFieldError var5) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.TABCOMPLETE.ordinal()] = 6;
      } catch (NoSuchFieldError var4) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.CREATIVE.ordinal()] = 7;
      } catch (NoSuchFieldError var3) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.TEST.ordinal()] = 8;
      } catch (NoSuchFieldError var2) {
      }

      try {
         DISABLER_MODE_ORDINALS[DisablerMode.SLOT.ordinal()] = 9;
      } catch (NoSuchFieldError var1) {
      }
   }
}
