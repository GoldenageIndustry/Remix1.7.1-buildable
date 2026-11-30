package net.minecraft.command;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandNotFoundException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public class CommandHelp extends CommandBase {
   public String getCommandName() {
      return "help";
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public String getCommandUsage(ICommandSender sender) {
      return "commands.help.usage";
   }

   public List<String> getCommandAliases() {
      return Arrays.<String>asList(new String[]{"?"});
   }

   public void processCommand(ICommandSender sender, String[] args) throws CommandException {
      List list = this.getSortedPossibleCommands(sender);
      boolean flag = true;
      int i = (list.size() - 1) / 7;
      int j = 0;

      try {
         j = args.length == 0?0:parseInt(args[0], 1, i + 1) - 1;
      } catch (NumberInvalidException numberinvalidexception) {
         Map map = this.getCommands();
         ICommand icommand = (ICommand)map.get(args[0]);
         if(icommand != null) {
            throw new WrongUsageException(icommand.getCommandUsage(sender), new Object[0]);
         }

         if(MathHelper.parseIntWithDefault(args[0], -1) != -1) {
            throw numberinvalidexception;
         }

         throw new CommandNotFoundException();
      }

      int k = Math.min((j + 1) * 7, list.size());
      ChatComponentTranslation chatcomponenttranslation1 = new ChatComponentTranslation("commands.help.header", new Object[]{Integer.valueOf(j + 1), Integer.valueOf(i + 1)});
      chatcomponenttranslation1.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
      sender.addChatMessage(chatcomponenttranslation1);

      for(int l = j * 7; l < k; ++l) {
         ICommand icommand1 = (ICommand)list.get(l);
         ChatComponentTranslation chatcomponenttranslation = new ChatComponentTranslation(icommand1.getCommandUsage(sender), new Object[0]);
         chatcomponenttranslation.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/" + icommand1.getCommandName() + " "));
         sender.addChatMessage(chatcomponenttranslation);
      }

      if(j == 0 && sender instanceof EntityPlayer) {
         ChatComponentTranslation chatcomponenttranslation2 = new ChatComponentTranslation("commands.help.footer", new Object[0]);
         chatcomponenttranslation2.getChatStyle().setColor(EnumChatFormatting.GREEN);
         sender.addChatMessage(chatcomponenttranslation2);
      }

   }

   protected List<ICommand> getSortedPossibleCommands(ICommandSender p_71534_1_) {
      List list = MinecraftServer.getServer().getCommandManager().getPossibleCommands(p_71534_1_);
      Collections.sort(list);
      return list;
   }

   protected Map<String, ICommand> getCommands() {
      return MinecraftServer.getServer().getCommandManager().getCommands();
   }

   public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
      if(args.length == 1) {
         Set set = this.getCommands().keySet();
         return getListOfStringsMatchingLastWord(args, (String[])set.toArray(new String[set.size()]));
      } else {
         return null;
      }
   }
}
