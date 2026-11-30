package me.remix.command;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public final class TargetCommand extends AbstractCommand {
   private static boolean enabled;
   private static final List<String> targetNames = new ArrayList<>();

   @Override
   public String getCommandName() {
      return "targets <add/remove/list/clear> <name>";
   }

   public static boolean isTarget(Entity gL) {
      if (gL instanceof EntityPlayer && !targetNames.isEmpty() && mc.thePlayer != gL) {
         int var2 = 0;

         for (int var3 = targetNames.size(); var2 < var3; var2++) {
            String var4 = targetNames.get(var2);
            if (var4.equalsIgnoreCase(gL.getName())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean hasTargets() {
      return enabled;
   }

   public static boolean isTargetOnly() {
      return false;
   }

   @Override
   public boolean handleArgs(String[] arr) {
      if (arr.length == 2) {
         String var3 = arr[1];
         if (var3.equalsIgnoreCase("clear")) {
            if (!targetNames.isEmpty()) {
               targetNames.clear();
               CommandManager.logError("Successfully cleared the target list");
            } else {
               CommandManager.logError("Target list was already empty");
            }

            return true;
         }

         if (var3.equalsIgnoreCase("list")) {
            if (!targetNames.isEmpty()) {
               StringBuilder var4 = new StringBuilder();
               int var5 = 0;

               for (int var6 = targetNames.size(); var5 < var6; var5++) {
                  var4.append(targetNames.get(var5)).append(", ");
               }

               String var9 = var4.substring(0, var4.length() - 2);
               if (targetNames.size() != 1) {
                  CommandManager.logError(String.format("There are currently %s targets (%s)", targetNames.size(), var9));
               } else {
                  CommandManager.logError(String.format("Currently %s is only the only target (%s)", targetNames.get(0), var9));
               }
            } else {
               CommandManager.logError("There are currently no targets");
            }

            return true;
         }
      } else if (arr.length == 3) {
         String var7 = arr[1];
         String var8 = arr[2];
         if (var7.equalsIgnoreCase("add")) {
            if (!targetNames.contains(var8)) {
               targetNames.add(var8);
               CommandManager.logError("Successfully added \"" + var8 + "\" as target");
            } else {
               CommandManager.logError("\"" + var8 + "\" is already in the target list!");
            }

            return true;
         }

         if (var7.equalsIgnoreCase("remove")) {
            for (int var10 = targetNames.size() - 1; var10 >= 0; var10--) {
               String var11 = targetNames.get(var10);
               if (var11.equalsIgnoreCase(var8)) {
                  targetNames.remove(var10);
                  CommandManager.logError("Successfully removed \"" + var8 + "\" from targets!");
                  return true;
               }
            }

            CommandManager.logError("No player found with the name \"" + var8 + "\"!");
            return true;
         }
      }

      return false;
   }

   public TargetCommand() {
      super("Targets", new String[]{"targets"});
   }

   public static void setEnabled(boolean boolean1) {
      enabled = boolean1;
   }

   static {
      setEnabled(true);
   }
}
