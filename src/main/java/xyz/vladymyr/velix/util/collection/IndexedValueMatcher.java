package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.SubscriptionResolverType;
import xyz.vladymyr.velix.util.IndexedResultRegistry;

public final class IndexedValueMatcher implements ManagedCollectionMarker {
   private final IndexedArrayList<IndexedResultResolver> remainingSuppliers;
   private final IndexedArrayList<xyz.vladymyr.velix.util.function.ResultSupplier> matchedSuppliers = new IndexedArrayList<>();

   @Override
   public IndexedArrayList<IndexedResultResolver> getMatchedSuppliers() {
      return this.remainingSuppliers;
   }

   @Override
   public IndexedArrayList<xyz.vladymyr.velix.util.function.ResultSupplier> getRemainingSuppliers() {
      return this.matchedSuppliers;
   }

   public IndexedValueMatcher(Class<?> class1, Integer... arr) {
      this.remainingSuppliers = new IndexedArrayList<>();

      for (IndexedResultRegistry var5 : SubscriptionResolverType.getResolversForClass(class1)) {
         for (Integer var9 : arr) {
            var5.getResultSupplierMap().findValue(var9).ifPresent(this::recordMatch);
         }

         this.remainingSuppliers.remove(var5.getResultResolver());
      }
   }

   private void recordMatch(Object object) {
      this.matchedSuppliers.remove((xyz.vladymyr.velix.util.function.ResultSupplier)object);
   }
}
