package xyz.vladymyr.velix.crypto;

public class CryptographyException extends RuntimeException {
   public CryptographyException(String string) {
      super(string);
   }

   public CryptographyException(String string, Throwable throwable) {
      super(string, throwable);
   }
}
