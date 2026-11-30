package me.remix.util.enumval;

import me.remix.event.impl.PacketDirection;
import me.remix.util.hypixel.HypixelGameType;

public class MinigamePacketEnumOrdinalTable {
   public static final int[] MINIGAME_ORDINALS = new int[HypixelGameType.values().length];
   public static int[] PACKET_DIRECTION_ORDINALS;

   static {
      try {
         MINIGAME_ORDINALS[HypixelGameType.ARCADE_GAMES.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         MINIGAME_ORDINALS[HypixelGameType.SMASH_HEROES.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         MINIGAME_ORDINALS[HypixelGameType.HOUSING.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         MINIGAME_ORDINALS[HypixelGameType.SKY_WARS.ordinal()] = 4;
      } catch (NoSuchFieldError var3) {
      }

      PACKET_DIRECTION_ORDINALS = new int[PacketDirection.values().length];

      try {
         PACKET_DIRECTION_ORDINALS[PacketDirection.RECEIVED.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         PACKET_DIRECTION_ORDINALS[PacketDirection.SENT.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
