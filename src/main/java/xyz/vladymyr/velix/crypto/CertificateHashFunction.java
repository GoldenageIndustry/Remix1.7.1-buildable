package xyz.vladymyr.velix.crypto;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import xyz.vladymyr.velix.auth.SubscriptionResolverRegistryImpl;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverRegistry;

public enum CertificateHashFunction {
   INSTANCE;

   private static final CertificateHashFunction[] VALUES = new CertificateHashFunction[]{INSTANCE};
   private static final String DEFAULT_HASH_ALGORITHM = "MD5";

   public String computeCertificateHash(String string, SubscriptionResolverRegistry akp, int integer) throws NoSuchAlgorithmException {
      MessageDigest var5 = MessageDigest.getInstance(string == null ? "MD5" : string);
      SubscriptionResolverRegistryImpl var6 = (SubscriptionResolverRegistryImpl)akp;
      Collection var7 = var6.resolverEntries.values();
      SignedCredentials[] var8 = (SignedCredentials[])var7.toArray(new SignedCredentials[var7.size()]);
      List var9 = Arrays.asList(Arrays.copyOfRange(var8, 0, integer));
      int var10 = 0;

      for (int var11 = var9.size(); var10 < var11; var10++) {
         SignedCredentials var12 = (SignedCredentials)var9.get(var10);
         var5.update(var12.getEncodedCredentials().getExtra().getBytes());
      }

      StringBuilder var15 = new StringBuilder();
      byte[] var16 = var5.digest();
      int var17 = 0;

      for (int var13 = var16.length; var17 < var13; var17++) {
         byte var14 = var16[var17];
         var15.append(String.format("%x", var14).toUpperCase());
      }

      return var15.toString();
   }
}
