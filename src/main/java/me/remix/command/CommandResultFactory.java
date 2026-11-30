package me.remix.command;

import java.util.function.Function;
import xyz.vladymyr.velix.util.Logger;

public interface CommandResultFactory {
   ICommandHandler getCommandResult();

   Logger getCommandHandler();

   Function<String, String> getFunction();

   CommandResult create(String var1);
}
