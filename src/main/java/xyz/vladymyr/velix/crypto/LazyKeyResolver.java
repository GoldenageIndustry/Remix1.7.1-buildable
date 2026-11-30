package xyz.vladymyr.velix.crypto;

import java.util.ArrayList;
import java.util.List;
import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.SubscriptionResolverType;
import xyz.vladymyr.velix.security.IntegrityVerifier;
import xyz.vladymyr.velix.util.LazyNamedObject;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.collection.IndexedCollection;
import xyz.vladymyr.velix.util.collection.IndexedResultResolver;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedCollectionMarker;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.collection.ManagedMap;
import xyz.vladymyr.velix.util.collection.ResultSupplier;
import xyz.vladymyr.velix.util.function.OutcomeFunction;

public final class LazyKeyResolver {
   private StringBuilder keyBuilder;
   private int supplierCount;
   private int resolvedKeyLength;
   private final ManagedMap<ResultSupplier, List<xyz.vladymyr.velix.util.function.ResultSupplier>> resultSuppliersByLazySupplier = ManagedCollectionFactory.createManagedMap();
   private ResultSupplier previousLazySupplier;
   private ResultSupplier currentLazySupplier;
   private String resolvedKey;
   private static Object lastObject;

   public ResultSupplier getPreviousLazySupplier() {
      return this.previousLazySupplier;
   }

   public ResultSupplier getCurrentLazySupplier() {
      return this.currentLazySupplier;
   }

   public int getSupplierCount() {
      return this.supplierCount;
   }

   public void resolveLazySupplier(Object object, ResultSupplier ahD) {
      if (ahD == null && this.currentLazySupplier != null) {
         ahD = this.currentLazySupplier;
      }

      ResultSupplier var4 = this.currentLazySupplier;
      this.currentLazySupplier = ahD;
      this.previousLazySupplier = var4;

      for (ManagedCollectionMarker var7 : ahD.getIndexedMatchers()) {
         for (IndexedResultResolver var10 : var7.getMatchedSuppliers()) {
            for (xyz.vladymyr.velix.util.function.ResultSupplier var12 : var7.getRemainingSuppliers()) {
               Object var13 = var10.resolveThrowing(var12);

               for (Object _obj_55 : var10.getResultSupplier()) {
                  IndexedCollection var16 = (IndexedCollection)_obj_55;
                  if (var16.getElementType() == var12.getClass()) {
                     ManagedList var17 = ManagedCollectionFactory.createManagedList();
                     var17.add(var16.get(var16.getModifier()));

                     for (int var21 : var16.getIndices()) {
                        var16.setIndex(var16.getModifier());
                        var16.removeAt(var21);
                        var17.add(var16.current());
                     }

                     OutcomeFunction var23 = var12.getOutcomeFunction();
                     Object var24 = var17.getList().contains(var13)
                        ? var23.applySuccess(new LazyNamedObject<>(IntegrityVerifier.INSTANCE, null, ""))
                        : var23.applyFailure(new NamedObject<>(SubscriptionResolverType.NUMBER_MANAGER, ""));
                     this.resolvedKeyLength++;
                     lastObject = object;
                     if (this.resolvedKeyLength < 14 && (var24.equals(AuthResultCode.SUCCESS8) || var24.equals(AuthResultCode.FAILED5))) {
                        String var25 = String.valueOf(var24);
                        char[] var26 = var25.toCharArray();
                        this.keyBuilder.append(var26[0]);
                        List var22 = this.resultSuppliersByLazySupplier.get(ahD);
                        if (var22 != null) {
                           var22.add(var12);
                           this.supplierCount++;
                        } else {
                           var22 = new ArrayList();
                           var22.add(var12);
                           this.supplierCount++;
                           this.resultSuppliersByLazySupplier.put(ahD, var22);
                        }
                     } else {
                        if (this.resolvedKey != null) {
                           this.resolvedKey.isEmpty();
                        }

                        this.resolvedKey = this.keyBuilder.toString();
                     }
                  }
               }
            }
         }
      }
   }

   public String getResolvedKey() {
      return this.resolvedKey;
   }

   public void resolveCurrentSupplier() {
      this.resolveLazySupplier(null, null);
   }

   public LazyKeyResolver(ResultSupplier ahD) {
      this(ahD, null);
   }

   public ManagedMap<ResultSupplier, List<xyz.vladymyr.velix.util.function.ResultSupplier>> getResultSupplierMap() {
      return this.resultSuppliersByLazySupplier;
   }

   public LazyKeyResolver(ResultSupplier ahD1, ResultSupplier ahD2) {
      this.currentLazySupplier = ahD1;
      this.previousLazySupplier = ahD2;
      this.keyBuilder = new StringBuilder();
   }
}
