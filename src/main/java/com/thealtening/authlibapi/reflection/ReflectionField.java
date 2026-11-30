package com.thealtening.authlibapi.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class ReflectionField {
   private final Object b;
   private static String[] d;
   private final Class<?> a;
   private final Field c;

   public static String[] b() {
      return d;
   }

   private void a(int integer) throws IllegalAccessException, NoSuchFieldException {
      Field var2 = Field.class.getDeclaredField("modifiers");
      var2.setAccessible(true);
      var2.setInt(this.c, integer);
   }

   public ReflectionField(Class<?> class1, Field field, Object object) {
      this.a = class1;
      this.c = field;
      this.b = object;
   }

   public static void b(String[] arr) {
      d = arr;
   }

   public boolean a(Object object) throws Exception {
      boolean var3 = this.c.isAccessible();
      this.c.setAccessible(true);
      int var4 = -1;

      try {
         if (Modifier.isFinal(this.c.getModifiers())) {
            var4 = this.c.getModifiers();
            this.a();
         }

         this.c.set(this.b, object);
         this.c.setAccessible(var3);
         if (var4 != -1) {
            this.a(var4);
         }

         return true;
      } catch (IllegalAccessException | NoSuchFieldException var6) {
         this.c.setAccessible(var3);
         throw new Exception(var6);
      }
   }

   private void a() throws IllegalAccessException, NoSuchFieldException {
      Field var1 = Field.class.getDeclaredField("modifiers");
      var1.setAccessible(true);
      var1.setInt(this.c, this.c.getModifiers() & -17);
   }

   static {
      b(new String[4]);
   }
}
