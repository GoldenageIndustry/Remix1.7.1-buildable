package xyz.vladymyr.velix.util.collection;

public interface IndexedCollection<T> {
   T current();

   boolean hasNext();

   int[] getIndices();

   void setIndex(int var1);

   T get(int var1);

   Class<? extends xyz.vladymyr.velix.util.function.ResultSupplier> getElementType();

   T[] toArray();

   void removeAt(int var1);

   int getModifier();
}
