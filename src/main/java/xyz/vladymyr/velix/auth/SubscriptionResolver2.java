package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.security.VelixSecurityContext;
import xyz.vladymyr.velix.util.collection.ManagedList;

public interface SubscriptionResolver2 {
   ManagedList<SecurityPermissionEntry> resolve(VelixSecurityContext var1) throws Exception;
}
