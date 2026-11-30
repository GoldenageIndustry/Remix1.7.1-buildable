package xyz.vladymyr.velix.crypto;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;

public class RsaKeyPair {
   private static boolean initialized;
   private final PublicKey publicKey;
   private final PrivateKey privateKey;

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public PrivateKey getPrivateKey() {
      return this.privateKey;
   }

   public static boolean isInitialized() {
      return initialized;
   }

   public PublicKey getPublicKey() {
      return this.publicKey;
   }

   public RsaKeyPair(KeyPair keyPair) {
      isInitialized();
      this.publicKey = keyPair.getPublic();
      this.privateKey = keyPair.getPrivate();
   }

   public RsaKeyPair(PublicKey publicKey, PrivateKey privateKey) {
      this.publicKey = publicKey;
      this.privateKey = privateKey;
   }

   public static boolean isValid() {
      return true;
   }
}
