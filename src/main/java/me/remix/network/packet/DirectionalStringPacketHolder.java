package me.remix.network.packet;

import me.remix.event.impl.PacketDirection;
import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;

public class DirectionalStringPacketHolder extends AbstractToggleableEntityHolder {
   private String identifier;
   private PacketDirection packetDirection;

   public PacketDirection getPacketDirection() {
      return this.packetDirection;
   }

   public DirectionalStringPacketHolder(String string, PacketDirection bc) {
      this.identifier = string;
      this.packetDirection = bc;
   }

   public void setIdentifier(String string) {
      this.identifier = string;
   }

   public String getIdentifier() {
      return this.identifier;
   }
}
