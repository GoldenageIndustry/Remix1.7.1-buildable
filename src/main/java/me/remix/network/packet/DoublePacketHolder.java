package me.remix.network.packet;

import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;

public class DoublePacketHolder extends AbstractToggleableEntityHolder {
   private double value;

   public void setValue(double double1) {
      this.value = double1;
   }

   public DoublePacketHolder(double double1) {
      this.value = double1;
   }

   public double getValue() {
      return this.value;
   }
}
