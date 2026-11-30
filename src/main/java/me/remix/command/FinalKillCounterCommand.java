package me.remix.command;

import java.util.Map.Entry;
import java.util.stream.Collectors;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.world.MegaWallsChatModule;
import me.remix.util.chat.ChatBypassProcessor;
import net.minecraft.util.EnumChatFormatting;

public class FinalKillCounterCommand extends AbstractCommand {
   private final MegaWallsChatModule moduleManager;

   private static String formatYellowEntry(Entry entry) {
      return (String)entry.getKey() + " (" + entry.getValue() + ")";
   }

   private Boolean showPlayers(String[] arr) {
      ChatBypassProcessor var2 = this.moduleManager.chatBypassProcessor;
      if (var2 == null) {
         CommandManager.logError("Something went wrong!");
         return true;
      } else {
         String var3 = "\n";
         var3 = var3
            + EnumChatFormatting.RED
            + "RED"
            + EnumChatFormatting.WHITE
            + ": "
            + var2.getReplacementTable(0).entrySet().stream().map(FinalKillCounterCommand::formatRedEntry).collect(Collectors.joining(", "))
            + "\n";
         var3 = var3
            + EnumChatFormatting.GREEN
            + "GREEN"
            + EnumChatFormatting.WHITE
            + ": "
            + var2.getReplacementTable(1).entrySet().stream().map(FinalKillCounterCommand::formatEntry).collect(Collectors.joining(", "))
            + "\n";
         var3 = var3
            + EnumChatFormatting.YELLOW
            + "YELLOW"
            + EnumChatFormatting.WHITE
            + ": "
            + var2.getReplacementTable(2).entrySet().stream().map(FinalKillCounterCommand::formatYellowEntry).collect(Collectors.joining(", "))
            + "\n";
         var3 = var3
            + EnumChatFormatting.BLUE
            + "BLUE"
            + EnumChatFormatting.WHITE
            + ": "
            + var2.getReplacementTable(3).entrySet().stream().map(FinalKillCounterCommand::formatBlueEntry).collect(Collectors.joining(", "));
         CommandManager.logError(var3);
         return true;
      }
   }

   @Override
   public String getCommandName() {
      return "fks <players>";
   }

   private static String formatEntry(Entry entry) {
      return entry.getKey() + " (" + entry.getValue() + ")";
   }

   private static String formatBlueEntry(Entry entry) {
      return entry.getKey() + " (" + entry.getValue() + ")";
   }

   public FinalKillCounterCommand() {
      super("FinalKillCounter", new String[]{"fks"});
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.moduleManager = RemixClientBootstrap.moduleManager.megaWallsChat;
      this.registerSubcommand("players", new String[]{"players"}, this::showPlayers);
      this.addSubcommand(Command.create(0, this::showModes));
   }

   private static String formatRedEntry(Entry entry) {
      return entry.getKey() + " (" + entry.getValue() + ")";
   }

   private Boolean showModes(String[] arr) {
      ChatBypassProcessor var2 = this.moduleManager.chatBypassProcessor;
      if (var2 == null) {
         CommandManager.logError("Something went wrong!");
         return true;
      } else {
         String var3 = "\n";
         var3 = var3 + EnumChatFormatting.RED + "RED" + EnumChatFormatting.WHITE + ": " + var2.normalizeMode(0) + "\n";
         var3 = var3 + EnumChatFormatting.GREEN + "GREEN" + EnumChatFormatting.WHITE + ": " + var2.normalizeMode(1) + "\n";
         var3 = var3 + EnumChatFormatting.YELLOW + "YELLOW" + EnumChatFormatting.WHITE + ": " + var2.normalizeMode(2) + "\n";
         var3 = var3 + EnumChatFormatting.BLUE + "BLUE" + EnumChatFormatting.WHITE + ": " + var2.normalizeMode(3);
         CommandManager.logError(var3);
         return true;
      }
   }
}
