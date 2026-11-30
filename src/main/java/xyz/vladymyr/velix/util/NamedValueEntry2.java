package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.auth.SecurityPermissionMatcher;

public interface NamedValueEntry2 {
   SecurityPermissionMatcher getPermissionMatcher();

   String getName();
}
