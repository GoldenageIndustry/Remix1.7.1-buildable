package me.remix.util.enumval;

import me.remix.util.enums.SwingBypassMode;

public class BlinkModeOrdinalLookup {
   public static final int[] ORDINAL_LOOKUP = new int[SwingBypassMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[SwingBypassMode.HEADLESS.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ORDINAL_LOOKUP[SwingBypassMode.SNEAK.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[SwingBypassMode.NO_SWING.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[SwingBypassMode.KILL_AURA.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
