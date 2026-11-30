package me.remix.event;

import xyz.vladymyr.velix.util.event.PhasedEventListenerMarker;

public class PhasedEventPriorityListener extends PhasedEventListenerMarker {
   public PhasedEventPriorityListener() {
      super(EventPhase.ENUM_VALUES);
   }
}
