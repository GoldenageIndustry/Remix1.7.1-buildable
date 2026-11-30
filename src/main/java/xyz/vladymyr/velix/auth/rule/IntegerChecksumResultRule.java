package xyz.vladymyr.velix.auth.rule;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.EmailHashNamedValue;
import xyz.vladymyr.velix.security.EmailHashAuthCheck;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.AbstractNumberResultSupplier;

public final class IntegerChecksumResultRule extends AbstractNumberResultSupplier<Integer, AuthResultCode, AuthResultCode> {
   public IntegerChecksumResultRule(NamedObject<AuthResultCode> agY) {
      super(new EmailHashAuthCheck(), agY, new EmailHashNamedValue());
   }
}
