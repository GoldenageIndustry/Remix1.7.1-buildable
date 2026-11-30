package me.remix.event;

import xyz.vladymyr.velix.util.event.PhasedEventListenerMarker;

public class WeightedPhasedEventListener extends PhasedEventListenerMarker {
   private float priorityWeight;

   public WeightedPhasedEventListener(EventPhase alX, float float2) {
      super(alX);
      this.priorityWeight = float2;
   }

   public float getPriorityWeight() {
      return this.priorityWeight;
   }
}
