package xyz.vladymyr.velix.crypto;

public interface MessageSigner {
   MessageSigner DEFAULT_SIGNER = new HmacMessageSigner();

   byte[] sign(byte[] var1, byte[] var2);

   byte[] computeDigest(byte[] var1);
}
