package me.remix.util.enumval;

import me.remix.event.EventPhase;
import me.remix.module.misc.ChatBypassMode;

public class ScaffoldModeOrdinalMap {
   public static final int[] PHASE_ORDINALS = new int[EventPhase.values().length];
   public static int[] SERVER_ORDINALS;

   static {
      try {
         PHASE_ORDINALS[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         PHASE_ORDINALS[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      SERVER_ORDINALS = new int[ChatBypassMode.values().length];

      try {
         SERVER_ORDINALS[ChatBypassMode.NCP2.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         SERVER_ORDINALS[ChatBypassMode.MINEPLEX.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         SERVER_ORDINALS[ChatBypassMode.MINEPLEX2.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         SERVER_ORDINALS[ChatBypassMode.CUBECRAFT.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
