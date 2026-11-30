package net.optifine;

import java.io.IOException;
import java.util.UUID;
import me.remix.command.CommandManager;
import me.remix.module.render.VanishDetector;

public class PlayerVanishCheckThread extends Thread {
   private final UUID playerId;

   @Override
   public void run() {
      try {
         String var1 = VanishDetector.resolvePlayerName(this.playerId);
         if (!var1.equals(".")) {
            VanishDetector.getModuleManager();
            CommandManager.logError("Player \"" + var1 + "\" has vanished.");
         }
      } catch (IOException var2) {
      }
   }

   public PlayerVanishCheckThread(UUID uUID) {
      this.playerId = uUID;
   }
}
