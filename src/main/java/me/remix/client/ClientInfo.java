package me.remix.client;

public final class ClientInfo {
   private static String[] AUTHORS = new String[]{"Vladymyr96"};
   private static String VERSION = "1.2.0";

   public static String getVersion() {
      return "1.2.0";
   }

   public static String[] getAuthors() {
      return AUTHORS;
   }

   private ClientInfo() {
   }
}
