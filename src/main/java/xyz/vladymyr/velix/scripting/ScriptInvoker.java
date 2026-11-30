package xyz.vladymyr.velix.scripting;

import javax.script.Invocable;
import javax.script.ScriptException;

public class ScriptInvoker {
   private final Invocable invocable;

   public Object invokeFunction(String string, Object... arr) {
      try {
         return this.invocable.invokeFunction(string, arr);
      } catch (ScriptException | NoSuchMethodException var4) {
         var4.printStackTrace();
         return null;
      }
   }

   public ScriptInvoker(Invocable invocable) {
      getScriptVersion();
      this.invocable = invocable;
   }

   public static int getScriptVersion() {
      return 29;
   }

   public Invocable getInvocable() {
      return this.invocable;
   }
}
