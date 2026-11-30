package xyz.vladymyr.velix.crypto;

import java.security.KeyPairGenerator;

public abstract class AbstractKeyPairGeneratorProvider implements KeyPairGeneratorProvider {
   private final KeyPairGenerator keyPairGenerator;

   @Override
   public KeyPairGenerator getKeyPairGenerator() {
      return this.keyPairGenerator;
   }

   public AbstractKeyPairGeneratorProvider(KeyPairGenerator keyPairGenerator, int integer) {
      this.keyPairGenerator = keyPairGenerator;
      this.initializeKeySize(integer);
   }
}
