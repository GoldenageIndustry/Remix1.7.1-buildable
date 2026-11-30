package me.remix.command;

import java.util.function.Function;
import net.minecraft.entity.Entity;

public class SimpleCommand implements Command {
   private static Entity[] COMMANDS;
   private final String name;
   private final String[] aliases;
   private final Function<String[], Boolean> executor;

   @Override
   public boolean handleArgs(String[] arr) {
      return this.executor.apply(arr);
   }

   @Override
   public String getName() {
      return this.name;
   }

   public SimpleCommand(String string, String[] arr, Function<String[], Boolean> function) {
      getCommands();
      this.name = string;
      this.aliases = arr;
      this.executor = function;
   }

   public static void setCommands(Entity[] arr) {
      COMMANDS = arr;
   }

   @Override
   public String[] getAliases() {
      return this.aliases;
   }

   public static Entity[] getCommands() {
      return COMMANDS;
   }
}
