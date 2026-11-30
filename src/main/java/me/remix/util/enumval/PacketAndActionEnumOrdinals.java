package me.remix.util.enumval;

import me.remix.event.impl.PacketDirection;
import me.remix.util.enums.AnticheatMode;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;

public class PacketAndActionEnumOrdinals {
   public static int[] USE_ENTITY_ACTION_ORDINALS;
   public static final int[] PACKET_STATE_ORDINALS = new int[PacketDirection.values().length];
   public static int[] VANILLA_NCP_ORDINALS;

   static {
      try {
         PACKET_STATE_ORDINALS[PacketDirection.SENT.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         PACKET_STATE_ORDINALS[PacketDirection.SEND.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      VANILLA_NCP_ORDINALS = new int[AnticheatMode.values().length];

      try {
         VANILLA_NCP_ORDINALS[AnticheatMode.VANILLA.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         VANILLA_NCP_ORDINALS[AnticheatMode.NCP.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      USE_ENTITY_ACTION_ORDINALS = new int[Action.values().length];

      try {
         USE_ENTITY_ACTION_ORDINALS[Action.INTERACT_AT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         USE_ENTITY_ACTION_ORDINALS[Action.INTERACT.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         USE_ENTITY_ACTION_ORDINALS[Action.ATTACK.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
