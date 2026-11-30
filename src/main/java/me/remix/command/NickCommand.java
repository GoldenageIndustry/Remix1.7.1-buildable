package me.remix.command;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

public final class NickCommand extends AbstractCommand {
   private static Boolean copyNickToClipboard(String[] arr) {
      try {
         String var1 = mc.thePlayer.getNameClear();
         StringSelection var2 = new StringSelection(var1);
         Clipboard var3 = Toolkit.getDefaultToolkit().getSystemClipboard();
         var3.setContents(var2, null);
         CommandManager.logError("Your player name \"" + var1 + "\" was copied into your clipboard");
         return true;
      } catch (Exception var4) {
         CommandManager.logError("Something went wrong, sorry");
         return false;
      }
   }

   public NickCommand() {
      super("nick", new String[]{"nick"});
      this.addSubcommand(Command.create(1, NickCommand::copyNickToClipboard));
   }

   @Override
   public String getCommandName() {
      return "nick";
   }
}
