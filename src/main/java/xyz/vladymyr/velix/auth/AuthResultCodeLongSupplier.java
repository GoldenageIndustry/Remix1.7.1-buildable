package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.security.SecurityContextAuthCheck;
import xyz.vladymyr.velix.security.SecurityContextLongValue;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.AbstractNumberResultSupplier;

public final class AuthResultCodeLongSupplier extends AbstractNumberResultSupplier<Long, AuthResultCode, AuthResultCode> {
   public AuthResultCodeLongSupplier(NamedObject<AuthResultCode> agY) {
      super(new SecurityContextAuthCheck(), agY, new SecurityContextLongValue());
   }
}
