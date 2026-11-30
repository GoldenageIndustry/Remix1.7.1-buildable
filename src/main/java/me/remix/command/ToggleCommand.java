package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ModuleConfigStore;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.module.render.ClickGuiModule;

public final class ToggleCommand extends AbstractCommand {
   private final String offLabel;
   private final String onLabel = "" + ChatFormatting.BOLD + ChatFormatting.GREEN + "On";

   public ToggleCommand() {
      super("Toggle", new String[]{"toggle", "t"});
      this.offLabel = "" + ChatFormatting.BOLD + ChatFormatting.RED + "Off";
      this.addSubcommand(Command.create(2, this::execute));
   }

   @Override
   public String getCommandName() {
      return "toggle <module/*>";
   }

   private Boolean execute(String[] arr) {
      if (arr[1].equalsIgnoreCase("*")) {
         List var7 = ModuleManager.MODULES;
         int var4 = 0;

         for (int var5 = var7.size(); var4 < var5; var4++) {
            ToggleableModule var6 = (ToggleableModule)var7.get(var4);
            if (var6.isVisible()) {
               var6.toggle();
            }
         }

         CommandManager.logError("Disabled all modules!");
         RemixClientBootstrap var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
         return true;
      } else {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ToggleableModule var3 = RemixClientBootstrap.moduleManager.getModuleByName(arr[1]);
         if (var3 != null) {
            if (var3 instanceof ClickGuiModule) {
               CommandManager.logError("Use a keybind as everyone else");
            } else {
               var3.toggle();
               CommandManager.logError(var3.getName() + " was set to " + (var3.isVisible() ? this.onLabel : this.offLabel));
               var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
            }

            return true;
         } else {
            CommandManager.logError("Couldn't find any module called \"" + arr[1] + "\"");
            return false;
         }
      }
   }
}
