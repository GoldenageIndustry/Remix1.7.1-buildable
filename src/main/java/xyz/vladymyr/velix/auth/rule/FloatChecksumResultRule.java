package xyz.vladymyr.velix.auth.rule;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.SubscriptionResolverAuthFallback;
import xyz.vladymyr.velix.auth.SubscriptionResolverWeightValue;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.AbstractNumberResultSupplier;

public final class FloatChecksumResultRule extends AbstractNumberResultSupplier<Float, AuthResultCode, AuthResultCode> {
   public FloatChecksumResultRule(NamedObject<AuthResultCode> agY) {
      super(new SubscriptionResolverAuthFallback(), agY, new SubscriptionResolverWeightValue());
   }
}
