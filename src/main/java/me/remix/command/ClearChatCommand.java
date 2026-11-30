package me.remix.command;

import me.remix.ui.hud.Notification;
import me.remix.util.render.RenderPriority;

public final class ClearChatCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "clearchat";
   }

   public ClearChatCommand() {
      super("ClearChat", new String[]{"cc", "clearchat", "clear"});
      this.addSubcommand(Command.create(1, ClearChatCommand::clearChat));
   }

   private static Boolean clearChat(String[] arr) {
      mc.ingameGUI.getChatGUI().clearChatMessages();
      Notification.register(new Notification(new String[]{"Be gone chat!", "Now it's empty"}, RenderPriority.LOW, 4000));
      return true;
   }
}
