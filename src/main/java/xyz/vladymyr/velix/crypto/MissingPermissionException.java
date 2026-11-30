package xyz.vladymyr.velix.crypto;

public final class MissingPermissionException extends CryptographyException {
   public MissingPermissionException(String string) {
      super(String.format("Couldn't create the permission by id: %s, because it's missing.", string));
   }

   public MissingPermissionException(String string, Throwable throwable) {
      super(string, throwable);
   }
}
