package xyz.vladymyr.velix.util.collection;

public abstract class IndexedEnumCollection<T extends Enum> extends IndexedArrayCollection<T> {
   public IndexedEnumCollection(int var1, int[] var2, T[] var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public IndexedEnumCollection(int var1, int[] var2, T[] var3) {
      this(var1, var2, var3, -1);
   }

   public IndexedEnumCollection(int integer, int[] arr, T enum3) {
      this(integer, arr, (T[])enum3.getDeclaringClass().getEnumConstants());
   }
}
