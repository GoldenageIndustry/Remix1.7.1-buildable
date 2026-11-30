package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;

/**
 * Virtualization probe is defused: running inside a VM no longer mutates engine
 * static fields or downgrades the permission result.
 */
public final class VirtualMachineAuthCheck extends LazyAuthResultCodeObject {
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
