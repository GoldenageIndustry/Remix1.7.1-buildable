package me.remix.command;

import com.google.common.base.Joiner;
import java.util.Arrays;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.render.HudModule;
import me.remix.ui.hud.Notification;
import me.remix.util.render.RenderPriority;

public final class ClientNameCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "clientname <name>";
   }

   public ClientNameCommand() {
      super("ClientName", new String[]{"clientname", "name"});
      this.addSubcommand(Command.create(1, ClientNameCommand::setClientName));
      this.registerSubcommand("reset", new String[]{"reset", "r"}, ClientNameCommand::resetClientName);
   }

   private static Boolean setClientName(String[] arr) {
      TargetCommand.hasTargets();
      int var2 = arr.length;
      if (var2 > 1) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         HudModule var3 = RemixClientBootstrap.moduleManager.hud;
         var3.watermarkElement.displayText = var3.watermarkElement.titleText;
         var3.watermarkElement.titleText = Joiner.on(" ").join(Arrays.copyOfRange(arr, 1, var2)).replaceAll("&", "§");
         Notification.register(new Notification(new String[]{"Changed!", "Client name has been changed"}, RenderPriority.LOW, 4000));
         var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadAll();
      } else {
         CommandManager.logError("Client name too short, try with another one");
      }

      return true;
   }

   private static Boolean resetClientName(String[] arr) {
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      HudModule var1 = RemixClientBootstrap.moduleManager.hud;
      String var2 = var1.watermarkElement.displayText;
      var1.watermarkElement.displayText = var1.watermarkElement.titleText;
      var1.watermarkElement.titleText = var2;
      Notification.register(new Notification(new String[]{"Back in time!", "Client name has been reset"}, RenderPriority.LOW, 4000));
      var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadAll();
      return true;
   }
}
