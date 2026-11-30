package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverRegistry;
import xyz.vladymyr.velix.crypto.CipherKeySpec;

public interface SubscriptionResolverContext {
   String getFallbackCertificateHash();

   CipherKeySpec getCipherKeySpec();

   SubscriptionResolverRegistry getResolverRegistry();
}
