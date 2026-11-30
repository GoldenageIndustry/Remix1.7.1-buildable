package me.remix.command;

import java.util.function.Function;

public final class ArgedSimpleCommand extends SimpleCommand {
   private final int requiredArgCount;

   public ArgedSimpleCommand(String string, int integer, String[] arr, Function<String[], Boolean> function) {
      super(string, arr, function);
      SimpleCommand.getCommands();
      this.requiredArgCount = integer;
   }

   public int getRequiredArgCount() {
      return this.requiredArgCount;
   }

   @Override
   public boolean handleArgs(String[] arr) {
      return arr.length < this.requiredArgCount ? false : super.handleArgs(arr);
   }
}
