package optifine;

import optifine.Config;
import optifine.RangeInt;

public class RangeListInt {
   private RangeInt[] ranges = new RangeInt[0];

   public RangeListInt() {
   }

   public RangeListInt(RangeInt rangeint) {
      this.addRange(rangeint);
   }

   public void addRange(RangeInt rangeint) {
      this.ranges = (RangeInt[])((RangeInt[])Config.addObjectToArray(this.ranges, rangeint));
   }

   public boolean isInRange(int i) {
      for(int j = 0; j < this.ranges.length; ++j) {
         RangeInt rangeint = this.ranges[j];
         if(rangeint.isInRange(i)) {
            return true;
         }
      }

      return false;
   }

   public int getCountRanges() {
      return this.ranges.length;
   }

   public RangeInt getRange(int i) {
      return this.ranges[i];
   }

   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append("[");

      for(int i = 0; i < this.ranges.length; ++i) {
         RangeInt rangeint = this.ranges[i];
         if(i > 0) {
            stringbuffer.append(", ");
         }

         stringbuffer.append(rangeint.toString());
      }

      stringbuffer.append("]");
      return stringbuffer.toString();
   }
}
