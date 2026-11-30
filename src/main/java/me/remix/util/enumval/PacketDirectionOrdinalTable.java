package me.remix.util.enumval;

import me.remix.event.impl.PacketDirection;

public class PacketDirectionOrdinalTable {
   public static final int[] PACKET_DIRECTION_ORDINALS = new int[PacketDirection.values().length];

   static {
      try {
         PACKET_DIRECTION_ORDINALS[PacketDirection.SENT.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         PACKET_DIRECTION_ORDINALS[PacketDirection.RECEIVED.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
