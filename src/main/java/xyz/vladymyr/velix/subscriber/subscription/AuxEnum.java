package xyz.vladymyr.velix.subscriber.subscription;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

enum aux {
   METHOD_REFLECTIVE_INVOCATION(aux.AuX.METHOD),
   METHOD_LAMBDA_INVOCATION(aux.AuX.METHOD),
   FIELD_REFLECTIVE_INVOCATION(aux.AuX.FIELD),
   FIELD_HANDLE_INVOCATION(aux.AuX.FIELD);

   protected static Lookup bTm;
   protected static boolean b;
   private aux.AuX cav;
   private static final aux[] cay = new aux[]{METHOD_REFLECTIVE_INVOCATION, METHOD_LAMBDA_INVOCATION, FIELD_REFLECTIVE_INVOCATION, FIELD_HANDLE_INVOCATION};

   public aux.AuX afT() {
      return this.cav;
   }

   aux(aux.AuX auX, aux aux) {
      this(auX);
   }

   public <O, E extends UnusedMarkerInterface> Subscription<E> m_do(Class<E> class1, O object, AnnotatedElement annotatedElement) {
      if (annotatedElement instanceof Method) {
         Method method = (Method)annotatedElement;
         method.setAccessible(true);
         return event -> invokeMethod(method, object, event);
      } else if (annotatedElement instanceof Field) {
         Field field = (Field)annotatedElement;
         field.setAccessible(true);
         return event -> assignField(field, object, event);
      } else {
         throw new IllegalArgumentException("Unsupported subscription element: " + annotatedElement);
      }
   }

   private static void invokeMethod(Method method, Object target, Object event) {
      try {
         method.invoke(target, event);
      } catch (InvocationTargetException exception) {
         Throwable cause = exception.getCause();
         if (cause instanceof RuntimeException) {
            throw (RuntimeException)cause;
         } else if (cause instanceof Error) {
            throw (Error)cause;
         } else {
            throw new IllegalStateException(cause);
         }
      } catch (IllegalAccessException exception) {
         throw new IllegalStateException(exception);
      }
   }

   private static void assignField(Field field, Object target, Object event) {
      try {
         field.set(target, event);
      } catch (IllegalAccessException exception) {
         throw new IllegalStateException(exception);
      }
   }

   aux(aux.AuX auX) {
      this.cav = auX;
   }

   static {
      Lookup var8;
      boolean var9;
      try {
         Field var10 = Lookup.class.getDeclaredField("IMPL_LOOKUP");
         var10.setAccessible(true);
         var8 = (Lookup)var10.get(null);
         var9 = true;
      } catch (ReflectiveOperationException var11) {
         var8 = MethodHandles.lookup();
         var9 = false;
      }

      bTm = var8;
      b = var9;
   }

   private enum AuX {
      FIELD,
      METHOD;
   }
}
