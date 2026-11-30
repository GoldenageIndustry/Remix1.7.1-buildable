package xyz.vladymyr.velix.util;

public final class DefaultStringNamedValue extends StringNamedValue {
   @Override
   public Object cy() {
      Object[] var1 = null;

      try {
         while (true) {
            Object[] var2 = new Object[]{var1};
            var1 = var2;
         }
      } finally {
         return this.cy();
      }
   }
}
