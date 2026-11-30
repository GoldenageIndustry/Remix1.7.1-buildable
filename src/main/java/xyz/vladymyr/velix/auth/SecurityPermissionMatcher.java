package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.util.NamedValueEntry2;

public interface SecurityPermissionMatcher<E extends NamedValueEntry2> {
   boolean test(E var1, SecurityPermissionEntry var2);
}
