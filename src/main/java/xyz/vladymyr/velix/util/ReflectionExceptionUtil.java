package xyz.vladymyr.velix.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.UndeclaredThrowableException;

public class ReflectionExceptionUtil {
   public static void rethrowThrowable(Throwable throwable) {
      if (throwable instanceof RuntimeException) {
         throw (RuntimeException)throwable;
      } else if (throwable instanceof Error) {
         throw (Error)throwable;
      } else {
         throw new UndeclaredThrowableException(throwable);
      }
   }

   public static void rethrowInvocationTarget(InvocationTargetException invocationTargetException) {
      rethrowThrowable(invocationTargetException.getTargetException());
   }

   public static void rethrowReflectionException(Exception exception) {
      if (exception instanceof NoSuchMethodException) {
         throw new IllegalStateException("Couldn't find the method:\n" + exception.getMessage());
      }

      if (exception instanceof IllegalAccessException) {
         throw new IllegalStateException("Unable to access method:\n" + exception.getMessage());
      }

      if (exception instanceof InvocationTargetException) {
         rethrowInvocationTarget((InvocationTargetException)exception);
      }

      if (exception instanceof RuntimeException) {
         throw (RuntimeException)exception;
      } else {
         throw new UndeclaredThrowableException(exception);
      }
   }
}
