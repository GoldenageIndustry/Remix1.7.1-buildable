package xyz.vladymyr.velix.auth;

import java.util.HashMap;
import java.util.Map;

public class SubscriptionGateResolverBuilder {
   private SubscriberMethodFactory fallbackFactory;
   private static final Map<String, SubscriptionGateGroup> GATE_GROUPS = new HashMap<>();

   public SubscriptionGateResolverBuilder addGateGroup(String string, SubscriptionGateGroup aik) {
      GATE_GROUPS.put(string, aik);
      return this;
   }

   public SubscriptionGateResolverBuilder fallbackFactory(SubscriberMethodFactory aim) {
      this.fallbackFactory = aim;
      return this;
   }

   public SubscriptionGateResolver build() {
      if (this.fallbackFactory == null) {
         throw new IllegalStateException("You must finish building the permission provider!");
      } else {
         return new SubscriptionGateResolver(this.fallbackFactory, GATE_GROUPS);
      }
   }
}
