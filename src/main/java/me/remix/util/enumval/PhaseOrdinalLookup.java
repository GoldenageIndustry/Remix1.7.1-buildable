package me.remix.util.enumval;

import me.remix.event.EventPhase;

public class PhaseOrdinalLookup {
   public static final int[] ORDINAL_LOOKUP = new int[EventPhase.values().length];

   static {
      try {
         ORDINAL_LOOKUP[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
