package xyz.vladymyr.velix.util.collection;

public abstract class IndexedArrayCollection<T> implements IndexedCollection<T> {
   private final int modifier;
   private int currentIndex;
   private static int[] EMPTY_INDICES;
   private final int[] indices;
   private final T[] elements;

   @Override
   public int[] getIndices() {
      return this.indices;
   }

   @Override
   public void setIndex(int integer) {
      this.currentIndex = integer;
   }

   public static void setIndices(int[] arr) {
      EMPTY_INDICES = arr;
   }

   @Override
   public boolean hasNext() {
      return this.indices != null && this.indices.length != 0;
   }

   @Override
   public void removeAt(int integer) {
      validateIndices();
      this.currentIndex += integer;
   }

   @Override
   public int getModifier() {
      return this.modifier;
   }

   @Override
   public T current() {
      return this.toArray()[this.currentIndex];
   }

   @Override
   public T[] toArray() {
      return this.elements;
   }

   public IndexedArrayCollection(int var1, int[] var2, T[] var3, int var4) {
      this.modifier = var1;
      this.indices = var2;
      this.elements = var3;
      this.currentIndex = var4;
   }

   public IndexedArrayCollection(int var1, int[] var2, T[] var3) {
      this(var1, var2, var3, -1);
   }

   public static int[] validateIndices() {
      return EMPTY_INDICES;
   }

   @Override
   public T get(int integer) {
      return this.toArray()[integer];
   }
}
