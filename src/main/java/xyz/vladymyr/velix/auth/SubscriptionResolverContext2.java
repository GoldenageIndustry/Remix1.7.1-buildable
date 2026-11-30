package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverRegistry;
import xyz.vladymyr.velix.crypto.CertificateHashFunction;
import xyz.vladymyr.velix.crypto.CipherKeySpec;
import xyz.vladymyr.velix.crypto.FinalDecryptionException;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.util.exception.NegativeArraySizeError;

public final class SubscriptionResolverContext2 implements SubscriptionResolverContext {
   public static final SubscriptionResolverRegistry RESOLVER_REGISTRY = new SubscriptionResolverRegistryImpl();
   private final String fallbackCertificateHash = "7044411FD9BE96A0762CC95353AD2195";
   private int hashSeed;
   private String resolvedCertificateHash;
   private final CipherKeySpec cipherKeySpec;

   @Override
   public SubscriptionResolverRegistry getResolverRegistry() {
      return RESOLVER_REGISTRY;
   }

   @Override
   public CipherKeySpec getCipherKeySpec() {
      return this.cipherKeySpec;
   }

   public SubscriptionResolverContext2(CipherKeySpec aiC, String string2, String string3) throws Exception {
      CipherKeySpec.isCaseSensitive();
      this.hashSeed = new FinalDecryptionException().hashCode();
      this.cipherKeySpec = aiC;
      this.resolvedCertificateHash = string3 != null ? string3 : this.computeCertificateHash(string2);
      if (this.resolvedCertificateHash.equals("7044411FD9BE96A0762CC95353AD2195")) {
         this.hashSeed = new NegativeArraySizeError().hashCode();
         this.resolvedCertificateHash = this.computeCertificateHash(string2);
      }
   }

   public SubscriptionResolverContext2(String string1, String string2, String string3) throws Exception {
      this(new CipherKeySpec(string1, true), string2, string3);
   }

   @Override
   public String getFallbackCertificateHash() {
      return this.resolvedCertificateHash;
   }

   private String computeCertificateHash(String string) throws NoSuchAlgorithmException {
      return CertificateHashFunction.INSTANCE.computeCertificateHash(string, RESOLVER_REGISTRY, this.hashSeed);
   }

   public SubscriptionResolverContext2(String string1, String string2) throws Exception {
      this(new CipherKeySpec(string1, true), string2, null);
   }

   static {
      try {
         RESOLVER_REGISTRY.reset();
      } catch (InvalidSignatureException | InvalidKeyException | NoSuchAlgorithmException var2) {
         var2.printStackTrace();
      }
   }
}
