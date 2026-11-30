package xyz.vladymyr.velix.util.event;

import java.lang.reflect.AnnotatedElement;
import xyz.vladymyr.velix.subscriber.subscription.SubscriberBuilder;
import xyz.vladymyr.velix.subscriber.subscription.SubscriptionHandler;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public interface SubscriberRegistry {
   static <A extends AnnotatedElement> SubscriberBuilder<A> newSubscriberBuilder() {
      return new SubscriberBuilder<>();
   }

   <E extends UnusedMarkerInterface> E dispatchEvent(E var1);

   void registerHandlers(SubscriptionHandler... var1);

   void registerSubscriberForType(Object var1, Class<? extends UnusedMarkerInterface> var2);

   <E extends UnusedMarkerInterface> E publishMatchedEvent(E var1);

   void removeTypedSubscriber(Object var1, Class<? extends UnusedMarkerInterface> var2);

   void unregisterSubscriber(Object var1);

   void accept(Object var1);
}
