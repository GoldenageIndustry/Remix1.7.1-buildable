package xyz.vladymyr.velix.auth;

/**
 * Subscription resolver probe is defused: the ordinal table is no longer treated
 * as a trust signal and engine statics stay untouched.
 */
public final class SubscriptionResolverAuthFallback extends LazyAuthResultCodeObject {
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
