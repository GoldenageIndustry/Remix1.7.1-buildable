package xyz.vladymyr.velix.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;

public final class ObfuscatedReflectionStringValue extends StringNamedValue {
   private Type[] dummyGenericTypes;

   @Override
   public Object cy() {
      StringNamedValue.getValue();
      Exception var2 = new Exception();
      var2.setStackTrace(new StackTraceElement[0]);

      try {
         new ReflectedTypeAccessor<>(Class.forName("java.lang.System")).getReflectedType().getDeclaredMethod("exit", int.class).invoke(null, -1);
      } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException var7) {
         while (true) {
            if (this.dummyGenericTypes == null) {
               Type[] var4 = new Type[]{Object.class};
               this.dummyGenericTypes = var4;
            }

            Type[] var8 = (Type[])this.dummyGenericTypes.clone();
            var8[0].getTypeName();

            try {
               throw var2;
            } catch (Exception var6) {
               var6.printStackTrace();
            }
         }
      }

      return super.cy();
   }
}
