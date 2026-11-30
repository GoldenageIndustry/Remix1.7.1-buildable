package optifine;

public class CounterInt {
   private int startValue;
   private int value;

   public CounterInt(int i) {
      this.startValue = i;
      this.value = i;
   }

   public synchronized int nextValue() {
      int i = this.value++;
      return i;
   }

   public synchronized void reset() {
      this.value = this.startValue;
   }

   public int getValue() {
      return this.value;
   }
}
