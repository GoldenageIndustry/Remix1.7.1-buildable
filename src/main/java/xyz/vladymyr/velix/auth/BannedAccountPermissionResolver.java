package xyz.vladymyr.velix.auth;

import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.security.NamedSecuredResource;
import xyz.vladymyr.velix.security.VelixSecurityContext;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public class BannedAccountPermissionResolver implements SubscriptionResolver2 {
   private final NamedSecuredResource permissionProvider;
   private static Entity[] cachedEntities;

   public NamedSecuredResource getPermissionProvider() {
      return this.permissionProvider;
   }

   public static void setCachedEntities(Entity[] arr) {
      cachedEntities = arr;
   }

   public static Entity[] getCachedEntities() {
      return cachedEntities;
   }

   public BannedAccountPermissionResolver(NamedSecuredResource afi) {
      this.permissionProvider = afi;
   }

   /**
    * Local decision: the ban gate (which only resolved entries for
    * BannedAccountSession contexts) is gone. Any context receives the local grant.
    */
   @Override
   public ManagedList<SecurityPermissionEntry> resolve(VelixSecurityContext aje) throws Exception {
      ManagedList<SecurityPermissionEntry> granted = ManagedCollectionFactory.createManagedList();
      granted.add(OfflineGrantFactory.create(OfflineGrantFactory.DEFAULT_UID));
      return granted;
   }
}
