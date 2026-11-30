package me.remix.util.enumval;

import me.remix.event.EventPhase;
import me.remix.util.enums.PhaseMode;

public class EventEnumOrdinalTable {
   public static int[] EVENT_TYPE_ORDINALS;
   public static final int[] EVENT_PHASE_ORDINALS = new int[EventPhase.values().length];

   static {
      try {
         EVENT_PHASE_ORDINALS[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         EVENT_PHASE_ORDINALS[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      EVENT_TYPE_ORDINALS = new int[PhaseMode.values().length];

      try {
         EVENT_TYPE_ORDINALS[PhaseMode.PACKET.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         EVENT_TYPE_ORDINALS[PhaseMode.SOLID.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         EVENT_TYPE_ORDINALS[PhaseMode.KEYBIND.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
