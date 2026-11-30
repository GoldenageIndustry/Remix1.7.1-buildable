package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AccountRank;
import xyz.vladymyr.velix.auth.SubscriptionResolverContext;

public abstract class AbstractVelixSecurityContext implements VelixSecurityContext {
   private final SubscriptionResolverContext resolverContext;
   private static int[] RANK_ORIGINALS;
   private AccountRank accountRank;

   @Override
   public AccountRank getAccountRank() {
      return this.accountRank;
   }

   public static int[] getRankOriginals() {
      return RANK_ORIGINALS;
   }

   @Override
   public OperatingSystem getOperatingSystem() {
      return OperatingSystem.getCurrentPlatform();
   }

   public boolean isValid() {
      return this.accountRank != null;
   }

   public AbstractVelixSecurityContext(SubscriptionResolverContext aiB, AccountRank alS) {
      getRankOriginals();
      this.resolverContext = aiB;
      this.accountRank = alS;
      this.reset();
   }

   @Override
   public SubscriptionResolverContext getResolverContext() {
      return this.resolverContext;
   }

   public static void setRankOriginals(int[] arr) {
      RANK_ORIGINALS = arr;
   }
}
