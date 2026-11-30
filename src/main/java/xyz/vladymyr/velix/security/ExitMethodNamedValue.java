package xyz.vladymyr.velix.security;

import xyz.vladymyr.security.indirection.MethodConsumer;
import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;
import xyz.vladymyr.velix.util.StringNamedValue;

public final class ExitMethodNamedValue extends StringNamedValue {
   @Override
   public Object cy() {
      ((MethodConsumer)SystemScriptFunctionRegistry.scriptFunctions.get("ex")).accept(-1);
      return super.cy();
   }
}
