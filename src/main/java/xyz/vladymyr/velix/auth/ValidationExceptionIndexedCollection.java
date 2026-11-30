package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.auth.rule.ValidationExceptionResultRule;
import xyz.vladymyr.velix.util.collection.IndexedExceptionClassCollection;
import xyz.vladymyr.velix.util.function.ResultSupplier;

public final class ValidationExceptionIndexedCollection extends IndexedExceptionClassCollection<VelixValidationException> {
   public ValidationExceptionIndexedCollection() {
      super(2, new int[0], new Class[]{SubscriptionValidationException.class, LicenseValidationException.class, LicenseValidationException2.class});
   }

   @Override
   public Class<? extends ResultSupplier> getElementType() {
      return ValidationExceptionResultRule.class;
   }
}
