package xyz.vladymyr.velix.subscriber.subscription;

import java.lang.reflect.AnnotatedElement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;
import xyz.vladymyr.velix.util.reflect.AnnotatedElementCollector;
import xyz.vladymyr.velix.util.reflect.SubscriptionElementFilter;

public class SubscriberBuilder<A extends AnnotatedElement> {
   private AnnotatedElementCollector<A> elementCollector;
   private SubscriptionElementFilter<A> subscriptionFilter;
   private final Map<Class<? extends UnusedMarkerInterface>, List<ISubscriptionHandler<?, ?>>> handlerMap = new HashMap<>();
   private aux subscriptionRegistry;
   private static String ERROR_MESSAGE;

   public SubscriberBuilder<A> collector(AnnotatedElementCollector<A> amj) {
      this.elementCollector = amj;
      return this;
   }

   public SubscriberBuilder<A> subscriptionRegistry(aux aux) {
      this.subscriptionRegistry = aux;
      return this;
   }

   public SubscriberBuilder<A> useMethodLambdaInvocation() {
      return this.subscriptionRegistry(aux.METHOD_LAMBDA_INVOCATION);
   }

   public static void setErrorMessage(String string) {
      ERROR_MESSAGE = string;
   }

   public SubscriberRegistryImpl<A> build() {
      return new SubscriberRegistryImpl<>(this.handlerMap, this.elementCollector, this.subscriptionFilter, this.subscriptionRegistry);
   }

   public SubscriberBuilder<A> filter(SubscriptionElementFilter<A> amm) {
      this.subscriptionFilter = amm;
      return this;
   }

   public static String getErrorMessage() {
      return ERROR_MESSAGE;
   }
}
