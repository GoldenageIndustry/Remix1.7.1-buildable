package xyz.vladymyr.velix.crypto;

import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public final class RsaKeyPairGeneratorProvider extends AbstractKeyPairGeneratorProvider {
   public static final String RSA_ALGORITHM = "RSA";
   private static final int DEFAULT_KEY_SIZE = 1024;
   private RsaKeyPair cachedKeyPair;

   public RsaKeyPairGeneratorProvider(int integer) throws NoSuchAlgorithmException {
      this("RSA", integer);
   }

   public RsaKeyPairGeneratorProvider() throws NoSuchAlgorithmException {
      this("RSA", 1024);
   }

   @Override
   public RsaKeyPair getRsaKeyPair() {
      RsaKeyPair.isInitialized();
      RsaKeyPair var2 = new RsaKeyPair(this.getKeyPairGenerator().genKeyPair());
      if (this.cachedKeyPair != null) {
         return this.cachedKeyPair;
      }

      this.cachedKeyPair = var2;
      return this.cachedKeyPair;
   }

   public RsaKeyPairGeneratorProvider(String string, int integer) throws NoSuchAlgorithmException {
      super(KeyPairGenerator.getInstance(string), integer);
   }
}
