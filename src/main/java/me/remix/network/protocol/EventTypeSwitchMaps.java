package me.remix.network.protocol;

import me.remix.util.enums.PacketEventType;

public class EventTypeSwitchMaps {
   public static final int[] PACKET_EVENT_TYPE_ORDINALS = new int[PacketEventType.values().length];

   static {
      try {
         PACKET_EVENT_TYPE_ORDINALS[PacketEventType.lastValue.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         PACKET_EVENT_TYPE_ORDINALS[PacketEventType.lag.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
