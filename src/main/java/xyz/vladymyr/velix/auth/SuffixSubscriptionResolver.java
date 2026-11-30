package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverAjP;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public final class SuffixSubscriptionResolver implements SubscriptionResolver {
   @Override
   public SignedCredentials resolve(ScriptFunction aiH) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      SubscriptionResolverAjP.getEntities();
      String var3 = (String)((MethodFunction)aiH).apply("PROCESSOR_ARCHITECTURE");
      String var4 = (String)((MethodFunction)aiH).apply("PROCESSOR_ARCHITEW6432");

      boolean var5;
      try {
         var5 = var3.endsWith("64");
      } catch (NullPointerException var7) {
         var5 = false;
      }

      String var6 = var5 || var4 != null && var4.endsWith("64") ? "64" : "32";
      return new SignedCredentials("system architecture", var6);
   }

   @Override
   public String getIdentifier() {
      return "gE";
   }
}
