package xyz.vladymyr.velix.util.collection;

public abstract class IndexedNumberCollection<T extends Number> extends IndexedArrayCollection<T> {
   protected IndexedNumberCollection(int var1, int[] var2, T[] var3) {
      this(var1, var2, var3, -1);
   }

   protected IndexedNumberCollection(int var1, int[] var2, T[] var3, int var4) {
      super(var1, var2, var3, var4);
      IndexedArrayCollection.validateIndices();
   }
}
