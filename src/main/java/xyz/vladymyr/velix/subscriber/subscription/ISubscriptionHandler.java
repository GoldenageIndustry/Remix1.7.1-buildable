package xyz.vladymyr.velix.subscriber.subscription;

import java.lang.reflect.AnnotatedElement;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import xyz.vladymyr.velix.subscriber.SubscriptionMatcher;
import xyz.vladymyr.velix.util.ExcludeMember;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public interface ISubscriptionHandler<O, E extends UnusedMarkerInterface> {
   EventPriority DEFAULT_PRIORITY = EventPriority.NORMAL;

   static <O, E extends UnusedMarkerInterface> SubscriptionHandler<O, E> create(
      O object, Class<E> class2, Subscription<E> subscription, EventPriority alY, Class<? extends SubscriptionMatcher<E>>... arr
   ) {
      return new SubscriptionHandler<>(object, class2, subscription, alY.getLevel(), arr);
   }

   static <O, E extends UnusedMarkerInterface> SubscriptionHandler<O, E> create(
      O object, Class<E> class2, Subscription<E> subscription, Class<? extends SubscriptionMatcher<E>>... arr
   ) {
      return create(object, class2, subscription, DEFAULT_PRIORITY, arr);
   }

   static <O> SubscriptionHandler<O, ?> fromAnnotatedElement(O object, AnnotatedElement annotatedElement, aux aux) {
      return new SubscriptionHandler<>(
         object, annotatedElement, annotatedElement.getDeclaredAnnotation(EventHandler.class), annotatedElement.getDeclaredAnnotation(ExcludeMember.class), aux
      );
   }

   void invoke(E var1);

   Subscription<E> getSubscription();

   int getPriority();

   O getTargetObject();

   SubscriptionMatcher[] getMatchers();

   Class<? extends E> getEventType();
}
