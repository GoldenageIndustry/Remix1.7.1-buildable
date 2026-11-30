package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;

public final class System32NamedValue extends NamedObject<String> {
   public System32NamedValue() {
      super(SystemScriptFunctionRegistry.getPropertyFunction.apply("windir") + "\\system32\\tasklist.exe", "Windows");
   }
}
