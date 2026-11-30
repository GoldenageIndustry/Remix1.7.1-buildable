package xyz.vladymyr.velix.util.reflect;

import java.util.Optional;
import me.remix.util.reflection.ReflectedTypeRegistry;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.security.reflection.StaticFieldAccessor;
import xyz.vladymyr.velix.util.ConstructorObjectFactory;
import xyz.vladymyr.velix.util.NoArgObjectFactory;
import xyz.vladymyr.velix.util.ReflectiveCallException;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class ReflectedTypeAccessor<T> {
   private final Class<T> reflectedType;
   private final ManagedList<StaticFieldAccessor> declaredFields;
   private static Entity[] EMPTY_ARGUMENTS;
   private final ManagedList<StaticMethodHandle> declaredMethods;

   public ManagedList<StaticMethodHandle> getDeclaredFields() {
      return this.declaredMethods;
   }

   public static void setEmptyArguments(Entity[] arr) {
      EMPTY_ARGUMENTS = arr;
   }

   public StaticMethodHandle findMethod(String string, Class<?> class2) {
      getEmptyArguments();

      for (StaticMethodHandle var5 : this.declaredMethods.getList()) {
         if (var5.getMethod().getName().equals(string) && var5.getReturnType().equals(class2)) {
            return var5;
         }
      }

      return null;
   }

   public ManagedList<StaticFieldAccessor> getDeclaredMethods() {
      return this.declaredFields;
   }

   public static Entity[] getEmptyArguments() {
      return EMPTY_ARGUMENTS;
   }

   public T createInstance(Object[] var1, Class[] var2) throws ReflectiveCallException {
      return new ConstructorObjectFactory<T>(var1, var2).create(this.reflectedType, ReflectedTypeAccessor.class.getClassLoader());
   }

   public StaticFieldAccessor findFieldByType(Class<?> class1) {
      getEmptyArguments();
      StaticFieldAccessor var3 = null;

      for (StaticFieldAccessor var5 : this.declaredFields.getList()) {
         if (var5.getFieldType().equals(class1)) {
            var3 = var5;
         }
      }

      return var3;
   }

   public StaticFieldAccessor findFieldByTypeId(int integer) {
      Optional var2 = ReflectedTypeRegistry.ENUM_VALUES.findTypeAccessor(integer);
      if (var2.isPresent()) {
         Class var3 = ((ReflectedTypeAccessor)var2.get()).getReflectedType();
         return this.findFieldByType(var3);
      } else {
         return null;
      }
   }

   public ReflectedTypeAccessor(Class<T> class1) {
      this.reflectedType = class1;
      this.declaredFields = StaticFieldAccessor.captureDeclaredFields(class1);
      this.declaredMethods = StaticMethodHandle.collectDeclaredMethods(class1);
   }

   public Class<?> getReflectedType() {
      return this.reflectedType;
   }

   public StaticFieldAccessor findFieldFromType(ReflectedTypeAccessor<?> agR) {
      return this.findFieldByType(agR.getReflectedType());
   }

   public StaticFieldAccessor findFieldByName(String string) {
      getEmptyArguments();
      StaticFieldAccessor var3 = null;

      for (StaticFieldAccessor var5 : this.declaredFields.getList()) {
         if (var5.getFieldName().equals(string)) {
            var3 = var5;
         }
      }

      return var3;
   }

   public T createDefaultInstance() throws ReflectiveCallException {
      return NoArgObjectFactory.<T>getInstance().create(this.reflectedType, ReflectedTypeAccessor.class.getClassLoader());
   }
}
