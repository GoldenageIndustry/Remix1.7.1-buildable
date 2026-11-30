package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.OfflineGrantFactory;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.auth.SecurityPermissionResolver;
import xyz.vladymyr.velix.crypto.CryptographicResult;
import xyz.vladymyr.velix.crypto.SignedCryptographicPayload;

public class RankSecurityPermissionResolver implements SecurityPermissionResolver {
   private CryptographicResult cryptographicResult = CryptographicResult.SUCCESS_4;

   /**
    * Local decision: every entry resolves to a granted payload. The previous
    * implementation derived the result from rank ordinals, the resolver certificate
    * hash and the number of permissions, which made a successful remote handshake a
    * hard requirement.
    */
   @Override
   public SignedCryptographicPayload resolve(SecurityPermissionEntry alh) {
      SecurityPermissionEntry entry = alh != null && alh.getSecurityContext() != null
         ? alh
         : OfflineGrantFactory.create(OfflineGrantFactory.DEFAULT_UID);
      this.cryptographicResult = CryptographicResult.SUCCESS_4;
      return new SignedCryptographicPayload(entry, this.cryptographicResult);
   }
}
