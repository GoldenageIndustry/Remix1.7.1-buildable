package me.remix.util;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public final class HypixelDetector {
   private static Map<String, Boolean> serverCache = new HashMap<>();
   private static InetAddress localhostAddress;
   private static List<String> ignoredLocalAddresses = new ArrayList<>();
   private static Minecraft minecraft = Minecraft.getMinecraft();
   private static String NET_TLD = "net";
   private static List<String> hypixelAddresses = new ArrayList<>();
   private static String HYPIXEL_HOST = "hypixel.net";
   private static String HYPIXEL_DOMAIN = "hypixel";

   public static boolean isHypixelServer() {
      if (minecraft.isSingleplayer()) {
         return false;
      }

      if (minecraft.isIntegratedServerRunning()) {
         return false;
      }

      ServerData var0 = minecraft.getCurrentServerData();
      if (var0 == null) {
         return false;
      }

      String var1 = var0.serverIP.toLowerCase();
      if (serverCache.containsKey(var1) && !serverCache.get(var1)) {
         return false;
      }

      if (!var1.isEmpty()
         && var1.contains("hypixel")
         && (localhostAddress == null || !var1.contains(localhostAddress.getHostName()) && !var1.contains(localhostAddress.getHostAddress()))) {
         String var2 = ":";
         int var3 = var1.length();
         if (var1.contains(":") && Character.isDigit(var1.charAt(var3 - 1))) {
            int var4 = var1.lastIndexOf(":") + 1;
            String var5 = var1.substring(var4);

            int var6;
            try {
               var6 = Integer.parseInt(var5);
            } catch (Exception var9) {
               var6 = -1;
            }

            if (var6 >= 0 && var6 <= 65535) {
               var1 = var1.substring(0, var4 - 1);
            }
         }

         String var10 = ".";
         if (var1.contains(".")) {
            int var11 = var1.lastIndexOf(".") + 1;
            String var12 = var1.substring(var11);
            if (!var12.equalsIgnoreCase("net")) {
               serverCache.put(var1, false);
               return false;
            } else {
               String var7 = var1.substring(0, var11 - 1);
               boolean var8 = var1.equalsIgnoreCase("hypixel.net") && !ignoredLocalAddresses.contains(var1)
                  || var7.endsWith(".hypixel") && !ignoredLocalAddresses.contains(var1)
                  || hypixelAddresses.contains(var7) && !ignoredLocalAddresses.contains(var1);
               serverCache.put(var1, var8);
               return var8;
            }
         } else {
            serverCache.put(var1, false);
            return false;
         }
      } else {
         serverCache.put(var1, false);
         return false;
      }
   }

   public static void registerHypixelAddress(InetAddress inetAddress) {
      String var1 = inetAddress.getHostAddress();
      if ((localhostAddress == null || !var1.contains(localhostAddress.getHostAddress())) && !var1.contains("localhost") && !var1.contains("127.0.0.1")) {
         if (!hypixelAddresses.contains(var1)) {
            hypixelAddresses.add(var1);
         }
      } else {
         ignoredLocalAddresses.add(var1);
      }
   }

   static {
      try {
         localhostAddress = InetAddress.getLocalHost();
      } catch (UnknownHostException var6) {
      }

      try {
         registerHypixelAddress(InetAddress.getByName("hypixel.net"));
      } catch (UnknownHostException var5) {
      }

      try {
         InetAddress[] var7 = InetAddress.getAllByName("hypixel.net");

         for (InetAddress var11 : var7) {
            registerHypixelAddress(var11);
         }
      } catch (UnknownHostException var71) {
      }
   }
}
