package xyz.vladymyr.velix.subscriber.subscription;

import java.lang.reflect.AnnotatedElement;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import xyz.vladymyr.velix.subscriber.SubscriptionMatcher;
import xyz.vladymyr.velix.util.ExcludeMember;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public final class SubscriptionHandler<O, E extends UnusedMarkerInterface> implements ISubscriptionHandler<O, E> {
   private Subscription<E> subscription;
   private final O targetObject;
   private final int priority;
   private final Class<E> eventType;
   private final SubscriptionMatcher[] matchers;
   private static String[] ERROR_TYPES;

   @Override
   public int getPriority() {
      return this.priority;
   }

   private SubscriptionMatcher[] instantiateMatchers(Class<? extends SubscriptionMatcher>[] arr) {
      if (arr == null) {
         return null;
      }

      try {
         SubscriptionMatcher[] var3 = new SubscriptionMatcher[arr.length];

         for (int var4 = 0; var4 < arr.length; var4++) {
            var3[var4] = arr[var4].newInstance();
         }

         return var3;
      } catch (InstantiationException var5) {
         throw new RuntimeException("One or multiple of the specified filter classes can't be instantiated:\n" + var5.getMessage());
      } catch (IllegalAccessException var6) {
         throw new RuntimeException(
            "Access exception encountered creating filters for method/field in \"" + this.getTargetObject().toString() + "\":\n" + var6.getMessage()
         );
      }
   }

   @Override
   public Class<E> getEventType() {
      return this.eventType;
   }

   SubscriptionHandler(O object, AnnotatedElement annotatedElement, EventHandler amr, ExcludeMember amf, aux aux) {
      this(
         object,
         resolveEventType(amr),
         aux.m_do(resolveEventType(amr), object, annotatedElement),
         resolvePriority(amr).getLevel(),
         amf != null ? amf.value() : null
      );
   }

   @SuppressWarnings("unchecked")
   private static <E extends UnusedMarkerInterface> Class<E> resolveEventType(EventHandler amr) {
      return (Class<E>)(amr.value() != Object.class ? amr.value() : amr.mc());
   }

   private static EventPriority resolvePriority(EventHandler amr) {
      return amr.priority() != EventPriority.NORMAL ? amr.priority() : amr.afS();
   }

   public static void setErrorTypes(String[] arr) {
      ERROR_TYPES = arr;
   }

   SubscriptionHandler(O object, Class<E> class2, Subscription<E> subscription, int integer, Class<? extends SubscriptionMatcher>... arr) {
      this.targetObject = object;
      getErrorTypes();
      this.eventType = class2;
      this.subscription = subscription;
      this.priority = integer;
      this.matchers = this.instantiateMatchers(arr);
   }

   @Override
   public void invoke(E ama) {
      this.subscription.accept(ama);
   }

   @Override
   public O getTargetObject() {
      return this.targetObject;
   }

   @Override
   public Subscription<E> getSubscription() {
      return this.subscription;
   }

   @Override
   public SubscriptionMatcher[] getMatchers() {
      return this.matchers;
   }

   public static String[] getErrorTypes() {
      return ERROR_TYPES;
   }

   static {
      setErrorTypes(null);
   }
}
