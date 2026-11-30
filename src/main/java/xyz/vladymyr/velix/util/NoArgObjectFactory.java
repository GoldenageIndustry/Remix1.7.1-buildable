package xyz.vladymyr.velix.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public final class NoArgObjectFactory<T> implements ObjectFactory<T> {
   private static final NoArgObjectFactory<?> INSTANCE = new NoArgObjectFactory();
   public static int instantiationCount;

   private NoArgObjectFactory() {
   }

   public static <T> NoArgObjectFactory<T> getInstance() {
      return (NoArgObjectFactory<T>)INSTANCE;
   }

   @Override
   public T create(Class<? extends T> class1, ClassLoader classLoader) throws ReflectiveCallException {
      try {
         Constructor var4 = class1.getDeclaredConstructor();
         if (!var4.isAccessible()) {
            var4.setAccessible(true);
         }

         try {
            return (T)var4.newInstance();
         } finally {
            instantiationCount++;
         }
      } catch (NoSuchMethodException var12) {
         throw new ReflectiveCallException("Unable to find a valid zero-argument constructor for class \\\"" + class1.getCanonicalName() + "\\\"");
      } catch (IllegalAccessException var13) {
         throw new ReflectiveCallException("Cannot access zero-argument constructor of class \\\"" + class1.getCanonicalName() + "\\\":", var13);
      } catch (InvocationTargetException | InstantiationException var14) {
         var14.printStackTrace();
         throw new ReflectiveCallException("An exception was thrown while trying to instantiate \\\"" + class1.getCanonicalName() + "\\\":", var14);
      }
   }
}
