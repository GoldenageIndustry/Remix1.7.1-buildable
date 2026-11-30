package xyz.vladymyr.velix.auth;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.security.AbstractVelixSecurityContext;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public class RankSecurityContext extends AbstractVelixSecurityContext {
   private ManagedMap<String, SubscriberMethod<?>> subscriberMethods;
   private ValidationStateEntry validationState = new ValidationStateEntry(ValidationState.INVALID);

   public boolean hasSubscriberMethods() {
      return this.subscriberMethods != null && !this.subscriberMethods.get().isEmpty();
   }

   private Map<String, SubscriberMethod<?>> collectSubscriberMethods() {
      HashMap var2 = null;
      SubscriberMethod[] var3 = this.getAccountRank().getEnumConstants();
      AbstractVelixSecurityContext.getRankOriginals();

      for (SubscriberMethod var6 : var3) {
         String var7 = var6.getMethodName();
         if (var2 == null) {
            var2 = new HashMap();
         }

         if (var2.containsKey(var7)) {
            SubscriberMethod var8 = (SubscriberMethod)var2.get(var7);
            boolean var9 = var8.getTarget() == var6.getTarget();
            boolean var10 = var8.getPriorityLevel() == var6.getPriorityLevel();
            if (var9 && !var10 && var8.getPriorityLevel() < var6.getPriorityLevel()) {
               var2.put(var7, var6);
            } else if (!var9) {
               var2.put(String.format("%s-resource=%s", var7, var6.getTarget()), var6);
            }
         } else {
            var2.put(var7, var6);
         }
      }

      return var2 == null ? Collections.emptyMap() : var2;
   }

   @Override
   public ManagedMap<String, SubscriberMethod<?>> getSubscriberMethods() {
      if (!this.hasSubscriberMethods()) {
         this.reset();
      }

      return this.subscriberMethods;
   }

   @Override
   public ValidationStateEntry getValidationState() {
      return this.validationState;
   }

   public RankSecurityContext(SubscriptionResolverContext aiB, AccountRank alS) {
      super(aiB, alS);
   }

   @Override
   public void reset() {
      this.subscriberMethods = ManagedCollectionFactory.wrapManagedMap(this.collectSubscriberMethods());
   }
}
