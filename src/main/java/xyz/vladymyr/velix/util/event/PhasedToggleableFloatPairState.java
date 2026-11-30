package xyz.vladymyr.velix.util.event;

import me.remix.event.AbstractPhasedEventListener;
import me.remix.event.EventPhase;
import xyz.vladymyr.velix.util.Toggleable;

public class PhasedToggleableFloatPairState extends AbstractPhasedEventListener implements Toggleable {
   private float secondValue;
   private boolean enabled;
   private float firstValue;

   public PhasedToggleableFloatPairState(float float1, float float2) {
      super(EventPhase.ENUM_VALUES);
      this.firstValue = float1;
      this.secondValue = float2;
   }

   public void setFirstValue(float float1) {
      this.firstValue = float1;
   }

   public PhasedToggleableFloatPairState() {
      super(EventPhase.POST);
   }

   @Override
   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }

   public float getFirstValue() {
      return this.firstValue;
   }

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   public void setSecondValue(float float1) {
      this.secondValue = float1;
   }

   public float getSecondValue() {
      return this.secondValue;
   }

   @Override
   public void toggle() {
      this.enabled = true;
   }
}
