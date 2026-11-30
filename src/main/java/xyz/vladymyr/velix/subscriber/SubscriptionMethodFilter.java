package xyz.vladymyr.velix.subscriber;

import java.lang.reflect.Method;
import me.remix.event.EventHandler;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;
import xyz.vladymyr.velix.util.reflect.SubscriptionElementFilter;

public class SubscriptionMethodFilter implements SubscriptionElementFilter<Method> {
   private static String debugName;

   public boolean matchesAnnotation(Method method, Class<? extends UnusedMarkerInterface> class2) {
      if (!this.isEventHandler(method)) {
         return false;
      }
      EventHandler eh = method.getDeclaredAnnotation(EventHandler.class);
      Class<?> ev = eh.value() != Object.class ? eh.value() : eh.mc();
      return ev == class2;
   }

   public boolean isEventHandler(Method method) {
      getDebugName();
      Class[] var3 = method.getParameterTypes();
      return SubscriptionElementFilter.super.isEventHandler(method) && var3.length == 1 && UnusedMarkerInterface.class.isAssignableFrom(var3[0]);
   }

   public static void setDebugName(String string) {
      debugName = string;
   }

   public static String getDebugName() {
      return debugName;
   }
}
