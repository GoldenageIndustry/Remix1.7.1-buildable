package me.remix.command;

import java.util.function.Function;

public interface Command {
   String[] getAliases();

   String getName();

   static Command create(Function<String[], Boolean> function) {
      return new SimpleCommand(null, new String[0], function);
   }

   boolean handleArgs(String[] var1);

   static Command create(int integer, Function<String[], Boolean> function) {
      return new ArgedSimpleCommand(null, integer, new String[0], function);
   }
}
