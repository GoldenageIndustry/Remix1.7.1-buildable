package xyz.vladymyr.velix.auth;

import java.util.Arrays;
import net.minecraft.util.AxisAlignedBB;
import xyz.vladymyr.velix.crypto.json.BracketSegmentListSelector;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class SubscriptionSecurityPermissionProvider extends AbstractSecurityPermissionProvider {
   public ManagedList<SecurityPermissionEntry> cachedPermissions;

   /**
    * Offline grant: substitution of the remote "p.teknik.io" subscription list
    * with a locally generated entry, so no handshake has to succeed before the
    * client is considered subscribed.
    */
   @Override
   public ManagedList<SecurityPermissionEntry> getAllowedValues() throws Exception {
      ManagedList<SecurityPermissionEntry> granted = ManagedCollectionFactory.createManagedList();
      granted.add(OfflineGrantFactory.create(OfflineGrantFactory.DEFAULT_UID));
      this.cachedPermissions = granted;
      return granted;
   }

   public SubscriptionSecurityPermissionProvider(SecurityPermissionMatcher afs, String... arr) {
      super(
         "https://p.teknik.io/Raw/",
         Arrays.asList(arr),
         new SecurityPermissionResponseFactory(new AccountRankSwitchResolver(), new BracketSegmentListSelector()),
         afs
      );
   }
}
