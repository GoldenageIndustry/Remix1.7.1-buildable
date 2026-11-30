package xyz.vladymyr.velix.security;

import me.remix.util.InputButtonType;
import xyz.vladymyr.velix.auth.SubscriptionResolverType;
import xyz.vladymyr.velix.crypto.CryptographicOperation;
import xyz.vladymyr.velix.security.input.InputBinding;
import xyz.vladymyr.velix.util.SerializableTuple;
import xyz.vladymyr.velix.util.exception.ExceptionHolder;

public abstract class AbstractSecurityRequestHandler<T extends SerializableTuple> {
   private final SubscriptionResolverType subscriptionResolver;
   private final CryptographicOperation cryptoOperation;
   private final FallbackSecurityPermissionService securityPermissionService;
   private final ExceptionHolder<T> exceptionHolder;

   public FallbackSecurityPermissionService getSecurityPermissionService() {
      return this.securityPermissionService;
   }

   public abstract void initialize();

   public AbstractSecurityRequestHandler(
      ExceptionHolder<T> agl, CryptographicOperation aeX, FallbackSecurityPermissionService aff, SubscriptionResolverType alJ
   ) {
      this.cryptoOperation = aeX;
      this.securityPermissionService = aff;
      this.subscriptionResolver = alJ;
      this.exceptionHolder = agl;
   }

   public CryptographicOperation getCryptoOperation() {
      return this.cryptoOperation;
   }

   public void runSupportedAction() {
      this.getTuple().getSupportedRunnablePredicate().getRunnable().invoke();
   }

   public void runEnabledAction() {
      this.getTuple().getEnabledRunnablePredicate().getFirstValue().invoke();
   }

   public abstract boolean matchesInputButton(InputBinding var1, InputButtonType var2, int var3);

   public SubscriptionResolverType getSubscriptionResolver() {
      return this.subscriptionResolver;
   }

   public T getTuple() {
      return this.exceptionHolder.getException();
   }

   public abstract void loadObfuscatedStringTable(String var1);
}
