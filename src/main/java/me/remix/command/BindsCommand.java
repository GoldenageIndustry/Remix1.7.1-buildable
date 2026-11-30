package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import org.lwjgl.input.Keyboard;

public final class BindsCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "binds";
   }

   public BindsCommand() {
      super("Binds", new String[]{"Binds"});
      this.addSubcommand(Command.create(1, BindsCommand::listBinds));
   }

   private static Boolean listBinds(String[] arr) {
      TargetCommand.isTargetOnly();
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "|          Binds          |");
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");

      for (ToggleableModule var3 : ModuleManager.MODULES) {
         CommandManager.logError(var3.getName() + " - " + Keyboard.getKeyName(var3.getKeyCode()));
      }

      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
      return true;
   }
}
