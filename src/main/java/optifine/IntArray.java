package optifine;

public class IntArray {
   private int[] array = null;
   private int position = 0;
   private int limit = 0;

   public IntArray(int i) {
      this.array = new int[i];
   }

   public void put(int i) {
      this.array[this.position] = i;
      ++this.position;
      if(this.limit < this.position) {
         this.limit = this.position;
      }

   }

   public void put(int i, int j) {
      this.array[i] = j;
      if(this.limit < i) {
         this.limit = i;
      }

   }

   public void position(int i) {
      this.position = i;
   }

   public void put(int[] aint) {
      int i = aint.length;

      for(int j = 0; j < i; ++j) {
         this.array[this.position] = aint[j];
         ++this.position;
      }

      if(this.limit < this.position) {
         this.limit = this.position;
      }

   }

   public int get(int i) {
      return this.array[i];
   }

   public int[] getArray() {
      return this.array;
   }

   public void clear() {
      this.position = 0;
      this.limit = 0;
   }

   public int getLimit() {
      return this.limit;
   }

   public int getPosition() {
      return this.position;
   }
}
