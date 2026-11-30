package me.remix.event.impl;

public enum PacketDirection {
   RECEIVED,
   SENT,
   SEND;

   private static final PacketDirection[] VALUES = new PacketDirection[]{RECEIVED, SENT, SEND};
}
