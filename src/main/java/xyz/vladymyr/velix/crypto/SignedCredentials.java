package xyz.vladymyr.velix.crypto;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

public final class SignedCredentials {
   private boolean signed;
   private static String[] cachedCredentialParts;
   private final EncodedCredentials encodedCredentials;
   private AbstractSignaturePairFactory signaturePairFactory;

   public boolean verifySignature(PublicKey publicKey) {
      if (!this.hasUsername()) {
         return false;
      }

      if (!this.signed) {
         try {
            String var2 = this.encodedCredentials.getPassword();
            SignatureSigner var3 = this.signaturePairFactory.getSignatureSigner();
            Signature var4 = var3.getSignature();
            var4.initVerify(publicKey);
            var4.update(var2.getBytes());
            return var4.verify(Base64.getDecoder().decode(this.encodedCredentials.getUsername().getBytes()));
         } catch (Exception var5) {
            return false;
         }
      } else {
         return true;
      }
   }

   SignedCredentials(String string1, String string2, String string3) {
      this.encodedCredentials = new EncodedCredentials(string1, string2 == null ? "" : string2, string3);
      this.signed = false;
   }

   public SignedCredentials(String string1, String string2) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      this(string1, string2, new RsaSignaturePairFactory(new CachingSignatureSigner(), new RsaKeyPairGeneratorProvider()), true);
   }

   public static void setCredentialParts(String[] arr) {
      cachedCredentialParts = arr;
   }

   public SignedCredentials(String string1, String string2, AbstractSignaturePairFactory ajX, boolean boolean4) throws InvalidCryptographicKeyException, InvalidSignatureException {
      this(string1, string2 == null ? "" : string2, null);
      this.signaturePairFactory = ajX;
      this.encodedCredentials.setExtra(SignatureEncodingFunction.INSTANCE.encodeSignature(ajX, this.encodedCredentials, boolean4));
      this.signed = true;
   }

   public static String[] getCredentialParts() {
      return cachedCredentialParts;
   }

   public SignedCredentials(String string1, String string2, SignatureSigner ajW, KeyPairGeneratorProvider ake) throws InvalidSignatureException, InvalidCryptographicKeyException {
      this(string1, string2, new RsaSignaturePairFactory(ajW, ake), true);
   }

   public boolean hasUsername() {
      return this.encodedCredentials.getUsername() != null;
   }

   public EncodedCredentials getEncodedCredentials() {
      return this.encodedCredentials;
   }
}
