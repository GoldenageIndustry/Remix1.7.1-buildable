package xyz.vladymyr.velix.util.reflection;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import xyz.vladymyr.velix.util.reflect.AnnotatedElementCollector;

public final class FieldCollector implements AnnotatedElementCollector<Field> {
   private final Map<Class<?>, Reference<Field[]>> classFieldCache = new WeakHashMap<>();

   public Field[] getAllFields(Class<?> class1) {
      MethodCollector.getDebugName();
      Reference var3 = this.classFieldCache.get(class1);
      if (var3 != null) {
         Field[] var4 = (Field[])var3.get();
         if (var4 != null) {
            return (Field[])var4.clone();
         }
      }

      ArrayList var6 = new ArrayList();
      this.collectElements(class1, var6);
      Field[] var5 = (Field[])var6.toArray(new Field[var6.size()]);
      this.classFieldCache.put(class1, new SoftReference<>(var5));
      return (Field[])var5.clone();
   }

   @Override
   public void collectElements(Class<?> class1, List<Field> list) {
      if (class1 != null) {
         Field[] var4 = class1.getDeclaredFields();
         int var5 = 0;

         label33:
         for (int var6 = var4.length; var5 < var6; var5++) {
            Field var7 = var4[var5];

            for (Field var9 : list) {
               if (this.areEquivalent(var9, var7)) {
                  continue label33;
               }
            }

            list.add(var7);
         }

         this.collectElements(class1.getSuperclass(), list);
         Class[] var10 = class1.getInterfaces();
         int var11 = 0;

         for (int var12 = var10.length; var11 < var12; var11++) {
            Class var13 = var10[var11];
            this.collectElements(var13, list);
         }
      }
   }

   public boolean areEquivalent(Field field1, Field field2) {
      return !Modifier.isPrivate(field1.getModifiers()) && field1.getName().equals(field2.getName());
   }

   public Field[] getAnnotatedElements(Class<?> class1) {
      return this.getAllFields(class1);
   }
}
