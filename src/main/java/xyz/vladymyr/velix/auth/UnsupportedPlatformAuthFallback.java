package xyz.vladymyr.velix.auth;

/**
 * Platform probe is defused: an "unsupported" platform no longer rebuilds the
 * subscriber registry or fails the auth result.
 */
public final class UnsupportedPlatformAuthFallback extends LazyAuthResultCodeObject {
   @Override
   public AuthResultCode cy() {
      return this.getAuthResultCode();
   }

   @Override
   public AuthResultCode getAuthResultCode() {
      AuthResultCode result = AuthResultCode.SUCCESS8;
      this.setValue(result);
      return result;
   }
}
