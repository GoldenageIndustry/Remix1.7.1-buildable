package xyz.vladymyr.velix.auth;

import java.util.Map;
import java.util.function.BiFunction;
import xyz.vladymyr.velix.crypto.MissingPermissionException;
import xyz.vladymyr.velix.event.SubscriberMethod;

public final class SubscriberMethodFactory {
   private final Map<String, BiFunction<Class<?>, Integer, SubscriberMethod<?>>> subscriberFactories;

   public SubscriberMethod<?> createSubscriberMethod(Class<?> class1, String string, int integer) {
      SubscriberMethod.hasPriority();
      BiFunction var5 = this.subscriberFactories.get(string);
      if (var5 != null) {
         return (SubscriberMethod<?>)var5.apply(class1, integer);
      } else {
         throw new MissingPermissionException(string);
      }
   }

   public SubscriberMethodFactory(Map<String, BiFunction<Class<?>, Integer, SubscriberMethod<?>>> map) {
      this.subscriberFactories = map;
   }
}
