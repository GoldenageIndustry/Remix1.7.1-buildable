package me.remix.event.impl;

public class PacketDirectionEnumLookup {
   public static final int[] PACKET_DIRECTION_LOOKUP = new int[PacketDirection.values().length];

   static {
      try {
         PACKET_DIRECTION_LOOKUP[PacketDirection.RECEIVED.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         PACKET_DIRECTION_LOOKUP[PacketDirection.SENT.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
