package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.AuthResultCodeLongSupplier;

public final class LongIndexedArrayCollection extends IndexedArrayCollection<Long> {
   public LongIndexedArrayCollection() {
      this(createIndices(), createValues());
   }

   private LongIndexedArrayCollection(int[] var10002, Long[] var10003) {
      super(6, var10002, var10003);
   }

   private static int[] createIndices() {
      return new int[]{2, 3, -6, -2, 7};
   }

   private static Long[] createValues() {
      return new Long[]{
         7260872569L,
         74499426L,
         9909285487L,
         96798945916L,
         6715606727L,
         3331488701L,
         6624732569L,
         8917260L,
         1305813L,
         637445813L,
         96783385588L,
         75436708L,
         60363724L,
         92179971L
      };
   }

   @Override
   public Class<? extends xyz.vladymyr.velix.util.function.ResultSupplier> getElementType() {
      return AuthResultCodeLongSupplier.class;
   }
}
