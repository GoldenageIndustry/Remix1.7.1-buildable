package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.rule.FloatChecksumResultRule;

public final class IndexedFloatArrayCollection extends IndexedArrayCollection<Float> {
   public IndexedFloatArrayCollection() {
      super(2, new int[0], new Float[]{Float.intBitsToFloat(8388608), Float.intBitsToFloat(20935320), Float.intBitsToFloat(-8388608)});
   }

   @Override
   public Class<? extends xyz.vladymyr.velix.util.function.ResultSupplier> getElementType() {
      return FloatChecksumResultRule.class;
   }
}
