package xyz.vladymyr.velix.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.NoSuchElementException;

public final class ConstructorObjectFactory<T> implements ObjectFactory<T> {
   private final Object[] constructorArguments;
   public static int instantiationCount;
   private final Class[] parameterTypes;

   private void ensureAccessible(Constructor<?> constructor) {
      if (!constructor.isAccessible()) {
         constructor.setAccessible(true);
      }
   }

   public ConstructorObjectFactory(Object[] var1, Class[] var2) {
      this.constructorArguments = var1;
      this.parameterTypes = var2;
   }

   private static Constructor<?> findConstructor(Class<?> class1, Object[] arr) throws NoSuchMethodException {
      ReflectiveCallException.getDetailMessage();

      for (Constructor var6 : class1.getDeclaredConstructors()) {
         if (Arrays.equals(var6.getParameterTypes(), arr)) {
            return var6;
         }
      }

      throw new NoSuchMethodException("No constructor(s) matching parameters " + Arrays.toString(arr));
   }

   @Override
   public T create(Class<? extends T> class1, ClassLoader classLoader) throws ReflectiveCallException {
      Constructor var4;
      try {
         var4 = findConstructor(class1, this.parameterTypes);
      } catch (NoSuchMethodException var12) {
         throw new ReflectiveCallException("Unable to instantiate plugin with type \\\"" + class1.getSimpleName() + "\\\":", var12);
      }

      this.ensureAccessible(var4);

      try {
         try {
            return (T)var4.newInstance(this.constructorArguments);
         } finally {
            instantiationCount++;
         }
      } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchElementException var11) {
         throw new ReflectiveCallException("Unable to instantiate plugin with type \\\"" + class1.getCanonicalName() + "\\\":", var11);
      }
   }
}
