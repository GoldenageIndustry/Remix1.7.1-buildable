package xyz.vladymyr.velix.crypto;

import java.security.KeyPairGenerator;

public interface KeyPairGeneratorProvider {
   KeyPairGenerator getKeyPairGenerator();

   default void initializeKeySize(int integer) {
      KeyPairGenerator var2 = this.getKeyPairGenerator();
      if (var2 != null) {
         var2.initialize(integer);
      }
   }

   RsaKeyPair getRsaKeyPair();
}
