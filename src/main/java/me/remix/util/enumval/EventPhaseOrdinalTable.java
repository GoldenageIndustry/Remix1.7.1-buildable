package me.remix.util.enumval;

import me.remix.event.EventPhase;

public class EventPhaseOrdinalTable {
   public static final int[] PHASE_ORDINALS = new int[EventPhase.values().length];

   static {
      try {
         PHASE_ORDINALS[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         PHASE_ORDINALS[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
