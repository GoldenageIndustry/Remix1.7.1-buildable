package xyz.vladymyr.velix.crypto;

public final class CipherOperationException extends CryptoException {
   private static final long serialVersionUID = 5981236598016L;

   public CipherOperationException() {
   }

   public CipherOperationException(String string, Throwable throwable) {
      super(string, throwable);
   }

   public CipherOperationException(String string) {
      super(string);
   }

   public CipherOperationException(Throwable throwable) {
      super(throwable);
   }
}
