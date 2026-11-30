package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;

/**
 * JVM security property probe is defused: agent/argument inspection no longer
 * changes the permission result nor resets engine statics.
 */
public final class JvmSecurityPropertyAuthCheck extends LazyAuthResultCodeObject {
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
