package me.remix.client.security;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.auth.SubscriptionResolverContext;
import xyz.vladymyr.velix.crypto.CipherKeySpec;
import xyz.vladymyr.velix.security.VelixSecurityContext;
import xyz.vladymyr.velix.util.function.AbstractIdentifierPredicate;

public class FourDigitIdentifierPredicate extends AbstractIdentifierPredicate {
   final RemixClientBootstrap remixClient;

   public FourDigitIdentifierPredicate(RemixClientBootstrap ie, String string2, String string3, String[] arr) {
      super(string2, string3, arr);
      this.remixClient = ie;
   }

   @Override
   public boolean isEnabled() {
      RemixClientBootstrap.getIdentifierDigits();
      RemixClientBootstrap var2 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      if (var2 == null) {
         return false;
      }

      SecurityPermissionEntry var3 = var2.getSecurityPermissionEntry();
      if (var3 == null) {
         return false;
      }

      VelixSecurityContext var4 = var3.getSecurityContext();
      if (var4 == null) {
         return false;
      }

      SubscriptionResolverContext var5 = var4.getResolverContext();
      if (var5 == null) {
         return false;
      }

      CipherKeySpec var6 = var5.getCipherKeySpec();
      if (var6 == null) {
         return false;
      }

      String var7 = var6.getAlgorithm();
      if (var7 != null && !var7.isEmpty() && var7.length() >= 4 && var7.length() <= 4) {
         for (int var9 = 0; var9 < var7.length(); var9++) {
            char var10 = var7.charAt(var9);
            boolean var8 = '0' <= var10 && var10 <= '9';
            if (!var8) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
