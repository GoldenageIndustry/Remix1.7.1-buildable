package me.remix.util.enumval;

import me.remix.event.EventPhase;
import me.remix.module.misc.DisablerMode;
import me.remix.util.enums.InventoryMoveMode;

public class DisablerModeOrdinalLookup {
   public static int[] DISABLER_MODE_LOOKUP;
   public static int[] EDIT_MODE_LOOKUP;
   public static final int[] PHASE_LOOKUP = new int[EventPhase.values().length];

   static {
      try {
         PHASE_LOOKUP[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var16) {
      }

      try {
         PHASE_LOOKUP[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var15) {
      }

      EDIT_MODE_LOOKUP = new int[InventoryMoveMode.values().length];

      try {
         EDIT_MODE_LOOKUP[InventoryMoveMode.edit.ordinal()] = 1;
      } catch (NoSuchFieldError var14) {
      }

      try {
         EDIT_MODE_LOOKUP[InventoryMoveMode.packet.ordinal()] = 2;
      } catch (NoSuchFieldError var13) {
      }

      DISABLER_MODE_LOOKUP = new int[DisablerMode.values().length];

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.LAG.ordinal()] = 1;
      } catch (NoSuchFieldError var12) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.PING.ordinal()] = 2;
      } catch (NoSuchFieldError var11) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.MMC.ordinal()] = 3;
      } catch (NoSuchFieldError var10) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.HYPIXEL_FLAG.ordinal()] = 4;
      } catch (NoSuchFieldError var9) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.TRANSACTION.ordinal()] = 5;
      } catch (NoSuchFieldError var8) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.TIMER.ordinal()] = 6;
      } catch (NoSuchFieldError var7) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.ROTATION.ordinal()] = 7;
      } catch (NoSuchFieldError var6) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.STUPID.ordinal()] = 8;
      } catch (NoSuchFieldError var5) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.HYPIXEL.ordinal()] = 9;
      } catch (NoSuchFieldError var4) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.PACKET.ordinal()] = 10;
      } catch (NoSuchFieldError var3) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.RIDING.ordinal()] = 11;
      } catch (NoSuchFieldError var2) {
      }

      try {
         DISABLER_MODE_LOOKUP[DisablerMode.FLAG.ordinal()] = 12;
      } catch (NoSuchFieldError var1) {
      }
   }
}
