package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.rule.IntegerChecksumResultRule;

public final class IntegerIndexedArrayCollection extends IndexedArrayCollection<Integer> {
   public IntegerIndexedArrayCollection() {
      super(0, new int[0], new Integer[]{3, 147, 124890});
   }

   @Override
   public Class<? extends xyz.vladymyr.velix.util.function.ResultSupplier> getElementType() {
      return IntegerChecksumResultRule.class;
   }
}
