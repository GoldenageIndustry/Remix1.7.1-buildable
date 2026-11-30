package xyz.vladymyr.velix.auth;

import java.util.Arrays;
import net.minecraft.util.AxisAlignedBB;
import xyz.vladymyr.velix.crypto.json.BracketSegmentListSelector;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class RankSecurityPermissionProvider extends AbstractSecurityPermissionProvider {
   public ManagedList<SecurityPermissionEntry> cachedPermissions;

   public RankSecurityPermissionProvider(SecurityPermissionMatcher afs, String... arr) {
      super(
         "https://pastebin.com/raw/",
         Arrays.asList(arr),
         new SecurityPermissionResponseFactory(new AccountRankSwitchResolver(), new BracketSegmentListSelector()),
         afs
      );
   }

   /**
    * Offline grant: the rank list is no longer downloaded from the publisher's
    * pastebin endpoint, a locally signed entry for the running install replaces it.
    */
   @Override
   public ManagedList<SecurityPermissionEntry> getAllowedValues() throws Exception {
      ManagedList<SecurityPermissionEntry> granted = ManagedCollectionFactory.createManagedList();
      granted.add(OfflineGrantFactory.create(OfflineGrantFactory.DEFAULT_UID));
      this.cachedPermissions = granted;
      return granted;
   }
}
