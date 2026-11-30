package xyz.vladymyr.velix.auth;

import java.util.HashSet;
import java.util.Set;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.security.VelixSecurityContext;

public class SubscriptionGateGroup {
   private String name;
   private Set<SubscriptionGate> failedGates;
   private Set<SubscriptionGate> gates;

   public Set<SubscriptionGate> getGates() {
      return this.gates;
   }

   public Set<SubscriptionGate> getFailedGates() {
      return this.failedGates;
   }

   public boolean hasGates() {
      return this.gates != null && !this.gates.isEmpty();
   }

   public boolean hasFailedPassableGate() {
      SubscriberMethod.hasPriority();
      boolean var2 = false;
      if (this.failedGates != null && !this.failedGates.isEmpty()) {
         for (SubscriptionGate var4 : this.failedGates) {
            if (var4.isPassable()) {
               var2 = true;
               break;
            }
         }
      }

      return var2;
   }

   public void addGate(SubscriptionGate aiz) {
      if (this.gates == null) {
         this.gates = new HashSet<>();
      }

      this.gates.add(aiz);
   }

   public String getName() {
      return this.name;
   }

   public boolean evaluate(VelixSecurityContext aje) {
      SubscriberMethod.hasPriority();
      boolean var3 = false;
      boolean var4 = false;
      if (this.hasGates()) {
         for (SubscriptionGate var6 : this.getGates()) {
            var3 |= !var6.isSubscriber(aje);
            if (var3) {
               this.addFailedGate(var6);
            }
         }

         var4 |= this.hasFailedPassableGate();
      }

      return !var4;
   }

   public void addFailedGate(SubscriptionGate aiz) {
      if (this.failedGates == null) {
         this.failedGates = new HashSet<>();
      }

      this.failedGates.add(aiz);
   }

   public SubscriptionGateGroup(String string) {
      this.name = String.format("%s_check", string);
   }
}
