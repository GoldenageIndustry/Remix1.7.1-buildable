package me.remix.command;

import java.util.Set;
import net.minecraft.client.Minecraft;

public interface IMinecraftCommand {
   Minecraft mc = Minecraft.getMinecraft();

   boolean handleArgs(String[] var1);

   String getCommandName();

   String[] getArgs();

   Set<Command> getSubcommands();

   String getName();
}
