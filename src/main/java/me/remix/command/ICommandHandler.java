package me.remix.command;

import xyz.vladymyr.velix.util.collection.ManagedList;

public interface ICommandHandler {
   String[] splitArguments(String var1);

   IMinecraftCommand executeCommand(String var1);

   ManagedList<IMinecraftCommand> getCommands();
}
