package xyz.vladymyr.velix.auth.rule;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.security.IntegrityVerifier;
import xyz.vladymyr.velix.security.SelfChecksumAuthCheck;
import xyz.vladymyr.velix.security.SelfChecksumNamedValue;
import xyz.vladymyr.velix.security.SelfChecksumSupplier;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.AbstractNumberResultSupplier;

public final class DoubleChecksumResultRule extends AbstractNumberResultSupplier<Double, AuthResultCode, AuthResultCode> {
   public DoubleChecksumResultRule(NamedObject<AuthResultCode> agY) {
      super(new SelfChecksumAuthCheck(), agY, new SelfChecksumNamedValue(new SelfChecksumSupplier(IntegrityVerifier.INSTANCE)));
   }
}
