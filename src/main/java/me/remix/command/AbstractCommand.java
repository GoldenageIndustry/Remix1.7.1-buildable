package me.remix.command;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

public abstract class AbstractCommand implements IMinecraftCommand {
   private Set<Command> subcommands = Collections.emptySet();
   private final String name;
   private final String[] aliases;

   public AbstractCommand(String string, String[] arr) {
      this.name = string;
      this.aliases = arr;
   }

   @Override
   public String[] getArgs() {
      return this.aliases;
   }

   public void registerSubcommand(String string, int integer, String[] arr, Function<String[], Boolean> function) {
      this.addSubcommand(new ArgedSimpleCommand(string, integer, arr, function));
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public Set<Command> getSubcommands() {
      return this.subcommands;
   }

   public static int getRequiredArgumentCount() {
      return 32;
   }

   public void registerSubcommand(String string, String[] arr, Function<String[], Boolean> function) {
      this.addSubcommand(new SimpleCommand(string, arr, function));
   }

   @Override
   public boolean handleArgs(String[] arr) {
      getRequiredArgumentCount();
      Set var3 = this.subcommands;
      if (!var3.isEmpty()) {
         int var4 = arr.length;
         boolean var5 = false;

         while (true) {
            for (Command var7 : this.subcommands) {
               if (var5) {
                  if (var7 instanceof ArgedSimpleCommand) {
                     ArgedSimpleCommand var13 = (ArgedSimpleCommand)var7;
                     if (var13.getRequiredArgCount() <= var4) {
                        return var7.handleArgs(arr);
                     }
                  }
               } else {
                  if (var4 < 2) {
                     break;
                  }

                  String[] var8 = var7.getAliases();

                  for (String var12 : var8) {
                     if (var12.equalsIgnoreCase(arr[1])) {
                        return var7.handleArgs(arr);
                     }
                  }
               }
            }

            if (var5) {
               break;
            }

            var5 = true;
         }
      }

      return false;
   }

   public void addSubcommand(Command lPt6) {
      if (this.subcommands.isEmpty()) {
         this.subcommands = new HashSet<>();
      }

      this.subcommands.add(lPt6);
   }
}
