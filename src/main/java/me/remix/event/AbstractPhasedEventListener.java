package me.remix.event;

import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public abstract class AbstractPhasedEventListener implements UnusedMarkerInterface {
   protected EventPhase eventPhase;

   public AbstractPhasedEventListener(EventPhase alX) {
      AbstractToggleableEntityHolder.getEntities();
      this.eventPhase = alX;
   }

   public void setEventPhase(EventPhase alX) {
      this.eventPhase = alX;
   }

   public EventPhase getEventPhase() {
      return this.eventPhase;
   }
}
