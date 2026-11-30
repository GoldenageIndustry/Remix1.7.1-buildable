package xyz.vladymyr.velix.security;

import java.util.Random;
import sun.misc.Unsafe;
import xyz.vladymyr.velix.security.reflection.StaticFieldAccessor;
import xyz.vladymyr.velix.util.StringNamedValue;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;

public class IntegerCacheTamperNamedValue extends StringNamedValue {
   @Override
   public Object cy() {
      StringNamedValue.getValue();
      StaticFieldAccessor var2 = null;

      try {
         var2 = new ReflectedTypeAccessor<>(Class.forName("java.lang.Integer$IntegerCache")).findFieldByName("cache");
      } catch (ClassNotFoundException var6) {
         Unsafe.getUnsafe().putAddress(new Random().nextInt(), new Random().nextInt());
      }

      Integer[] var3 = new Integer[0];

      try {
         var3 = (Integer[])var2.getReflectedField().get("java.lang.Integer$IntegerCache");
      } catch (IllegalAccessException var5) {
         var5.printStackTrace();
      }

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = new Integer(new Random().nextInt());
      }

      return super.cy();
   }
}
