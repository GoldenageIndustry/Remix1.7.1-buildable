package xyz.vladymyr.velix.subscriber;

import xyz.vladymyr.velix.subscriber.subscription.ISubscriptionHandler;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public interface SubscriptionMatcher<E extends UnusedMarkerInterface> {
   boolean test(ISubscriptionHandler<?, E> var1, E var2);
}
