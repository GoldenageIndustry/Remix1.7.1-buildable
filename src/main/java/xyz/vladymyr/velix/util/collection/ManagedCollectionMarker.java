package xyz.vladymyr.velix.util.collection;

public interface ManagedCollectionMarker {
   IndexedArrayList<xyz.vladymyr.velix.util.function.ResultSupplier> getRemainingSuppliers();

   IndexedArrayList<IndexedResultResolver> getMatchedSuppliers();
}
