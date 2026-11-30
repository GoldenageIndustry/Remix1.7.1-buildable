package xyz.vladymyr.velix.subscriber;

import java.lang.reflect.Field;
import me.remix.event.EventHandler;
import xyz.vladymyr.velix.subscriber.subscription.Subscription;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;
import xyz.vladymyr.velix.util.reflect.SubscriptionElementFilter;

public class SubscriptionFieldFilter implements SubscriptionElementFilter<Field> {
   public boolean matchesAnnotation(Field field, Class<? extends UnusedMarkerInterface> class2) {
      if (!this.isEventHandler(field)) {
         return false;
      }
      EventHandler eh = field.getDeclaredAnnotation(EventHandler.class);
      Class<?> ev = eh.value() != Object.class ? eh.value() : eh.mc();
      return ev == class2;
   }

   public boolean isEventHandler(Field field) {
      return SubscriptionElementFilter.super.isEventHandler(field) && Subscription.class.isAssignableFrom(field.getType());
   }
}
