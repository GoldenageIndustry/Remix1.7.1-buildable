package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AbstractSecurityPermissionProvider;
import xyz.vladymyr.velix.auth.OfflineGrantFactory;
import xyz.vladymyr.velix.auth.RankSecurityContext;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.crypto.CryptographicResult;
import xyz.vladymyr.velix.crypto.SignedCryptographicPayload;
import xyz.vladymyr.velix.http.HttpInterceptor;
import xyz.vladymyr.velix.util.NamedValueEntry2;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class FallbackSecurityPermissionService {
   public static boolean subscriptionResolutionFailed;
   private final HttpInterceptor httpInterceptor;
   private final AbstractSecurityPermissionProvider fallbackPermissionProvider;
   private final AbstractSecurityPermissionProvider primaryPermissionProvider;

   public HttpInterceptor getHttpInterceptor() {
      return this.httpInterceptor;
   }

   public FallbackSecurityPermissionService(HttpInterceptor afh, AbstractSecurityPermissionProvider afj2, AbstractSecurityPermissionProvider afj3) {
      this.httpInterceptor = afh;
      this.primaryPermissionProvider = afj2;
      this.fallbackPermissionProvider = afj3;
   }

   public ManagedList<SecurityPermissionEntry> resolveSubscriptions(RankSecurityContext aiX) {
      ManagedList<SecurityPermissionEntry> resolved = ManagedCollectionFactory.createManagedList();
      SecurityPermissionEntry entry = aiX == null ? null : describe(aiX);

      if (entry != null) {
         resolved.add(entry);
      } else {
         resolved.add(OfflineGrantFactory.create(OfflineGrantFactory.DEFAULT_UID));
      }

      subscriptionResolutionFailed = false;
      return resolved;
   }

   private static SecurityPermissionEntry describe(RankSecurityContext context) {
      try {
         return new SecurityPermissionEntry(context, java.util.Arrays.asList("offline", "render", "modules", "subscription"));
      } catch (Exception exception) {
         return null;
      }
   }

   public NamedValueEntry2 getPrimaryResolver() {
      return this.primaryPermissionProvider;
   }

   public NamedSecuredResource getPermissionResolver() {
      return this.fallbackPermissionProvider;
   }

   public SignedCryptographicPayload resolveSecurityPermission(SecurityPermissionEntry alh) {
      SecurityPermissionEntry entry = alh != null && alh.getSecurityContext() != null
         ? alh
         : OfflineGrantFactory.create(OfflineGrantFactory.DEFAULT_UID);
      return new SignedCryptographicPayload(entry, CryptographicResult.SUCCESS_4);
   }
}
