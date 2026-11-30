package xyz.vladymyr.velix.util.event;

import me.remix.event.AbstractPhasedEventListener;
import me.remix.event.EventPhase;
import xyz.vladymyr.velix.util.Toggleable;

public class PhasedToggleableFloatState extends AbstractPhasedEventListener implements Toggleable {
   private boolean enabled;
   private float value;

   @Override
   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }

   @Override
   public void toggle() {
      this.enabled = true;
   }

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   public float getValue() {
      return this.value;
   }

   public PhasedToggleableFloatState(EventPhase alX, float float2) {
      super(alX);
      this.value = float2;
   }

   public void setValue(float float1) {
      this.value = float1;
   }
}
