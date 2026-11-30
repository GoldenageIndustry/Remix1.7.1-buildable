package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.security.indirection.AbstractSwitchResolver;
import xyz.vladymyr.velix.util.function.NotThirtyTwoLengthPredicate;
import xyz.vladymyr.velix.util.function.StringIdentityFunction;

public final class AccountRankSwitchResolver extends AbstractSwitchResolver<String> {
   public AccountRank resolveRank(String string) {
      AbstractSwitchResolver.getLabels();
      AccountRank var3 = AccountRank.BETA_TESTER_EXTRA;
      if (this.getPredicate().test(string)) {
         return var3;
      }

      String var4 = this.getValueFunction().apply(string);
      if (var3.matchesRankName(var4)) {
         AccountRank[] var5 = AccountRank.values();
         int var6 = 0;

         for (int var7 = var5.length; var6 < var7; var6++) {
            AccountRank var8 = var5[var6];
            if (var8.getRankName().equals(var4)) {
               var3 = var8;
               break;
            }
         }
      }

      return var3;
   }

   public AccountRankSwitchResolver() {
      super(new NotThirtyTwoLengthPredicate(), new StringIdentityFunction());
   }

   public AccountRank resolve(String object) {
      return this.resolveRank(object);
   }
}
