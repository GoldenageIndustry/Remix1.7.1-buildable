package me.remix.command;

import java.util.function.Function;
import me.remix.client.RemixClientSecurityBootstrap;

public abstract class AbstractCommandHandler implements CommandResultFactory {
   private static final Function<String, String> PREFIX_EXTRACTOR = AbstractCommandHandler::extractPrefix;

   private static String extractPrefix(String string) {
      String var1 = RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName;
      return string.startsWith(var1) ? var1 : "";
   }

   @Override
   public CommandResult create(String string) {
      CommandResult.values();
      String var3 = this.getFunction().apply(string);
      if (var3.isEmpty()) {
         return CommandResult.INVALID_MESSAGE;
      }

      String[] var4 = string.substring(var3.length()).split(" ");
      boolean var5 = false;
      String var6 = var4[0];
      if (!var6.isEmpty()) {
         for (IMinecraftCommand var8 : this.getCommandResult().getCommands().getList()) {
            for (String var12 : var8.getArgs()) {
               if (var12.equalsIgnoreCase(var6)) {
                  if (!var8.handleArgs(var4)) {
                     return new CommandResult("Usage: " + var8.getCommandName());
                  }

                  var5 = true;
                  break;
               }
            }
         }
      }

      return !var5 ? new CommandResult("Command not found, use " + var3 + "help for the full command list") : CommandResult.EXECUTED_CORRECTLY;
   }

   @Override
   public Function<String, String> getFunction() {
      return PREFIX_EXTRACTOR;
   }
}
