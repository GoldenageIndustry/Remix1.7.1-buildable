package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;

/**
 * Validation exception probe is defused: an unrecognised validation exception
 * class no longer triggers a failed state or static field resets.
 */
public final class ValidationExceptionAuthCheck extends LazyAuthResultCodeObject {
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
