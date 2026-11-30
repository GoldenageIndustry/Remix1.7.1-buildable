package xyz.vladymyr.velix.auth;

import java.util.function.Predicate;
import xyz.vladymyr.velix.security.VelixSecurityContext;

public class PredicateSubscriptionGate implements SubscriptionGate {
   private SubscriptionRequirement requirement;
   private String gateName;
   private Predicate<VelixSecurityContext> subscriberPredicate;

   @Override
   public SubscriptionRequirement getRequirement() {
      return this.requirement;
   }

   @Override
   public String getName() {
      return this.gateName;
   }

   public PredicateSubscriptionGate(String string, SubscriptionRequirement alP, Predicate<VelixSecurityContext> predicate) {
      SubscriptionRequirement.getLabel();
      this.gateName = string;
      this.requirement = alP;
      this.subscriberPredicate = predicate;
   }

   @Override
   public boolean isSubscriber(VelixSecurityContext aje) {
      return this.subscriberPredicate.test(aje);
   }
}
