package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.security.JvmArgumentInspector;
import xyz.vladymyr.velix.security.JvmSecurityPropertyAuthCheck;
import xyz.vladymyr.velix.security.JvmSecurityPropertyValue;
import xyz.vladymyr.velix.util.AbstractStringResultSupplier;
import xyz.vladymyr.velix.util.NamedObject;

public final class AuthResultCodeSupplier extends AbstractStringResultSupplier<AuthResultCode, AuthResultCode> {
   public AuthResultCodeSupplier(NamedObject<AuthResultCode> agY) {
      super(new JvmSecurityPropertyAuthCheck(), agY, new JvmSecurityPropertyValue(new JvmArgumentInspector()));
   }
}
