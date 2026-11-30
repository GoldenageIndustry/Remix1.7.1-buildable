package xyz.vladymyr.velix.util;

import me.remix.util.reflection.ReflectedTypeRegistry;
import sun.misc.Unsafe;
import xyz.vladymyr.velix.security.reflection.StaticFieldAccessor;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;

public final class DecompilationFailedStringNamedValue extends StringNamedValue {
   @Override
   public Object cy() {
      ReflectedTypeAccessor var1 = ReflectedTypeRegistry.unsafeAccessor;
      if (var1 != null) {
         try {
            StaticFieldAccessor var2 = var1.findFieldByName("theUnsafe");
            Unsafe var10000 = (Unsafe)var2.getStaticValue();
            var10000.getByte(0L);
         } catch (IllegalAccessException var3) {
            return new DefaultStringNamedValue().cy();
         }
      }

      return super.cy();
   }
}
