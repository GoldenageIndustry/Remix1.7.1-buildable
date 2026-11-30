package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.util.LazyNamedObject;

public class LazyAuthResultCodeObject extends LazyNamedObject<AuthResultCode> {
   public AuthResultCode cy() {
      return this.getAuthResultCode();
   }

   public LazyAuthResultCodeObject() {
      super(AuthResultCode.FAILED, AuthResultCode.SUCCESS8, "");
   }

   public AuthResultCode getAuthResultCode() {
      return (AuthResultCode)super.cy();
   }
}
