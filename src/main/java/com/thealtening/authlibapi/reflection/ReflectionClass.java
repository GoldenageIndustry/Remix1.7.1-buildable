package com.thealtening.authlibapi.reflection;

import java.lang.reflect.Field;
import java.util.HashMap;
import net.minecraft.entity.Entity;

public class ReflectionClass {
   private final HashMap<String, ReflectionField> b;
   private final Class<?> a;

   public ReflectionClass(String string) {
      this(string, null);
   }

   public ReflectionClass(Class<?> class1, Object object) {
      String[] var10000 = ReflectionField.b();
      this.b = new HashMap<>();
      String[] var3 = var10000;
      this.a = class1;

      for (Field var7 : class1.getDeclaredFields()) {
         this.b.put(var7.getName(), new ReflectionField(class1, var7, object));
         if (var3 == null) {
            break;
         }
      }
   }

   public HashMap<String, ReflectionField> a() {
      return this.b;
   }

   public ReflectionField a(String string) {
      return this.b.get(string);
   }

   public ReflectionClass(String string, Object object) {
      String[] var10000 = ReflectionField.b();
      this.b = new HashMap<>();
      String[] var3 = var10000;

      try {
         this.a = Class.forName(string);

         for (Field var7 : this.a.getDeclaredFields()) {
            this.b.put(var7.getName(), new ReflectionField(this.a, var7, object));
            if (var3 == null) {
               break;
            }
         }
      } catch (ClassNotFoundException var8) {
         throw new RuntimeException("AuthLib not located in the classpath");
      }

      if (false) {
         ReflectionField.b(new String[4]);
      }
   }

   public ReflectionClass(Class<?> class1) {
      this(class1, null);
   }
}
