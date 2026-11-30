package me.remix.command;

import me.remix.client.RemixClientSecurityBootstrap;

public final class PrefixCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "prefix <newPrefix>";
   }

   public PrefixCommand() {
      super("Prefix", new String[]{"prefix", "pref"});
      this.addSubcommand(Command.create(2, PrefixCommand::execute));
   }

   private static Boolean execute(String[] arr) {
      String var1 = arr[1];
      if (var1.length() >= 2) {
         CommandManager.logError("The prefix shouldn't be more than a single character, try again");
         return false;
      } else {
         RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName = var1;
         CommandManager.logError("Prefix was set to " + var1);
         return true;
      }
   }
}
