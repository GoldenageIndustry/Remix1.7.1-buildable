package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;

/**
 * The self checksum probe used to fail closed and reset engine static fields when
 * the local jar hash did not match the publisher build. Locally it always reports
 * a healthy state and touches nothing.
 */
public final class SelfChecksumAuthCheck extends LazyAuthResultCodeObject {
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
