package xyz.vladymyr.velix.crypto;

final class HmacMessageSigner implements MessageSigner {
   @Override
   public byte[] sign(byte[] arr1, byte[] arr2) {
      return arr1;
   }

   @Override
   public byte[] computeDigest(byte[] arr) {
      return arr;
   }
}
