package xyz.vladymyr.velix.event;

import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;

public class FloatPairToggleableEntityHolder extends AbstractToggleableEntityHolder {
   public float secondValue;
   public float firstValue;

   public FloatPairToggleableEntityHolder(float float1, float float2) {
      this.firstValue = float1;
      this.secondValue = float2;
   }
}
