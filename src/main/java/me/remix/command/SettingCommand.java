package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ClientModule;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import org.apache.commons.lang3.math.NumberUtils;
import xyz.vladymyr.velix.util.function.StringSupplier;

public final class SettingCommand extends AbstractCommand {
   private static final Map<String, Boolean> BOOLEAN_VALUES = new HashMap<>();
   private final String onLabel = "" + ChatFormatting.BOLD + ChatFormatting.GREEN + "On";
   private final String offLabel = "" + ChatFormatting.BOLD + ChatFormatting.RED + "Off";

   @Override
   public String getCommandName() {
      return "<module> <setting> <value>";
   }

   @Override
   public String[] getArgs() {
      TargetCommand.hasTargets();
      ArrayList var2 = new ArrayList();

      for (ClientModule var4 : ModuleManager.MODULES) {
         if (!var4.getSettings().isEmpty()) {
            var2.add(var4.getName());
         }
      }

      return (String[])var2.toArray(new String[0]);
   }

   @Override
   public boolean handleArgs(String[] arr) {
      if (arr.length < 3) {
         return false;
      }

      String var3 = arr[1];
      String var4 = arr[2];
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ToggleableModule var5 = RemixClientBootstrap.moduleManager.getModuleByName(arr[0]);
      if (var5 == null) {
         CommandManager.logError("Couldn't find any module called \"" + arr[1] + "\"");
         return false;
      }

      var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      Setting var6 = RemixClientBootstrap.settingManager.findRegisteredSetting(var5, var3);
      if (var6 == null) {
         CommandManager.logError(String.format("The setting '%s' does not exist!", var3));
         return true;
      }

      if (var6.isBoolean()) {
         if (BOOLEAN_VALUES.containsKey(var4)) {
            boolean var14 = BOOLEAN_VALUES.get(var4);
            var6.setDebugFlag(var14);
            CommandManager.logError(var5.getName() + "'s setting " + var6.getName() + " set to: " + (var14 ? this.onLabel : this.offLabel));
            return true;
         } else {
            CommandManager.logError("For a boolean use either of these keywords: on, off, true, false, 1, 0");
            return true;
         }
      } else if (!var6.isSelection()) {
         if (var6.isNumber()) {
            if (NumberUtils.isNumber(var4)) {
               double var13 = Double.parseDouble(var4);
               var6.setNumberValue(var13);
               return true;
            } else {
               CommandManager.logError("Seems like the provided value is not a number");
               return true;
            }
         } else {
            return false;
         }
      } else {
         Object var7 = var6.getModeByName(var4);
         if (var7 != null) {
            var6.setValue(var7);
            StringBuilder var15 = new StringBuilder(var5.getName()).append("'s setting ").append(var6.getName());
            if (var7 instanceof StringSupplier) {
               var15.append(" was set to: ").append(((StringSupplier)var7).getDisplayName());
            } else {
               var15.append(" was changed");
            }

            CommandManager.logError(var15.toString());
            return true;
         } else {
            StringBuilder var8 = new StringBuilder();

            for (StringSupplier var12 : var6.getModeConstants()) {
               var8.append(var12.getDisplayName()).append(" ");
            }

            CommandManager.logError("The only available are: " + var8.toString());
            return true;
         }
      }
   }

   public SettingCommand() {
      super("setting", new String[0]);
   }

   static {
      BOOLEAN_VALUES.put("On", true);
      BOOLEAN_VALUES.put("Off", false);
      BOOLEAN_VALUES.put("on", true);
      BOOLEAN_VALUES.put("off", false);
      BOOLEAN_VALUES.put("True", true);
      BOOLEAN_VALUES.put("False", false);
      BOOLEAN_VALUES.put("false", true);
      BOOLEAN_VALUES.put("true", false);
      BOOLEAN_VALUES.put("1", true);
      BOOLEAN_VALUES.put("0", false);
   }
}
