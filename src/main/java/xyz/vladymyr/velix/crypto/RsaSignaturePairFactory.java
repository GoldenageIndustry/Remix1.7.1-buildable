package xyz.vladymyr.velix.crypto;

import xyz.vladymyr.velix.util.collection.IndexedArrayList;

public final class RsaSignaturePairFactory extends AbstractSignaturePairFactory {
   @Override
   public IndexedArrayList<Byte> sign(byte[] arr) throws InvalidSignatureException, InvalidCryptographicKeyException {
      AbstractSignaturePairFactory.isSupported();
      RsaKeyPair var3 = this.getKeyPairGeneratorProvider().getRsaKeyPair();
      return this.getSignatureSigner().sign(var3, arr);
   }

   public RsaSignaturePairFactory(SignatureSigner ajW, KeyPairGeneratorProvider ake) {
      super(ajW, ake);
   }
}
