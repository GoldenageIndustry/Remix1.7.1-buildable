package me.remix.command;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.util.network.PortScanner;
import net.minecraft.client.multiplayer.ServerAddress;
import org.apache.commons.lang3.math.NumberUtils;

public final class PortScanCommand extends AbstractCommand {
   @Override
   public boolean handleArgs(String[] arr) {
      if (arr.length != 5) {
         return false;
      }

      boolean var3 = true;

      for (int var4 = 2; var4 <= arr.length; var4++) {
         if (!NumberUtils.isNumber(arr[var4 - 1])) {
            var3 = false;
         }
      }

      if (!mc.getNetHandler().getNetworkManager().isLocalChannel()) {
         if (var3) {
            CommandManager.logError("Starting to scan ports, please be patient!");
            int var8 = Integer.parseInt(arr[1]);
            int var5 = Integer.parseInt(arr[2]);
            int var6 = Integer.parseInt(arr[3]);
            int var7 = Integer.parseInt(arr[4]);
            new Thread(() -> scanPortRange(var8, var5, var6, var7)).start();
         }
      } else {
         CommandManager.logError("Your in Singleplayer, this feature is for Multiplayer");
      }

      return var3;
   }

   public PortScanCommand() {
      super("Portscan", new String[]{"portscan", "ps"});
   }

   @Override
   public String getCommandName() {
      return "portscan <start port> <end port> <timeout> <threads>";
   }

   private static void scanPortRange(int integer1, int integer2, int integer3, int integer4) {
      ServerAddress var4 = ServerAddress.func_78860_a(mc.getCurrentServerData().serverIP);
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.portScanner.scanPortRange(var4.getIP(), integer1, integer2, integer3, integer4);
      CommandManager.logError(String.format("Found %s open port(s) on %s. %s", PortScanner.openPorts.size(), var4.getIP(), PortScanner.openPorts));
   }
}
