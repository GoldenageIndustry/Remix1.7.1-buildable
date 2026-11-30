package xyz.vladymyr.velix.subscriber.subscription;

import java.lang.reflect.AnnotatedElement;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.vladymyr.velix.subscriber.SubscriptionMatcher;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;
import xyz.vladymyr.velix.util.event.SubscriberRegistry;
import xyz.vladymyr.velix.util.reflect.AnnotatedElementCollector;
import xyz.vladymyr.velix.util.reflect.SubscriptionElementFilter;

public class SubscriberRegistryImpl<A extends AnnotatedElement> implements SubscriberRegistry {
   private final SubscriptionElementFilter<A> elementFilter;
   private final AnnotatedElementCollector<A> elementCollector;
   private final Map<Class<? extends UnusedMarkerInterface>, List<ISubscriptionHandler<?, ?>>> handlersByEventType;
   private aux subscriptionAux;

   private static boolean isHandlerForTarget(Object object, ISubscriptionHandler ams) {
      return ams.getTargetObject().equals(object);
   }

   @Override
   public void unregisterSubscriber(Object object) {
      Objects.requireNonNull(object, "The object must not be null");
      SubscriberBuilder.getErrorMessage();

      for (AnnotatedElement var6 : this.elementCollector.getAnnotatedElements(object.getClass())) {
         if (this.elementFilter.isEventHandler((A)var6)) {
            SubscriptionHandler var7 = ISubscriptionHandler.fromAnnotatedElement(object, var6, this.subscriptionAux);
            this.addHandler(var7);
         }
      }
   }

   private Optional<List<ISubscriptionHandler<?, ?>>> findHandlersForEventType(Class<? extends UnusedMarkerInterface> class1) {
      return Optional.ofNullable(this.handlersByEventType.get(class1));
   }

   @Override
   public void registerSubscriberForType(Object object, Class<? extends UnusedMarkerInterface> class2) {
      Objects.requireNonNull(object, "The object must not be null");
      Objects.requireNonNull(class2, "The class of the event can't be null");
      if (this.getHandlersByEventType().containsKey(class2)) {
         this.getHandlersByEventType().get(class2).removeIf(ams -> matchesTargetObject(object, ams));
      }
   }

   @Override
   public void accept(Object object) {
      SubscriberBuilder.getErrorMessage();
      Objects.requireNonNull(object, "The object must not be null");

      for (Class<? extends UnusedMarkerInterface> var4 : this.getHandlersByEventType().keySet()) {
         this.findHandlersForEventType(var4).ifPresent(list -> removeHandlersForTarget(object, (List<ISubscriptionHandler<?, ?>>)list));
      }
   }

   @Override
   public <E extends UnusedMarkerInterface> E dispatchEvent(E ama) {
      SubscriberBuilder.getErrorMessage();
      List var3 = this.getHandlersByEventType().get(ama.getClass());
      if (var3 != null) {
         int var4 = 0;

         for (int var5 = var3.size(); var4 < var5; var4++) {
            ISubscriptionHandler var6 = (ISubscriptionHandler)var3.get(var4);
            var6.invoke(ama);
         }
      }

      return ama;
   }

   public <O> void addHandler(ISubscriptionHandler<O, ?> ams) {
      SubscriberBuilder.getErrorMessage();
      Class<? extends UnusedMarkerInterface> var3 = (Class<? extends UnusedMarkerInterface>)ams.getEventType();
      List<ISubscriptionHandler<?, ?>> var4 = this.findHandlersForEventType(var3).orElse(new CopyOnWriteArrayList<>());
      var4.add(ams);
      var4.sort(Comparator.comparing(handler -> handler.getPriority()));
      if (!this.getHandlersByEventType().containsKey(var3)) {
         this.getHandlersByEventType().put(var3, var4);
      }
   }

   @Override
   public <E extends UnusedMarkerInterface> E publishMatchedEvent(E ama) {
      SubscriberBuilder.getErrorMessage();
      List var3 = this.getHandlersByEventType().get(ama.getClass());

      label32:
      for (Object _obj_96 : var3 == null ? Collections.emptyList() : var3) {
         ISubscriptionHandler var5 = (ISubscriptionHandler)_obj_96;
         ISubscriptionHandler var6 = var5;
         if (var6.getMatchers() != null) {
            SubscriptionMatcher[] var7 = var6.getMatchers();
            int var8 = 0;

            for (int var9 = var7.length; var8 < var9; var8++) {
               SubscriptionMatcher var10 = var7[var8];
               if (!var10.test(var6, ama)) {
                  continue label32;
               }
            }
         }

         var6.invoke(ama);
      }

      return ama;
   }

   public Map<Class<? extends UnusedMarkerInterface>, List<ISubscriptionHandler<?, ?>>> getHandlersByEventType() {
      return this.handlersByEventType;
   }

   @Override
   public void registerHandlers(SubscriptionHandler... arr) {
      SubscriberBuilder.getErrorMessage();
      Objects.requireNonNull(arr, "The object must not be null");
      if (arr.length != 0) {
         int var3 = 0;

         for (int var4 = arr.length; var3 < var4; var3++) {
            SubscriptionHandler var5 = arr[var3];
            this.addHandler(var5);
         }
      }
   }

   @Override
   public void removeTypedSubscriber(Object object, Class<? extends UnusedMarkerInterface> class2) {
      Objects.requireNonNull(object, "The object must not be null");
      Objects.requireNonNull(class2, "You forgot to specify the event");
      AnnotatedElement[] var4 = this.elementCollector.getAnnotatedElements(object.getClass());
      SubscriberBuilder.getErrorMessage();
      int var5 = 0;

      for (int var6 = var4.length; var5 < var6; var5++) {
         AnnotatedElement var7 = var4[var5];
         if (this.elementFilter.matchesAnnotation((A)var7, class2)) {
            SubscriptionHandler var8 = ISubscriptionHandler.fromAnnotatedElement(object, var7, this.subscriptionAux);
            this.addHandler(var8);
         }
      }
   }

   private static void removeHandlersForTarget(Object object, List<ISubscriptionHandler<?, ?>> list) {
      list.removeIf(ams -> isHandlerForTarget(object, ams));
   }

   private static boolean matchesTargetObject(Object object, ISubscriptionHandler ams) {
      return ams.getTargetObject().equals(object);
   }

   SubscriberRegistryImpl(
      Map<Class<? extends UnusedMarkerInterface>, List<ISubscriptionHandler<?, ?>>> map,
      AnnotatedElementCollector<A> amj,
      SubscriptionElementFilter<A> amm,
      aux aux
   ) {
      this.handlersByEventType = map;
      this.elementCollector = amj;
      this.elementFilter = amm;
      this.subscriptionAux = aux;
   }
}
