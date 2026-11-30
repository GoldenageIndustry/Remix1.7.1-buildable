package xyz.vladymyr.velix.security.reflection;

import java.lang.reflect.Field;
import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;

public final class StaticFieldAccessor {
   public static int setCount;
   private final Class<?> fieldType;
   public static Object previousStaticValue;
   public static boolean supplierValueAccessed;
   private final Field field;
   public static Object currentStaticValue;
   private final Class<?> declaringClass;
   private final String fieldName;
   private static Field FIELD_FIELD_ACCESSOR;

   public StaticFieldAccessor(Class<?> class1, Field field) {
      this.declaringClass = class1;
      this.field = field;
      this.field.setAccessible(true);
      this.fieldName = field.getName();
      this.fieldType = this.field.getType();
   }

   public Field getReflectedField() {
      return this.field;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public void setStaticValue(Object object) throws Exception {
      ReflectedTypeAccessor.getEmptyArguments();
      Object var3 = currentStaticValue;
      currentStaticValue = object;
      previousStaticValue = var3;
      this.field.setAccessible(true);
      this.field.set(null, object);
      setCount++;
   }

   public static ManagedList<StaticFieldAccessor> captureDeclaredFields(Class<?> class1) {
      ManagedList var1 = ManagedCollectionFactory.createManagedList();
      Field[] var2 = class1.getDeclaredFields();

      for (Field var6 : var2) {
         var1.add(new StaticFieldAccessor(class1, var6));
      }

      return var1;
   }

   public Class<?> getDeclaringClass() {
      return this.declaringClass;
   }

   public Class<?> getFieldType() {
      return this.fieldType;
   }

   public Object getStaticValue() throws IllegalAccessException {
      Object var1 = this.field.get(null);
      if (var1 instanceof RemixClientSecurityBootstrap && !supplierValueAccessed) {
         supplierValueAccessed = true;
      }

      return var1;
   }

   static {
      try {
         FIELD_FIELD_ACCESSOR = Field.class.getDeclaredField("modifiers");
      } catch (NoSuchFieldException var3) {
         FIELD_FIELD_ACCESSOR = null;
      }

      FIELD_FIELD_ACCESSOR.setAccessible(true);
   }
}
