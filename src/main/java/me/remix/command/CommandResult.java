package me.remix.command;

import net.minecraft.entity.Entity;

public final class CommandResult {
   public static CommandResult INVALID_MESSAGE = new CommandResult("Invalid Message", false);
   public static CommandResult EXECUTED_CORRECTLY = new CommandResult("Executed Corretly", true);
   private static Entity[] VALUES;
   private final boolean success;
   private final String message;

   public static void values(Entity[] arr) {
      VALUES = arr;
   }

   public static Entity[] values() {
      return VALUES;
   }

   public boolean isSuccess() {
      return this.success;
   }

   private CommandResult(String string, boolean boolean2) {
      this.message = string;
      this.success = boolean2;
   }

   public String getMessage() {
      return this.message;
   }

   public CommandResult(String string) {
      this(string, true);
   }

   static {
      values(new Entity[1]);
   }
}
