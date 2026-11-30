package xyz.vladymyr.velix.util.collection;

public class IndexedResultResolverList<T, M extends xyz.vladymyr.velix.util.function.ResultSupplier> implements IndexedResultResolver<T, M> {
   private final IndexedArrayList<IndexedCollection<T>> collections;

   @Override
   public IndexedArrayList<IndexedCollection<T>> getResultSupplier() {
      return this.collections;
   }

   @Override
   public T resolveThrowing(M afN) {
      return (T)afN.getResultValue();
   }

   public IndexedResultResolverList(IndexedCollection<T>... arr) {
      this.collections = new IndexedArrayList<>(arr);
   }
}
