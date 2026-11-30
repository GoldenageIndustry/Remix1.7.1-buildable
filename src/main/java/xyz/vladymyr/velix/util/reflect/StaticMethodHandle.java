package xyz.vladymyr.velix.util.reflect;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class StaticMethodHandle {
   private final Class<?> declaringClass;
   private final Method method;
   private final Parameter[] parameters;
   private final Class<?> returnType;

   public Method getMethod() {
      return this.method;
   }

   public Parameter[] getParameters() {
      return this.parameters;
   }

   public StaticMethodHandle(Class<?> class1, Method method) {
      this.declaringClass = class1;
      this.method = method;
      this.parameters = method.getParameters();
      this.returnType = method.getReturnType();
   }

   public Class<?> getDeclaringClass() {
      return this.declaringClass;
   }

   public Object invokeStatic(Object... arr) throws InvocationTargetException, IllegalAccessException {
      return this.method.invoke(null, arr);
   }

   public Class<?> getReturnType() {
      return this.returnType;
   }

   public static ManagedList<StaticMethodHandle> collectDeclaredMethods(Class<?> class1) {
      ManagedList var1 = ManagedCollectionFactory.createManagedList();
      Method[] var2 = class1.getDeclaredMethods();

      for (Method var6 : var2) {
         var1.add(new StaticMethodHandle(class1, var6));
      }

      return var1;
   }
}
