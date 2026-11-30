package me.remix.util.network;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import me.remix.command.AbstractCommand;
import me.remix.command.CommandManager;

public final class PortScanner {
   private static boolean scanning;
   private static ExecutorService scanExecutor;
   private static int endPort;
   public static List<Integer> openPorts = new ArrayList<>();
   private static int scannedPortCount;

   public void scanPortRange(String string, int integer2, int integer3, int integer4, int integer5) {
      if (!openPorts.isEmpty()) {
         openPorts.clear();
      }

      scanning = true;
      scanExecutor = Executors.newFixedThreadPool(integer5);
      this.executePortScan(string, integer2, integer3, integer4);
      endPort = integer3;
   }

   private void executePortScan(String string, int integer2, int integer3, int integer4) {
      String var6 = string;
      String var7 = var6.split(":")[0];
      ArrayList var8 = new ArrayList();
      AbstractCommand.getRequiredArgumentCount();

      for (int var9 = integer2; var9 <= integer3; var9++) {
         var8.add(this.submitPortProbe(scanExecutor, var7, var9, integer4));
         scannedPortCount++;
      }

      scanExecutor.shutdown();
      int var14 = 0;

      for (Object _obj_46 : var8) {
         Future var11 = (Future)_obj_46;

         try {
            scanning = true;
            if ((Boolean)var11.get()) {
               var14++;
            }
         } catch (InterruptedException | ExecutionException var13) {
            scanning = false;
            var13.printStackTrace();
         }
      }

      System.out.println("There are " + var14 + " open ports on host " + var7 + " (probed with a timeout of " + integer4 + "ms)");
   }

   private Future<Boolean> submitPortProbe(ExecutorService executorService, String string, int integer3, int integer4) {
      return executorService.submit(() -> probePort(string, integer3, integer4));
   }

   private PortScanner() {
   }

   private void cancelScan() {
      scanning = false;
      scanExecutor.shutdownNow();
   }

   private String getScanProgress() {
      return String.format("Scanned ports: " + scannedPortCount + "/%s!", endPort);
   }

   private static Boolean probePort(String string, int integer2, int integer3) throws Exception {
      try {
         Socket var3 = new Socket();
         var3.connect(new InetSocketAddress(string, integer2), integer3);
         var3.close();
         openPorts.add(integer2);
         CommandManager.logError("Open port found: " + integer2);
         return true;
      } catch (Exception var4) {
         return false;
      }
   }
}
