package me.remix.network.packet;

import me.remix.event.impl.PacketDirection;
import net.minecraft.network.Packet;
import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;

public class DirectionalPacketEntry extends AbstractToggleableEntityHolder {
   private static boolean enabled;
   private PacketDirection packetDirection;
   private Packet packet;

   public PacketDirection getPacketDirection() {
      return this.packetDirection;
   }

   public void setPacket(Packet pS) {
      this.packet = pS;
   }

   public static void setEnabledStatic(boolean boolean1) {
      enabled = boolean1;
   }

   public static boolean isEnabledStatic() {
      return enabled;
   }

   public DirectionalPacketEntry(PacketDirection bc, Packet pS) {
      this.packet = pS;
      this.packetDirection = bc;
   }

   public static boolean isStaticEnabled() {
      return true;
   }

   public Packet getPacket() {
      return this.packet;
   }
}
