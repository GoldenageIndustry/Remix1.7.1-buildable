package xyz.vladymyr.velix.auth;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.crypto.CipherKeySpec;

public final class BannedAccountSession extends RankSecurityContext {
   private static final String SESSION_KEY = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("g");
   private static final String FALLBACK_KEY = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("I");
   private static final String BANNED_KEY = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("ARCFOUR");
   private static final String SERVICE_URL = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("lskF3bCuNKs84XIk");

   public BannedAccountSession() throws Exception {
      super(new SubscriptionResolverContext2(new CipherKeySpec(SESSION_KEY, true), null, null), AccountRank.BANNED_LOL);
      SecurityPermissionEntry.getDefaultMaxPermissionCount();
   }

   public static String getServiceUrl() {
      return SERVICE_URL;
   }

   public static String getBannedKey() {
      return BANNED_KEY;
   }

   public static RankSecurityContext createBannedAccount() {
      try {
         return new BannedAccountSession();
      } catch (Exception var3) {
         try {
            return new DeveloperExtraAccountSession(FALLBACK_KEY);
         } catch (Exception var2) {
            return null;
         }
      }
   }
}
