package xyz.vladymyr.velix.event;

import java.io.Serializable;
import me.remix.event.ListenerPriority;

public class SubscriberMethod<R> implements Serializable {
   public static String METHOD_NAME = "modification";
   public static String a = "access";
   private R target;
   private static boolean cancelled;
   public static String SIGNATURE = "interaction";
   private String methodName;
   private ListenerPriority priority;

   public SubscriberMethod(R object, String string, ListenerPriority alO) {
      this.target = object;
      this.methodName = string;
      this.priority = alO;
   }

   public static boolean isCancelled() {
      return false;
   }

   public int getPriorityLevel() {
      return this.priority.getPriorityLevel();
   }

   public R getTarget() {
      return this.target;
   }

   public static void setCancelled(boolean boolean1) {
      cancelled = boolean1;
   }

   public String getMethodName() {
      return this.methodName;
   }

   public static boolean hasPriority() {
      return cancelled;
   }

   static {
      setCancelled(true);
   }
}
