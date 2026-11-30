package xyz.vladymyr.velix.scripting;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.HashMap;
import xyz.vladymyr.security.indirection.MethodBiFunction;
import xyz.vladymyr.security.indirection.MethodConsumer;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.util.ExceptionUtils;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class SystemScriptFunctionRegistry {
   private static final Lookup LOOKUP = MethodHandles.lookup();
   public static final MethodBiFunction<String, String, String> setPropertyBiFunction;
   public static MethodConsumer<Integer> exitConsumer;
   private static final Class<?> SYSTEM_CLASS = System.class;
   public static final ManagedMap<String, ScriptFunction> scriptFunctions = ManagedCollectionFactory.wrapManagedMap(new HashMap<>());
   public static final int SCRIPT_TYPE = 0;
   public static final MethodFunction<String, String> getPropertyFunction;
   public static final MethodFunction<String, String> getEnvFunction;

   private static <A, R> MethodFunction<A, R> createMethodFunction(Class<A> class1, Class<?> class2, String string) {
      try {
         String var3 = "apply";
         MethodHandle var4 = findMethodHandle(class2, string, class1);
         MethodType var5 = var4.type();
         CallSite var6 = LambdaMetafactory.metafactory(LOOKUP, var3, MethodType.methodType(MethodFunction.class), var5.generic(), var4, var5);
         return (MethodFunction)var6.getTarget().invokeExact();
      } catch (Throwable var7) {
         ExceptionUtils.rethrowThrowable(var7);
         return null;
      }
   }

   private static <A> MethodConsumer<A> createMethodConsumer(Class<A> class1, Class<?> class2, String string) {
      try {
         String var3 = "accept";
         MethodHandle var4 = findMethodHandle(class2, string, class1);
         MethodType var5 = MethodType.methodType(void.class, class1);
         CallSite var6 = LambdaMetafactory.metafactory(
            LOOKUP, var3, MethodType.methodType(MethodConsumer.class), var5.changeParameterType(0, Object.class), var4, var5
         );
         return (MethodConsumer)var6.getTarget().invokeExact();
      } catch (Throwable var7) {
         ExceptionUtils.rethrowThrowable(var7);
         return null;
      }
   }

   private static final <R> MethodHandle findMethodHandle(Class<?> class1, String string, Class... arr) {
      Method var3 = null;

      try {
         var3 = class1.getMethod(string, arr);
         var3.setAccessible(true);
      } catch (NoSuchMethodException var7) {
         ExceptionUtils.rethrowException(var7);
      }

      try {
         Lookup var4 = LOOKUP.in(class1);
         MethodHandle var5 = var4.unreflect(var3);
         if (var5 != null) {
            return var5;
         } else {
            throw new RuntimeException("Unable to do lookup on method \\\"" + var3.getName() + "\\\".");
         }
      } catch (Throwable var6) {
         ExceptionUtils.rethrowThrowable(var6);
         return null;
      }
   }

   private static <A, B, R> MethodBiFunction<A, B, R> createMethodBiFunction(Class<A> class1, Class<B> class2, Class<?> class3, String string) {
      try {
         String var4 = "apply";
         MethodHandle var5 = findMethodHandle(class3, string, class1, class2);
         MethodType var6 = var5.type();
         CallSite var7 = LambdaMetafactory.metafactory(LOOKUP, var4, MethodType.methodType(MethodBiFunction.class), var6.generic(), var5, var6);
         return (MethodBiFunction)var7.getTarget().invokeExact();
      } catch (Throwable var8) {
         ExceptionUtils.rethrowThrowable(var8);
         return null;
      }
   }

   static {
      scriptFunctions.put("gPwD", setPropertyBiFunction = createMethodBiFunction(String.class, String.class, SYSTEM_CLASS, "getProperty"));
      scriptFunctions.put("ex", exitConsumer = createMethodConsumer(int.class, SYSTEM_CLASS, "exit"));
      scriptFunctions.put("gE", getPropertyFunction = createMethodFunction(String.class, SYSTEM_CLASS, "getenv"));
      scriptFunctions.put("gP", getEnvFunction = createMethodFunction(String.class, SYSTEM_CLASS, "getProperty"));
   }
}
