package xyz.vladymyr.velix.util.reflection;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import xyz.vladymyr.velix.util.reflect.AnnotatedElementCollector;

public final class MethodCollector implements AnnotatedElementCollector<Method> {
   private final Map<Class<?>, Reference<Method[]>> classMethodCache = new WeakHashMap<>();
   private static String debugName;

   @Override
   public void collectElements(Class<?> class1, List<Method> list) {
      if (class1 != null) {
         int var4 = list.size();
         Method[] var5 = class1.getDeclaredMethods();
         int var6 = 0;

         label34:
         for (int var7 = var5.length; var6 < var7; var6++) {
            Method var8 = var5[var6];

            for (int var9 = 0; var9 < var4; var9++) {
               Method var10 = list.get(var9);
               if (this.areEquivalent(var10, var8)) {
                  continue label34;
               }
            }

            list.add(var8);
         }

         this.collectElements(class1.getSuperclass(), list);
         Class[] var11 = class1.getInterfaces();
         int var12 = 0;

         for (int var13 = var11.length; var12 < var13; var12++) {
            Class var14 = var11[var12];
            this.collectElements(var14, list);
         }
      }
   }

   public Method[] getAllMethods(Class<?> class1) {
      getDebugName();
      Reference var3 = this.classMethodCache.get(class1);
      if (var3 != null) {
         Method[] var4 = (Method[])var3.get();
         if (var4 != null) {
            return (Method[])var4.clone();
         }
      }

      ArrayList var6 = new ArrayList();
      this.collectElements(class1, var6);
      Method[] var5 = (Method[])var6.toArray(new Method[var6.size()]);
      this.classMethodCache.put(class1, new SoftReference<>(var5));
      return (Method[])var5.clone();
   }

   public Method[] getAnnotatedElements(Class<?> class1) {
      return this.getAllMethods(class1);
   }

   public static String getDebugName() {
      return debugName;
   }

   public boolean areEquivalent(Method method1, Method method2) {
      return !Modifier.isPrivate(method1.getModifiers())
         && method1.getName().equals(method2.getName())
         && method1.getReturnType().isAssignableFrom(method2.getReturnType())
         && Arrays.equals(method1.getParameterTypes(), method2.getParameterTypes());
   }

   public static void setDebugName(String string) {
      debugName = string;
   }
}
