package xyz.vladymyr.velix.util.reflect;

import java.lang.reflect.AnnotatedElement;
import me.remix.event.EventHandler;
import xyz.vladymyr.velix.subscriber.SubscriptionFieldFilter;
import xyz.vladymyr.velix.subscriber.SubscriptionMethodFilter;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public interface SubscriptionElementFilter<A extends AnnotatedElement> {
   default boolean isEventHandler(A annotatedElement) {
      return annotatedElement.isAnnotationPresent(EventHandler.class);
   }

   static SubscriptionMethodFilter methodFilter() {
      return new SubscriptionMethodFilter();
   }

   static SubscriptionFieldFilter fieldFilter() {
      return new SubscriptionFieldFilter();
   }

   boolean matchesAnnotation(A var1, Class<? extends UnusedMarkerInterface> var2);
}
