package xyz.vladymyr.velix.auth.rule;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.ValidationExceptionClassValue;
import xyz.vladymyr.velix.auth.VelixValidationException;
import xyz.vladymyr.velix.security.ValidationExceptionAuthCheck;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.AbstractExceptionResultSupplier;

public final class ValidationExceptionResultRule
   extends AbstractExceptionResultSupplier<Class<? extends VelixValidationException>, AuthResultCode, AuthResultCode> {
   public ValidationExceptionResultRule(NamedObject<AuthResultCode> agY) {
      super(new ValidationExceptionAuthCheck(), agY, new ValidationExceptionClassValue());
   }
}
