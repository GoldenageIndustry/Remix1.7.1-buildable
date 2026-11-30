package me.remix.command;

import me.remix.module.misc.Spammer;

public final class SpamCommand extends AbstractCommand {
   public SpamCommand() {
      super("Spam", new String[]{"spam"});
      this.addSubcommand(Command.create(2, SpamCommand::setSpamMessage));
   }

   private static Boolean setSpamMessage(String[] arr) {
      String var1 = String.join(" ", arr);
      var1 = var1.replaceFirst("spam ", "");
      Spammer.chatMessageTemplate = var1;
      CommandManager.logError("Successfully set the spam message to '" + var1 + "'!");
      return true;
   }

   @Override
   public String getCommandName() {
      return "spam <message>";
   }
}
