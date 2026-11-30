package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.Map.Entry;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.player.AutoConfigModule;
import me.remix.module.world.LocrawListener;
import me.remix.ui.hud.Notification;
import me.remix.util.HypixelDetector;
import me.remix.util.hypixel.HypixelGameType;
import me.remix.util.hypixel.HypixelServerInfo;
import me.remix.util.render.RenderPriority;
import net.minecraft.client.multiplayer.ServerData;

public final class AutoConfigCommand extends AbstractCommand {
   private static Boolean addAutoConfig(String[] arr) {
      TargetCommand.isTargetOnly();
      System.out.println(arr.length);
      if (arr.length <= 2) {
         return false;
      }

      if (arr.length == 3) {
         CommandManager.logError("You forgot to add the config to load!");
         return false;
      }

      String var2 = arr[2];
      String var3 = arr[3];
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AutoConfigModule var4 = RemixClientBootstrap.moduleManager.autoConfig;
      HypixelGameType var5 = HypixelGameType.fromApiName(var2);
      if (var5 != HypixelGameType.SPEED_UHC) {
         var4.serverConfigMap.put(new ProxyServerEntry("_", "_", false, var2, 25565), var3);
         CommandManager.logError("Added " + var3 + " config for Hypixel: " + var2);
         Notification.register(new Notification(new String[]{"Detected Hypixel!", "Config for this game mode has been added"}, RenderPriority.LOW, 4000));
      } else {
         var4.serverConfigMap.put(new ProxyServerEntry("_", var2), var3);
         CommandManager.logError("Added " + var3 + " config for: " + var2);
         Notification.register(new Notification(new String[]{"Added!", "Config for this server mode has been added"}, RenderPriority.LOW, 4000));
      }

      return true;
   }

   public AutoConfigCommand() {
      super("AutoConfig", new String[]{"autocfg", "serverconfig"});
      this.registerSubcommand("current", 1, new String[]{"current", "this"}, AutoConfigCommand::addCurrentServerConfig);
      this.registerSubcommand("add", 2, new String[]{"add", "plus"}, AutoConfigCommand::addAutoConfig);
      TargetCommand.hasTargets();
      this.registerSubcommand("remove", 1, new String[]{"remove", "minus"}, AutoConfigCommand::removeAutoConfig);
      this.registerSubcommand("list", new String[]{"list", "lt", "show"}, AutoConfigCommand::listAutoConfigs);
   }

   @Override
   public String getCommandName() {
      return "autocfg add/remove/list <server> <config>";
   }

   private static Boolean addCurrentServerConfig(String[] arr) {
      TargetCommand.hasTargets();
      System.out.println(arr.length);
      if (arr.length < 2) {
         CommandManager.logError("You forgot to add the config to load!");
         return false;
      }

      String var2 = arr[2];
      ServerData var3 = mc.getCurrentServerData();
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AutoConfigModule var4 = RemixClientBootstrap.moduleManager.autoConfig;
      if (var3 != null) {
         if (HypixelDetector.isHypixelServer()) {
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            LocrawListener var5 = RemixClientBootstrap.moduleManager.locrawListener;
            HypixelServerInfo var6 = var5.getServerInfo();
            if (var6 != null) {
               String var7 = var6.getGameType().getApiName();
               ProxyServerEntry var8 = var4.findServerEntry(var7);
               var4.serverConfigMap.put(new ProxyServerEntry(var3.serverName, var3.serverIP, false, var7, 25565), var2);
               if (var8 != null) {
                  var4.serverConfigMap.remove(var8);
               }

               CommandManager.logError("Added " + var2 + " config for Hypixel: " + var7);
               Notification.register(new Notification(new String[]{"Detected Hypixel!", "Config for this game mode has been added"}, RenderPriority.LOW, 4000));
            }
         } else {
            String var9 = var3.serverIP;
            ProxyServerEntry var10 = var4.findServerEntry(var9);
            var4.serverConfigMap.put(new ProxyServerEntry(var3.serverName, var9), var2);
            if (var10 != null) {
               Notification.register(
                  new Notification(new String[]{"Replaced!", "Previous config for this server has been replaced"}, RenderPriority.NORMAL, 4000)
               );
               var4.serverConfigMap.remove(var10);
            }

            CommandManager.logError("Added " + var2 + " config for " + var3.serverName);
            Notification.register(new Notification(new String[]{"Added!", "Added " + var2 + " config for " + var3.serverName}, RenderPriority.LOW, 4000));
         }
      }

      return true;
   }

   private static Boolean removeAutoConfig(String[] arr) {
      TargetCommand.hasTargets();
      System.out.println(arr.length);
      if (arr.length <= 2) {
         CommandManager.logError("You forgot to specify the server to remove from auto-config!");
         return false;
      }

      String var2 = arr[2];
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AutoConfigModule var3 = RemixClientBootstrap.moduleManager.autoConfig;
      ProxyServerEntry var4 = var3.findServerEntry(var2);
      if (var4 != null) {
         var3.serverConfigMap.remove(var4);
         String var5 = "Removed \"" + var2 + "\" from auto-config";
         CommandManager.logError(var5);
         Notification.register(new Notification(new String[]{"Removed!", var5}, RenderPriority.LOW, 4000));
      } else {
         String var6 = "There is no config for \"" + var2 + "\" in auto-config";
         CommandManager.logError(var6);
         Notification.register(new Notification(new String[]{"Missing!", var6}, RenderPriority.NORMAL, 4000));
      }

      return true;
   }

   private static Boolean listAutoConfigs(String[] arr) {
      TargetCommand.isTargetOnly();
      System.out.println(arr.length);
      boolean var2 = false;
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "Auto config list");
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AutoConfigModule var3 = RemixClientBootstrap.moduleManager.autoConfig;

      for (Entry var5 : var3.serverConfigMap.entrySet()) {
         ProxyServerEntry var6 = (ProxyServerEntry)var5.getKey();
         String var7 = var6.getPrefix();
         CommandManager.logError((!var7.equals("_") ? var6.getPrefix() : var6.getName()) + " : " + (String)var5.getValue() + ".json");
         var2 = true;
      }

      if (!var2) {
         CommandManager.logError("Seems like you don't have any auto-configs for servers");
      }

      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
      return true;
   }
}
