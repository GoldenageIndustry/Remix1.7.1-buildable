package xyz.vladymyr.velix.event;

import me.remix.event.AbstractPhasedEventListener;
import me.remix.event.EventPhase;

public class FloatPhasedEventListener extends AbstractPhasedEventListener {
   private float firstValue;
   private float secondValue;

   public FloatPhasedEventListener() {
      super(EventPhase.POST);
   }

   public FloatPhasedEventListener(float float1, float float2) {
      super(EventPhase.ENUM_VALUES);
   }
}
