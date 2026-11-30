package xyz.vladymyr.velix.security;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.auth.AccountRank;
import xyz.vladymyr.velix.util.NamedObject;

public final class JvmSecurityPropertyValue extends NamedObject<String> {
   private JvmPropertyResolver jvmPropertyResolver;
   public static String DEFAULT_VALUE = "xD";
   public static String PROPERTY_NAME = "haha";
   private JvmArgumentInspector jvmArgumentInspector;
   public static String FALLBACK_VALUE = "lol";
   private static String seed;

   public static void initializeSeed(String string) {
      seed = string;
   }

   public String resolveRankSpecificValue() {
      String var1 = resolveValue();

      AccountRank var6;
      try {
         var6 = RemixClientSecurityBootstrap.INSTANCE
            .getTuple()
            .getInvalidHwidFailureRecorder()
            .getSecurityPermissionEntry()
            .getSecurityContext()
            .getAccountRank();
      } catch (Exception var5) {
         var6 = AccountRank.USER_LOL;
         return String.valueOf(var6.ordinal());
      }

      if (var6.equals(AccountRank.BETA_TESTER_EXTRA)) {
         return (String)super.cy();
      }

      String var3 = RemixClientSecurityBootstrap.INSTANCE
            .getTuple()
            .getSecurityPermissionEntry()
            .getSecurityContext()
            .getAccountRank()
            .equals(AccountRank.DEVELOPER)
         ? DEFAULT_VALUE
         : "jdwp";
      JvmPropertyResolver var4 = JvmPropertyResolver.wrapResolver(
         JvmPropertyResolver.wrapResolver(
               JvmPropertyResolver.wrapResolver(
                     JvmPropertyResolver.wrapResolver(
                           JvmPropertyResolver.wrapResolver(
                                 JvmPropertyResolver.wrapResolver(
                                       JvmPropertyResolver.wrapResolver(this.jvmPropertyResolver.resolveProperty("-Xverify:none", DEFAULT_VALUE))
                                          .resolveProperty("DisableAttachMechanism", DEFAULT_VALUE)
                                    )
                                    .resolveProperty("-Xbootclasspath", DEFAULT_VALUE)
                              )
                              .resolveProperty("-Xrun", DEFAULT_VALUE)
                        )
                        .resolveProperty(var3, DEFAULT_VALUE)
                  )
                  .resolveProperty("-Xdebug", DEFAULT_VALUE)
            )
            .resolveProperty("-Xrunjdwp", DEFAULT_VALUE)
      );
      return var4.isNullResolver(var4) ? (String)var4.resolveProperty("", DEFAULT_VALUE) : FALLBACK_VALUE;
   }

   public String cy() {
      return this.resolveRankSpecificValue();
   }

   public static String resolveValue() {
      return "yhluG";
   }

   public JvmSecurityPropertyValue(JvmArgumentInspector afS) {
      super(DEFAULT_VALUE, "");
      this.jvmArgumentInspector = afS;
      this.jvmPropertyResolver = new JvmPropertyResolver(afS);
   }

   static {
      initializeSeed("yhluG");
   }
}
