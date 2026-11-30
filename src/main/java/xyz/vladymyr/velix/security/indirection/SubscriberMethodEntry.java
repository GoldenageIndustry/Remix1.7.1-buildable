package xyz.vladymyr.velix.security.indirection;

import java.util.HashSet;
import java.util.Set;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.util.NamedValueEntry;
import xyz.vladymyr.velix.util.event.AbstractSubscriberMethodResolver;

public final class SubscriberMethodEntry<R> {
   private final R value;
   final AbstractSubscriberMethodResolver resolver;
   private final Set<SubscriberMethod<?>> subscriberMethods;

   public static Set withSubscriberMethod(SubscriberMethodEntry aiu) {
      return aiu.subscriberMethods;
   }

   public R getValue() {
      return this.value;
   }

   public boolean addSubscriberMethod(SubscriberMethod<?> aii) {
      return this.subscriberMethods.add(aii);
   }

   public SubscriberMethodEntry(R ais, Object object) {
      this.resolver = (AbstractSubscriberMethodResolver)ais;
      NamedValueEntry.getCache();
      this.subscriberMethods = new HashSet<>();
      this.value = (R)object;
   }
}
