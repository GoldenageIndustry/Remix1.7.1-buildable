package net.minecraft.network.play;

import me.remix.event.impl.PacketDirection;

public class PacketDirectionOrdinalLookup {
   public static final int[] ORDINAL_LOOKUP = new int[PacketDirection.values().length];

   static {
      try {
         ORDINAL_LOOKUP[PacketDirection.RECEIVED.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[PacketDirection.SENT.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
