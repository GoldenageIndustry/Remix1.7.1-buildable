package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;

/**
 * Security context probe is defused: the context is never invalidated and no
 * reflective field resets are performed.
 */
public final class SecurityContextAuthCheck extends LazyAuthResultCodeObject {
   @Override
   public AuthResultCode getAuthResultCode() {
      AuthResultCode result = AuthResultCode.SUCCESS8;
      this.setValue(result);
      return result;
   }

   @Override
   public AuthResultCode cy() {
      return this.getAuthResultCode();
   }
}
