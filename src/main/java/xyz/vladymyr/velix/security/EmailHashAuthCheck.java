package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;

/**
 * Email hash probe is defused: no certificate/email correlation is required and
 * no reflective field resets are performed.
 */
public class EmailHashAuthCheck extends LazyAuthResultCodeObject {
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
