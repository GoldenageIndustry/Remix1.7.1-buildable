package xyz.vladymyr.velix.security;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.StringSupplier;

public abstract class AbstractProcessOutputSupplier<T extends String> implements StringSupplier {
   private static String command;
   private final T commandValue;

   public String getCommand() {
      return this.commandValue;
   }

   public AbstractProcessOutputSupplier(NamedObject<T> agY) {
      this(agY.cy());
   }

   @Override
   public String getCommandValue() throws IOException {
      StringBuilder var2 = new StringBuilder();
      readCommandOutput();

      String var5;
      try (BufferedReader var3 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(this.getCommand()).getInputStream()))) {
         while ((var5 = var3.readLine()) != null) {
            var2.append(var5);
         }
      }

      return var2.toString();
   }

   public static String readCommandOutput() {
      return command;
   }

   public static void setCommand(String string) {
      command = string;
   }

   public AbstractProcessOutputSupplier(T string) {
      this.commandValue = string;
   }
}
