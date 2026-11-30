package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.rule.DoubleChecksumResultRule;

public final class IndexedDoubleArrayCollection extends IndexedArrayCollection<Double> {
   public IndexedDoubleArrayCollection() {
      super(4, new int[0], new Double[]{956747.0, null, null, null, null, null, null, null, null});
      int[] var10002 = new int[0];
      Double[] var10003 = new Double[]{
         956747.0,
         Double.longBitsToDouble(7362381029L),
         Double.longBitsToDouble(4503599627370496L),
         267467.0,
         Double.longBitsToDouble(98123L),
         Double.longBitsToDouble(9218868437227405312L),
         1.24923067E8,
         634067.0,
         Double.longBitsToDouble(1L)
      };
   }

   @Override
   public Class<? extends xyz.vladymyr.velix.util.function.ResultSupplier> getElementType() {
      return DoubleChecksumResultRule.class;
   }
}
