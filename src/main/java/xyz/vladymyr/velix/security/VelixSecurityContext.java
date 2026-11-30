package xyz.vladymyr.velix.security;

import java.io.Serializable;
import xyz.vladymyr.velix.auth.AccountRank;
import xyz.vladymyr.velix.auth.SubscriptionResolverContext;
import xyz.vladymyr.velix.auth.ValidationStateEntry;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public interface VelixSecurityContext extends Serializable {
   ManagedMap<String, SubscriberMethod<?>> getSubscriberMethods();

   OperatingSystem getOperatingSystem();

   SubscriptionResolverContext getResolverContext();

   ValidationStateEntry getValidationState();

   void reset();

   AccountRank getAccountRank();
}
