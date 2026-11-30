package xyz.vladymyr.velix.auth;

import java.util.Collections;
import xyz.vladymyr.velix.util.collection.ManagedList;

public enum SecurityPermissionRegistry {
   enumEntry;

   private static final SecurityPermissionRegistry[] VALUES = new SecurityPermissionRegistry[]{enumEntry};
   public static ManagedList<SecurityPermissionEntry> permissions;

   public SecurityPermissionEntry resolvePermission(ManagedList<SecurityPermissionEntry> agv, String string) {
      permissions = agv;
      BannedAccountPermissionResolver.getCachedEntities();

      for (SecurityPermissionEntry var5 : agv.getList()) {
         if (var5.getSecurityContext().getResolverContext().getCipherKeySpec().getAlgorithm().equals(string)) {
            return var5;
         }
      }

      try {
         return new SecurityPermissionEntry(new DeveloperExtraAccountSession(string), Collections.emptyList());
      } catch (Exception var6) {
         return new SecurityPermissionEntry(null, Collections.emptyList());
      }
   }
}
