package me.remix.command;

import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ModuleConfigStore;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.ui.hud.Notification;
import me.remix.util.render.RenderPriority;
import org.lwjgl.input.Keyboard;

public final class BindCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "bind <clear/module> <key>";
   }

   private static Boolean setModuleBind(String[] arr) {
      TargetCommand.isTargetOnly();
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ToggleableModule var2 = RemixClientBootstrap.moduleManager.getModuleByName(arr[1]);
      if (var2 != null) {
         if (var2.getCategory() == ClientModuleCategory.WORLD) {
            CommandManager.logError("I wouldn't do that");
         } else {
            String var3 = arr[2].toUpperCase();
            int var4 = Keyboard.getKeyIndex(var3);
            var2.setKeyCode(var4);
            CommandManager.logError(var2.getName() + "'s bind was set to " + var3 + " (Code: " + var4 + ")");
            Notification.register(
               new Notification(new String[]{"Binded!", var2.getName() + "'s bind was set to " + var3 + " (Code: " + var4 + ")"}, RenderPriority.LOW, 4000)
            );
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
         }

         return true;
      } else {
         CommandManager.logError("Couldn't find any module called \"" + arr[1] + "\"");
         return true;
      }
   }

   public BindCommand() {
      super("Bind", new String[]{"b", "bind", "setBind"});
      this.registerSubcommand("clear", new String[]{"clear", "cl", "c", "empty"}, BindCommand::clearAllBinds);
      this.addSubcommand(Command.create(3, BindCommand::setModuleBind));
   }

   private static Boolean clearAllBinds(String[] arr) {
      TargetCommand.isTargetOnly();
      List var2 = ModuleManager.MODULES;
      int var3 = 0;

      for (int var4 = var2.size(); var3 < var4; var3++) {
         ToggleableModule var100001 = (ToggleableModule)var2.get(var3);
         var100001.setKeyCode(0);
      }

      CommandManager.logError("All binds cleared");
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
      return true;
   }
}
