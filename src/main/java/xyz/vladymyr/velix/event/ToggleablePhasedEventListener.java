package xyz.vladymyr.velix.event;

import me.remix.event.AbstractPhasedEventListener;
import me.remix.event.EventPhase;
import xyz.vladymyr.velix.util.Toggleable;

public class ToggleablePhasedEventListener extends AbstractPhasedEventListener implements Toggleable {
   private boolean enabled;

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   public ToggleablePhasedEventListener(EventPhase alX) {
      super(alX);
   }

   @Override
   public void toggle() {
      this.enabled = true;
   }

   @Override
   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }
}
