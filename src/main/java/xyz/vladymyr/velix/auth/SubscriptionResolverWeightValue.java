package xyz.vladymyr.velix.auth;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverRegistry;
import xyz.vladymyr.velix.util.NamedObject;

public final class SubscriptionResolverWeightValue extends NamedObject<Float> {
   private static int[] ordinalTable;

   public Float cy() {
      return this.getResolverWeight();
   }

   public Float getResolverWeight() {
      getOrdinalTable();
      SubscriptionResolverRegistry var2 = SubscriptionResolverContext2.RESOLVER_REGISTRY;

      AccountRank var6;
      try {
         var6 = RemixClientSecurityBootstrap.INSTANCE
            .getTuple()
            .getInvalidHwidFailureRecorder()
            .getSecurityPermissionEntry()
            .getSecurityContext()
            .getAccountRank();
      } catch (Exception var5) {
         var6 = AccountRank.BANNED_LOL;
         return (float)var6.ordinal();
      }

      if (var6.equals(AccountRank.BETA_TESTER_EXTRA)) {
         return (Float)super.cy();
      }

      if (var2.size() == 13) {
         this.setValue(Float.intBitsToFloat(-8388608));
      }

      return (Float)super.cy();
   }

   public static int[] getOrdinalTable() {
      return ordinalTable;
   }

   public SubscriptionResolverWeightValue() {
      super(Float.intBitsToFloat(8388608), "");
   }

   public static void setOrdinalTable(int[] arr) {
      ordinalTable = arr;
   }
}
