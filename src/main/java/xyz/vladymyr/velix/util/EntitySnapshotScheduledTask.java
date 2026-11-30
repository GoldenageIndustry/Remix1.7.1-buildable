package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.auth.SubscriptionResolverType;

public abstract class EntitySnapshotScheduledTask extends EntitySnapshotTimerTask {
   private volatile SubscriptionResolverType snapshotCallback;
   public static boolean snapshotStarted;

   public EntitySnapshotScheduledTask(SubscriptionResolverType alJ) {
      this.snapshotCallback = alJ;
      EntitySnapshotTimerTask.getSnapshotEntities();
      snapshotStarted = true;
   }

   public void setSnapshotCallback(SubscriptionResolverType alJ) {
      this.snapshotCallback = alJ;
   }

   public SubscriptionResolverType getSnapshotCallback() {
      return this.snapshotCallback;
   }
}
