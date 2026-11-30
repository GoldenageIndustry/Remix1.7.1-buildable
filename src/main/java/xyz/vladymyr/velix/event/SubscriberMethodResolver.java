package xyz.vladymyr.velix.event;

import java.util.Collection;
import xyz.vladymyr.velix.util.NamedValueEntry;

public interface SubscriberMethodResolver<R> {
   void validate(Class<?> var1);

   Collection<SubscriberMethod<?>> findByMethodName(String var1);

   String describe(NamedValueEntry var1);

   Class<?> resolveClass(R var1);

   boolean test(NamedValueEntry var1);
}
