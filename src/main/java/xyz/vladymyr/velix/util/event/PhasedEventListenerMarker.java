package xyz.vladymyr.velix.util.event;

import me.remix.event.AbstractPhasedEventListener;
import me.remix.event.EventPhase;

public class PhasedEventListenerMarker extends AbstractPhasedEventListener {
   public PhasedEventListenerMarker(EventPhase alX) {
      super(alX);
   }
}
