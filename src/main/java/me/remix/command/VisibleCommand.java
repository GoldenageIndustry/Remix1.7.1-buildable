package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ModuleConfigStore;
import me.remix.module.ClientModule;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;

public final class VisibleCommand extends AbstractCommand {
   private final String visibleLabel = String.valueOf(ChatFormatting.BOLD) + ChatFormatting.GREEN + "Visible";
   private final String invisibleLabel = String.valueOf(ChatFormatting.BOLD) + ChatFormatting.RED + "Invisible";

   public VisibleCommand() {
      super("visible", new String[]{"visible", "v"});
   }

   @Override
   public String getCommandName() {
      return "visible <module/*>";
   }

   @Override
   public boolean handleArgs(String[] arr) {
      if (arr.length < 2) {
         return false;
      }

      String var3 = arr[1];
      if (var3.equalsIgnoreCase("*")) {
         for (ClientModule var5 : ModuleManager.MODULES) {
            if (!var5.isShownInArrayList()) {
               var5.setVisible(true);
            }
         }

         CommandManager.logError("All modules are now visible");
         RemixClientBootstrap var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
         return true;
      } else {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ToggleableModule var4 = RemixClientBootstrap.moduleManager.getModuleByName(arr[1]);
         if (var4 != null) {
            var4.setVisible(!var4.isShownInArrayList());
            CommandManager.logError(var4.getName() + " was set to " + (var4.isShownInArrayList() ? this.visibleLabel : this.invisibleLabel));
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
            return true;
         } else {
            CommandManager.logError("Couldn't find any module called \"" + arr[1] + "\"");
            return true;
         }
      }
   }
}
