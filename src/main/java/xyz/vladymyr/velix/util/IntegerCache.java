package xyz.vladymyr.velix.util;

public class IntegerCache {
   private static final int CACHE_SIZE = 4096;
   private static final Integer[] INTEGER_CACHE = createCache(4096);

   private static Integer[] createCache(int integer) {
      Integer[] var1 = new Integer[integer];

      for (int var2 = 0; var2 < integer; var2++) {
         var1[var2] = new Integer(var2);
      }

      return var1;
   }

   public static Integer valueOf(int integer) {
      return integer >= 0 && integer < 4096 ? INTEGER_CACHE[integer] : new Integer(integer);
   }
}
