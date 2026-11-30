package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.util.collection.IndexedArrayList;
import xyz.vladymyr.velix.util.collection.IndexedCollection;
import xyz.vladymyr.velix.util.collection.IndexedResultResolver;
import xyz.vladymyr.velix.util.collection.ManagedMap;
import xyz.vladymyr.velix.util.function.ResultSupplier;

public class IndexedResultRegistry<M extends ResultSupplier, T> {
   private final ManagedMap<Integer, M> resultSupplierMap;
   private static String[] RESULT_KEYS;
   private final IndexedArrayList<IndexedCollection<T>> indexedCollections;
   private final IndexedResultResolver<T, M> resultResolver;

   public static String[] getResultKeys() {
      return RESULT_KEYS;
   }

   public static void setResultKeys(String[] arr) {
      RESULT_KEYS = arr;
   }

   public IndexedResultRegistry(ManagedMap<Integer, M> agy, IndexedResultResolver<T, M> ahH) {
      this.resultSupplierMap = agy;
      this.resultResolver = ahH;
      this.indexedCollections = ahH.getResultSupplier();
   }

   public IndexedArrayList<IndexedCollection<T>> getIndexedCollections() {
      return this.indexedCollections;
   }

   public ManagedMap<Integer, M> getResultSupplierMap() {
      return this.resultSupplierMap;
   }

   public IndexedResultResolver<T, M> getResultResolver() {
      return this.resultResolver;
   }
}
