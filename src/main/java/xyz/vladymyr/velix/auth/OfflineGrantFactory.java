package xyz.vladymyr.velix.auth;

import java.util.Collections;
import xyz.vladymyr.velix.security.SecurityPermissionInterceptor;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

/**
 * Builds the local permission entry used when the client runs without the remote
 * subscription service. Every consumer that only needs "is this install allowed to
 * run" now receives a positive answer from here instead of the HTTP handshake.
 */
public final class OfflineGrantFactory {
   public static final String DEFAULT_UID = "0001";
   public static final String FALLBACK_UID = "0002";
   public static final String[] KNOWN_UIDS = new String[]{DEFAULT_UID, FALLBACK_UID, "0019"};
   public static final AccountRank GRANTED_RANK = AccountRank.USER_EXTRA;
   private static final String[] GRANTED_PERMISSIONS = new String[]{"offline", "render", "modules", "subscription"};

   private OfflineGrantFactory() {
   }

   public static String normalizeUid(String raw) {
      String trimmed = raw == null ? "" : raw.trim();
      if (trimmed.matches("\\d{4}")) {
         return trimmed;
      }

      int hash = trimmed.hashCode() & 2147483647;
      return String.format("%04d", hash % 10000);
   }

   public static boolean isKnownUid(String uid) {
      if (uid == null) {
         return false;
      }

      for (String known : KNOWN_UIDS) {
         if (known.equals(uid)) {
            return true;
         }
      }

      return false;
   }

   public static SecurityPermissionEntry create(String uid) {
      return create(uid, GRANTED_RANK);
   }

   public static SecurityPermissionEntry create(String uid, AccountRank rank) {
      String normalized = normalizeUid(uid);
      try {
         SubscriptionResolverContext2 resolverContext = new SubscriptionResolverContext2(normalized, null, "_");
         RankSecurityContext securityContext = new RankSecurityContext(resolverContext, rank);
         securityContext.getValidationState().getStateTracker().updateState(ValidationState.INVALID_HWID);
         ManagedList<String> permissions = ManagedCollectionFactory.createManagedList();

         for (String permission : GRANTED_PERMISSIONS) {
            permissions.add(permission);
         }

         SecurityPermissionInterceptor.previousValue.permitted = true;
         SecurityPermissionInterceptor.previousValue.prefillResponseCache();
         return new SecurityPermissionEntry(securityContext, permissions.getList());
      } catch (Exception exception) {
         exception.printStackTrace();
         return new SecurityPermissionEntry(null, Collections.emptyList());
      }
   }

   public static ManagedList<SecurityPermissionEntry> createAll(String uid) {
      ManagedList<SecurityPermissionEntry> list = ManagedCollectionFactory.createManagedList();
      list.add(create(uid));
      return list;
   }
}
