package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.crypto.LazyKeyResolver;
import xyz.vladymyr.velix.util.EntitySnapshotScheduledTask;

public final class LazyKeyResolutionTask extends EntitySnapshotScheduledTask {
   private static String resolvedKey;

   @Override
   public void run() {
      resolveResolvedKey();
      LazyKeyResolver var10001 = this.getSnapshotCallback().getKeyResolver();
      this.getSnapshotCallback();
      var10001.resolveLazySupplier(this, SubscriptionResolverType.MIXED_TYPE_VALUE_SUPPLIER);
   }

   public static String resolveResolvedKey() {
      return resolvedKey;
   }

   public static void setResolvedKey(String string) {
      resolvedKey = string;
   }

   public LazyKeyResolutionTask(SubscriptionResolverType alJ) {
      super(alJ);
   }
}
