package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.scripting.ScriptInvoker;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class DeferredNamedPair implements NamedPair {
   private final ManagedList<xyz.vladymyr.velix.util.function.StringSupplier2> suppliers;
   private final String firstName;

   public DeferredNamedPair(String string, ManagedList<xyz.vladymyr.velix.util.function.StringSupplier2> agv) {
      this.firstName = string;
      this.suppliers = agv;
   }

   @Override
   public String getSecondName() {
      StringBuilder var2 = new StringBuilder();
      ScriptInvoker.getScriptVersion();

      for (xyz.vladymyr.velix.util.function.StringSupplier2 var4 : this.suppliers.getList()) {
         var2.append(var4.getFirstValue());
      }

      return var2.toString();
   }

   @Override
   public String getFirstName() {
      return this.firstName;
   }
}
