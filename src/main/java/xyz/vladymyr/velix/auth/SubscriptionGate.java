package xyz.vladymyr.velix.auth;

import java.io.Serializable;
import xyz.vladymyr.velix.security.VelixSecurityContext;

public interface SubscriptionGate extends Serializable {
   boolean isSubscriber(VelixSecurityContext var1);

   String getName();

   SubscriptionRequirement getRequirement();

   default boolean isPassable() {
      return this.getRequirement() == SubscriptionRequirement.PASSABLE;
   }

   default boolean requiresValues() {
      return this.getRequirement() == SubscriptionRequirement.VALUES;
   }
}
