package me.remix.util;

import java.io.IOException;
import java.net.URL;
import java.util.Scanner;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.util.Session;

public final class SessionUtils {
   private static String VERSION = "1.3.3.7";
   private static String empty = "";
   private static boolean il = true;
   private static boolean b = false;

   public static void init(String string) {
      VERSION = string;
   }

   public static void noop(String string) {
      empty = string;
   }

   public static String getOnlineUuid(String string) throws IOException {
      URL var1 = new URL("https://api.mojang.com/users/profiles/minecraft/" + string);
      Scanner var2 = new Scanner(var1.openStream());
      String var3 = var2.nextLine();
      var2.close();
      return var3.split("\"")[3];
   }

   public static String getEmpty() {
      return VERSION;
   }

   public static String getVersion() {
      return empty;
   }

   public static String getOfflineUuid(String string) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + string).getBytes()).toString().replace("-", "");
   }

   public static void handleHandshake(C00Handshake ps) {
      if (ps.getRequestedState() == EnumConnectionState.LOGIN) {
      }
   }

   public static void setSession(Session vy) {
      Minecraft var1 = Minecraft.getMinecraft();
      var1.session = vy;
   }

   public static String resolveUuid(String string) {
      try {
         return getOnlineUuid(string);
      } catch (IOException var2) {
         return getOfflineUuid(string);
      }
   }
}
