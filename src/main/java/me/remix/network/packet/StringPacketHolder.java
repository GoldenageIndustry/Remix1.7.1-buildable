package me.remix.network.packet;

import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;

public class StringPacketHolder extends AbstractToggleableEntityHolder {
   private String identifier;

   public void setIdentifier(String string) {
      this.identifier = string;
   }

   public StringPacketHolder(String string) {
      this.identifier = string;
   }

   public String getIdentifier() {
      return this.identifier;
   }
}
