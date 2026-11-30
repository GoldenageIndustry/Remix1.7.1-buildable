package xyz.vladymyr.velix.crypto;

import java.security.InvalidKeyException;
import java.security.Signature;
import xyz.vladymyr.velix.util.collection.IndexedArrayList;

public interface SignatureSigner {
   IndexedArrayList<Byte> sign(RsaKeyPair var1, byte[] var2) throws InvalidSignatureException, InvalidCryptographicKeyException, InvalidCryptographicKeyException;

   Signature getSignature();

   default void initSigner(RsaKeyPair akd) throws InvalidKeyException {
      Signature var2 = this.getSignature();
      if (var2 != null) {
         var2.initSign(akd.getPrivateKey());
      }
   }
}
