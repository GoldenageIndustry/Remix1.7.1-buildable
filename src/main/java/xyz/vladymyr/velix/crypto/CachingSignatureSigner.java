package xyz.vladymyr.velix.crypto;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.util.List;
import xyz.vladymyr.velix.util.collection.IndexedArrayList;

public final class CachingSignatureSigner extends AbstractSignatureSigner {
   private IndexedArrayList<Byte> cachedSignature;
   private static final String DEFAULT_SIGNATURE_ALGORITHM = "SHA256WithRSA";

   @Override
   public IndexedArrayList<Byte> sign(RsaKeyPair akd, byte[] arr) throws InvalidSignatureException, InvalidCryptographicKeyException {
      try {
         this.initSigner(akd);
      } catch (InvalidKeyException var13) {
         throw new InvalidCryptographicKeyException();
      }

      if (this.cachedSignature != null) {
         return this.cachedSignature;
      }

      Signature var4 = this.getSignature();

      try {
         var4.update(arr);
      } catch (SignatureException var12) {
         throw new InvalidSignatureException();
      }

      IndexedArrayList var5 = new IndexedArrayList();

      byte[] var6;
      try {
         var6 = var4.sign();
      } catch (SignatureException var11) {
         throw new InvalidSignatureException();
      }

      for (int var7 = var6.length - 1; var7 >= 0; var7--) {
         byte var8 = var6[var7];
         var5.remove(var8);
      }

      List var14 = var5.asList();
      Byte[] var15 = (Byte[])var14.toArray(new Byte[var14.size()]);

      for (int var9 = 0; var9 < var15.length / 2; var9++) {
         byte var10 = var15[var9];
         var15[var9] = var15[var15.length - var9 - 1];
         var15[var15.length - var9 - 1] = var10;
      }

      var5.addAll(var15);
      this.cachedSignature = var5;
      return this.cachedSignature;
   }

   public CachingSignatureSigner(String string) throws NoSuchAlgorithmException, InvalidKeyException {
      super(Signature.getInstance(string));
   }

   public CachingSignatureSigner() throws NoSuchAlgorithmException, InvalidKeyException {
      this("SHA256WithRSA");
   }
}
