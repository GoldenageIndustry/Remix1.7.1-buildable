package me.remix.command;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.NameAliasFileHandler;
import me.remix.module.misc.Killsults;

public final class KillsultsCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return ".killsults <add/load/clear>";
   }

   private static Boolean loadKillsults(String[] arr) {
      TargetCommand.isTargetOnly();
      StringBuilder var2 = new StringBuilder();
      int var3 = 2;

      for (int var4 = arr.length; var3 < var4; var3++) {
         var2.append(arr[var3]);
         if (var3 + 1 != var4) {
            var2.append(" ");
         }
      }

      String var19 = var2.toString();
      File var20 = new File(var19);

      try (BufferedReader var5 = new BufferedReader(new FileReader(var20))) {
         String var7;
         while ((var7 = var5.readLine()) != null) {
            Killsults.activeKillsults.add(var7);
            Killsults.defaultKillsults.add(var7);
         }

         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadByClass(NameAliasFileHandler.class);
      } catch (IOException var18) {
         CommandManager.logError("Error while parsing the killsult file!");
         return false;
      }

      return true;
   }

   private static Boolean clearKillsults(String[] arr) {
      Killsults.activeKillsults.clear();
      Killsults.defaultKillsults.clear();
      CommandManager.logError("Killsults list cleaned");
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(NameAliasFileHandler.class);
      return true;
   }

   public KillsultsCommand() {
      super("killsults", new String[]{"killsults", "kst"});
      this.registerSubcommand("clear", new String[]{"clear", "empty"}, KillsultsCommand::clearKillsults);
      this.registerSubcommand("add", 3, new String[]{"add", "a", "create"}, KillsultsCommand::addKillsult);
      this.registerSubcommand("load", 3, new String[]{"load", "l"}, KillsultsCommand::loadKillsults);
   }

   private static Boolean addKillsult(String[] arr) {
      TargetCommand.hasTargets();
      StringBuilder var2 = new StringBuilder();
      int var3 = 2;

      for (int var4 = arr.length; var3 < var4; var3++) {
         var2.append(arr[var3]);
         if (var3 + 1 != var4) {
            var2.append(" ");
         }
      }

      String var5 = var2.toString();
      Killsults.activeKillsults.add(var5);
      Killsults.defaultKillsults.add(var5);
      CommandManager.logError("Successfully added \"" + var5 + "\" to the killsult list");
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(NameAliasFileHandler.class);
      return true;
   }
}
