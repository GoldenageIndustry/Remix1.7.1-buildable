package xyz.vladymyr.velix.util.collection;

public interface IndexedResultResolver<T, M extends xyz.vladymyr.velix.util.function.ResultSupplier> {
   T resolveThrowing(M var1);

   IndexedArrayList<IndexedCollection<T>> getResultSupplier();
}
