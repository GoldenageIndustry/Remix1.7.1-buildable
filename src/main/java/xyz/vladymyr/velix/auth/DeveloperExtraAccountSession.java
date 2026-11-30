package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.crypto.CipherKeySpec;

public final class DeveloperExtraAccountSession extends RankSecurityContext {
   public DeveloperExtraAccountSession(String string) throws Exception {
      super(new SubscriptionResolverContext2(new CipherKeySpec(string, true), null, "_"), AccountRank.DEVELOPER_EXTRA);
      SecurityPermissionEntry.getMaxPermissionCount();
   }
}
