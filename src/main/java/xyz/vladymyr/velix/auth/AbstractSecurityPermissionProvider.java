package xyz.vladymyr.velix.auth;

import java.util.List;
import xyz.vladymyr.velix.crypto.SignatureComponentFactory;
import xyz.vladymyr.velix.security.NamedSecuredResource;
import xyz.vladymyr.velix.security.RankSecurityPermissionResolver;

public abstract class AbstractSecurityPermissionProvider extends NamedSecuredResource<SecurityPermissionEntry> {
   private final SignatureComponentFactory signatureComponentFactory;
   private final SecurityPermissionResolver securityPermissionResolver;
   private final SubscriptionResolver2 subscriptionResolver;

   public AbstractSecurityPermissionProvider(String string, List<String> list, SignatureComponentFactory ajh, SecurityPermissionMatcher afs) {
      super(string, list, afs);
      this.signatureComponentFactory = ajh;
      this.subscriptionResolver = new BannedAccountPermissionResolver(this);
      this.securityPermissionResolver = new RankSecurityPermissionResolver();
   }

   public SecurityPermissionResolver getSecurityPermissionResolver() {
      return this.securityPermissionResolver;
   }

   public SubscriptionResolver2 getSubscriptionResolver() {
      return this.subscriptionResolver;
   }

   public SignatureComponentFactory getSignatureComponentFactory() {
      return this.signatureComponentFactory;
   }
}
