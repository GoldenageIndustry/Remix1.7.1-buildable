package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;

public final class HelpCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "help <command>";
   }

   public HelpCommand() {
      super("Help", new String[]{"help", "support", "?"});
      this.addSubcommand(Command.create(1, HelpCommand::showHelp));
   }

   private static Boolean showHelp(String[] arr) {
      if (arr.length > 1) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ICommandHandler var2 = RemixClientBootstrap.commandManager.getCommandHandler();
         IMinecraftCommand var3 = var2.executeCommand(arr[1]);
         if (var3 != null) {
            CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + var3.getName());
            CommandManager.logError("" + ChatFormatting.GRAY + ChatFormatting.BOLD + "Usage: " + ChatFormatting.WHITE + var3.getCommandName());
            StringBuilder var4 = new StringBuilder("" + ChatFormatting.GRAY + ChatFormatting.BOLD + "Aliases: " + ChatFormatting.WHITE);
            int var5 = 1;
            String[] var6 = var2.splitArguments(arr[1]);
            if (var6 != null) {
               for (String var10 : var6) {
                  var4.append(var10).append(var5 == var6.length ? "" : ", ");
                  var5++;
               }

               CommandManager.logError(var4.toString());
            }
         } else {
            CommandManager.logError("Command not found, sorry");
         }
      } else {
         CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
         CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "|          Help          |");
         CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
         RemixClientBootstrap var13 = RemixClientSecurityBootstrap.INSTANCE.getTuple();

         for (IMinecraftCommand var12 : RemixClientBootstrap.commandManager.getCommandHandler().getCommands().getList()) {
            CommandManager.logError(RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName + var12.getName());
         }

         CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
      }

      return true;
   }
}
