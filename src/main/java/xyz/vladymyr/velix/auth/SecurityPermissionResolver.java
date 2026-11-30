package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.crypto.SignedCryptographicPayload;

public interface SecurityPermissionResolver {
   SignedCryptographicPayload resolve(SecurityPermissionEntry var1);
}
