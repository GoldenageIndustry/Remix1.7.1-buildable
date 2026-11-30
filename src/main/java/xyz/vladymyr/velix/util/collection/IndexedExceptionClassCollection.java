package xyz.vladymyr.velix.util.collection;

public abstract class IndexedExceptionClassCollection<T extends Exception> extends IndexedArrayCollection<Class<T>> {
   public IndexedExceptionClassCollection(int var1, int[] var2, Class<T>[] var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public IndexedExceptionClassCollection(int var1, int[] var2, Class<T>[] var3) {
      this(var1, var2, var3, -1);
   }
}
