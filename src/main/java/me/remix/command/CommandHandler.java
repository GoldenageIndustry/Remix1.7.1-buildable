package me.remix.command;

import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public class CommandHandler implements ICommandHandler {
   protected final ManagedList<IMinecraftCommand> commands = ManagedCollectionFactory.createManagedList();
   private static boolean initialized;

   @Override
   public IMinecraftCommand executeCommand(String string) {
      checkInitialized();

      for (IMinecraftCommand var4 : this.getCommands().getList()) {
         String[] var5 = var4.getArgs();
         int var6 = var5.length;
         int var7 = 0;
         if (var7 < var6) {
            String var8 = var5[var7];
            if (var8.equalsIgnoreCase(string)) {
               return var4;
            }

            var7++;
         }
      }

      return null;
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   @Override
   public String[] splitArguments(String string) {
      isInitialized();

      for (IMinecraftCommand var4 : this.getCommands().getList()) {
         String[] var5 = var4.getArgs();
         int var6 = var5.length;
         int var7 = 0;
         if (var7 < var6) {
            String var8 = var5[var7];
            if (var8.equalsIgnoreCase(string)) {
               return var4.getArgs();
            }

            var7++;
         }
      }

      return null;
   }

   @Override
   public ManagedList<IMinecraftCommand> getCommands() {
      return this.commands;
   }

   public static boolean checkInitialized() {
      return initialized;
   }

   public static boolean isInitialized() {
      return true;
   }

   static {
      setInitialized(true);
   }
}
