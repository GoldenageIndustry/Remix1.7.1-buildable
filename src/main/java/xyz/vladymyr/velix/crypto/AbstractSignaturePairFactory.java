package xyz.vladymyr.velix.crypto;

import xyz.vladymyr.velix.util.PairFactory;
import xyz.vladymyr.velix.util.collection.IndexedArrayList;

public abstract class AbstractSignaturePairFactory implements PairFactory {
   private static boolean initialized;
   private final KeyPairGeneratorProvider keyPairGeneratorProvider;
   private final SignatureSigner signatureSigner;

   public static boolean isSupported() {
      return true;
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public AbstractSignaturePairFactory(SignatureSigner ajW, KeyPairGeneratorProvider ake) {
      initialize();
      this.signatureSigner = ajW;
      this.keyPairGeneratorProvider = ake;
   }

   public abstract IndexedArrayList<Byte> sign(byte[] var1) throws InvalidSignatureException, InvalidCryptographicKeyException;

   public static boolean initialize() {
      return initialized;
   }

   @Override
   public SignatureSigner getSignatureSigner() {
      return this.signatureSigner;
   }

   @Override
   public KeyPairGeneratorProvider getKeyPairGeneratorProvider() {
      return this.keyPairGeneratorProvider;
   }
}
