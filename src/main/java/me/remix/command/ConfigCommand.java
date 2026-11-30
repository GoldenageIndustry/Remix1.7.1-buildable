package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ConfigFileManager;
import me.remix.config.ModuleConfigStore;
import me.remix.module.player.AutoConfigModule;
import me.remix.ui.hud.Notification;
import me.remix.util.render.RenderPriority;

public final class ConfigCommand extends AbstractCommand {
   public ConfigCommand() {
      super("Config", new String[]{"config", "cf", "cfg"});
      this.registerSubcommand("list", new String[]{"list", "lt", "show"}, ConfigCommand::listConfigs);
      this.registerSubcommand("save", 3, new String[]{"save", "sv", "create"}, ConfigCommand::saveConfig);
      this.registerSubcommand("load", 3, new String[]{"load", "ld", "inject"}, ConfigCommand::loadConfig);
   }

   @Override
   public String getCommandName() {
      return "config <save/load/list> <config name>";
   }

   private static Boolean loadConfig(String[] arr) {
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AutoConfigModule var1 = RemixClientBootstrap.moduleManager.autoConfig;
      String var2 = arr[2];

      try {
         if (ConfigFileManager.deleteConfig(var2)) {
            CommandManager.logError("Successfully loaded a config called '" + ChatFormatting.GREEN + var2 + ChatFormatting.RESET + "'!");
            Notification.register(new Notification(new String[]{"Loaded!", var2 + ".json config has been loaded!"}, RenderPriority.LOW, 4000));
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
            var1.activeConfigName = var2;
            return true;
         } else {
            CommandManager.logError("There is no config called '" + ChatFormatting.RED + var2 + ChatFormatting.RESET + "'!");
            Notification.register(
               new Notification(new String[]{"Missing!", "Are you sure there is a config called " + var2 + "?"}, RenderPriority.NORMAL, 4000)
            );
            return false;
         }
      } catch (Exception var4) {
         var4.printStackTrace();
         CommandManager.logError("Failed at loading a config called '" + ChatFormatting.RED + var2 + ChatFormatting.RESET + "'!");
         Notification.register(new Notification(new String[]{"Error!", "Something went wrong while loading the config"}, RenderPriority.HIGH, 4000));
         return false;
      }
   }

   private static Boolean listConfigs(String[] arr) {
      ArrayList var2 = new ArrayList();
      TargetCommand.isTargetOnly();
      File var3 = ConfigFileManager.CONFIG_DIRECTORY;
      if (!var3.exists()) {
         String var13 = var3.getAbsolutePath();
         if (!var13.contains(".minecraft")) {
            CommandManager.logError("Wait, why your config folder is not inside .minecraft?");
            CommandManager.logError("It appears to be: " + var13);
            Notification.register(new Notification(new String[]{"Weird!", "Your game directory shouldn't be there..."}, RenderPriority.NORMAL, 4000));
            return true;
         } else {
            CommandManager.logError(".minecraft/Remix/Config doesn't exist...");
            Notification.register(new Notification(new String[]{"OOF!", "Save a config for it to generate"}, RenderPriority.NORMAL, 4000));
            return true;
         }
      } else {
         File[] var4 = var3.listFiles();
         if (var4 != null && var4.length != 0) {
            for (File var8 : var4) {
               String var9 = new File(var8.getName()).getName();
               int var10 = var9.lastIndexOf(46);
               String var11 = var10 == -1 ? "" : var9.substring(var10 + 1);
               if (var11.equalsIgnoreCase("json")) {
                  String var12 = var9.substring(0, var10);
                  var2.add(var12);
               }
            }

            CommandManager.logError("You have the following configs: \n " + var2.toString().replace("[", "").replace("]", ""));
            return true;
         } else {
            CommandManager.logError("You have no configs saved!");
            return true;
         }
      }
   }

   private static Boolean saveConfig(String[] arr) {
      String var1 = arr[2];

      try {
         ConfigFileManager.createConfig(var1);
         CommandManager.logError("Successfully saved a config called '" + ChatFormatting.GREEN + var1 + ChatFormatting.RESET + "'!");
         Notification.register(new Notification(new String[]{"Saved!", "Successfully created " + var1 + ".json!"}, RenderPriority.LOW, 4000));
         return true;
      } catch (IOException var3) {
         CommandManager.logError("Failed at saving a config called '" + ChatFormatting.RED + var1 + ChatFormatting.RESET + "'!");
         Notification.register(new Notification(new String[]{"Failed!", "Couldn't save " + var1 + ".json!"}, RenderPriority.HIGH, 4000));
         return false;
      }
   }
}
