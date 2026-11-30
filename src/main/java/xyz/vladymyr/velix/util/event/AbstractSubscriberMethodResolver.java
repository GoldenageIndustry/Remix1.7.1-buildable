package xyz.vladymyr.velix.util.event;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import xyz.vladymyr.velix.auth.SubscriberMethodFactory;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.event.SubscriberMethodResolver;
import xyz.vladymyr.velix.security.indirection.SubscriberMethodEntry;

public abstract class AbstractSubscriberMethodResolver<R> implements SubscriberMethodResolver<R> {
   private Map<String, SubscriberMethodEntry<R>> methodsByName = new ConcurrentHashMap<>();
   private SubscriberMethodFactory resolverContext;

   public AbstractSubscriberMethodResolver(SubscriberMethodFactory aim) {
      this.resolverContext = aim;
   }

   public Map<String, SubscriberMethodEntry<R>> getMethodsByName() {
      return this.methodsByName;
   }

   public SubscriberMethodFactory getResolverContext() {
      return this.resolverContext;
   }

   @Override
   public Collection<SubscriberMethod<?>> findByMethodName(String string) {
      return SubscriberMethodEntry.withSubscriberMethod(this.methodsByName.get(string));
   }
}
