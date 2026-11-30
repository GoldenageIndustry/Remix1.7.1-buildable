package xyz.vladymyr.velix.util.event;

import me.remix.event.AbstractPhasedEventListener;
import me.remix.event.EventPhase;

public class PhasedTripleDoubleState extends AbstractPhasedEventListener {
   private double thirdValue;
   private double secondValue;
   private double firstValue;

   public double getFirstValue() {
      return this.thirdValue;
   }

   public void setSecondValue(double double1) {
      this.thirdValue = double1;
   }

   public double getThirdValue() {
      return this.secondValue;
   }

   public void setThirdValue(double double1) {
      this.secondValue = double1;
   }

   public PhasedTripleDoubleState(double double1, double double2, double double3) {
      super(EventPhase.ENUM_VALUES);
      this.firstValue = double1;
      this.secondValue = double2;
      this.thirdValue = double3;
   }

   public double getSecondValue() {
      return this.firstValue;
   }

   public PhasedTripleDoubleState() {
      super(EventPhase.POST);
   }

   public void setFirstValue(double double1) {
      this.firstValue = double1;
   }
}
