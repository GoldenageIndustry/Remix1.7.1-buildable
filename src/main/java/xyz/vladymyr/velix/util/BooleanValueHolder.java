package xyz.vladymyr.velix.util;

public class BooleanValueHolder implements UnusedMarkerInterface {
   private boolean value;

   public void setValue(boolean boolean1) {
      this.value = boolean1;
   }

   public boolean getValue() {
      return this.value;
   }

   public BooleanValueHolder(boolean boolean1) {
      this.value = boolean1;
   }
}
