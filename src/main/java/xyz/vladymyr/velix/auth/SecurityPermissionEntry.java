package xyz.vladymyr.velix.auth;

import java.io.Serializable;
import java.util.List;
import xyz.vladymyr.velix.security.VelixSecurityContext;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class SecurityPermissionEntry implements Serializable {
   private final ManagedList<String> managedPermissions;
   private final VelixSecurityContext securityContext;
   private static int MAX_PERMISSION_COUNT;

   public ManagedList<String> getManagedPermissions() {
      return this.managedPermissions;
   }

   public VelixSecurityContext getSecurityContext() {
      return this.securityContext;
   }

   public static void setMaxPermissionCount(int integer) {
      MAX_PERMISSION_COUNT = integer;
   }

   public boolean isFull() {
      return this.securityContext instanceof DeveloperExtraAccountSession;
   }

   public static int getDefaultMaxPermissionCount() {
      return 20;
   }

   public static int getMaxPermissionCount() {
      return MAX_PERMISSION_COUNT;
   }

   public SecurityPermissionEntry(VelixSecurityContext aje, List<String> list) {
      this.securityContext = aje;
      this.managedPermissions = ManagedCollectionFactory.wrapManagedList(list);
   }

   public boolean isAtLimit() {
      return this.securityContext == null;
   }

   public boolean hasPermissions() {
      return this.securityContext instanceof BannedAccountSession;
   }
}
