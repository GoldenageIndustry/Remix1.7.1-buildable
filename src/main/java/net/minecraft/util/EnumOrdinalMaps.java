package net.minecraft.util;

import me.remix.event.EventPhase;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;

public class EnumOrdinalMaps {
   public static final int[] ENUM_BLOCK_FACES = new int[EventPhase.values().length];
   public static int[] ENUM_HAND_STATES;

   static {
      try {
         ENUM_BLOCK_FACES[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         ENUM_BLOCK_FACES[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      ENUM_HAND_STATES = new int[Action.values().length];

      try {
         ENUM_HAND_STATES[Action.INTERACT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ENUM_HAND_STATES[Action.ATTACK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ENUM_HAND_STATES[Action.INTERACT_AT.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
