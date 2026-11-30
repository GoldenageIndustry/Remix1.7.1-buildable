package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.util.StringNamedValue;

public final class NullPointerNamedValue extends StringNamedValue {
   @Override
   public Object cy() {
      NullPointerException var1 = new NullPointerException();
      var1.setStackTrace(new StackTraceElement[0]);
      throw var1;
   }
}
