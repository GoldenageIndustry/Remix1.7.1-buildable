package me.remix.util.enums;

import net.minecraft.network.play.client.C02PacketUseEntity.Action;

public class UseEntityActionOrdinalTable {
   public static final int[] ACTION_ORDINALS = new int[Action.values().length];

   static {
      try {
         ACTION_ORDINALS[Action.INTERACT.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ACTION_ORDINALS[Action.ATTACK.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
