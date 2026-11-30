package xyz.vladymyr.velix.crypto;

public class CryptoException extends Exception {
   private static final long serialVersionUID = 39856293132125L;

   public CryptoException() {
   }

   public CryptoException(String string) {
      super(string);
   }

   public CryptoException(Throwable throwable) {
      super(throwable);
   }

   public CryptoException(String string, Throwable throwable) {
      super(string, throwable);
   }
}
