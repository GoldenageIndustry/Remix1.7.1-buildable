package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.collection.IndexedArrayList;
import xyz.vladymyr.velix.util.collection.IndexedValueMatcher;
import xyz.vladymyr.velix.util.collection.ManagedCollectionMarker;

public final class IndexedResultSupplier implements xyz.vladymyr.velix.util.collection.ResultSupplier {
   private final IndexedArrayList<ManagedCollectionMarker> indexedMatchers;

   public IndexedResultSupplier(IndexedValueMatcher... arr) {
      this.indexedMatchers = new IndexedArrayList<>(arr);
   }

   @Override
   public IndexedArrayList<ManagedCollectionMarker> getIndexedMatchers() {
      return this.indexedMatchers;
   }
}
