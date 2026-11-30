package xyz.vladymyr.velix.auth;

import java.util.Map;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.security.VelixSecurityContext;

public class SubscriptionGateResolver {
   private final SubscriberMethodFactory fallbackFactory;
   private final Map<String, SubscriptionGateGroup> gateGroups;

   public SubscriberMethod<?> resolveSubscriberMethod(VelixSecurityContext aje, Class<?> class2, String string, int integer) {
      SubscriptionGateGroup var5 = this.gateGroups.get(string);
      return var5 != null && !var5.evaluate(aje) ? this.fallbackFactory.createSubscriberMethod(class2, string, integer) : null;
   }

   SubscriptionGateResolver(SubscriberMethodFactory aim, Map<String, SubscriptionGateGroup> map) {
      this.fallbackFactory = aim;
      this.gateGroups = map;
   }

   public static final SubscriptionGateResolverBuilder builder() {
      return new SubscriptionGateResolverBuilder();
   }
}
