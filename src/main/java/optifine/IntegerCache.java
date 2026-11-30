package optifine;

public class IntegerCache {
   private static final int CACHE_SIZE = 4096;
   private static final Integer[] cache = makeCache(4096);

   private static Integer[] makeCache(int i) {
      Integer[] ainteger = new Integer[i];

      for(int j = 0; j < i; ++j) {
         ainteger[j] = new Integer(j);
      }

      return ainteger;
   }

   public static Integer valueOf(int i) {
      return i >= 0 && i < 4096?cache[i]:new Integer(i);
   }
}
