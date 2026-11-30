package me.remix.alt;

public class ProxyServerEntry {
   private int port;
   public String address = "";
   public boolean enabled;
   public String name = "";
   private static boolean initialized;
   public String prefix;

   public static boolean isInitialized() {
      return true;
   }

   public String getAddress() {
      return this.address;
   }

   public String getName() {
      return this.name;
   }

   public ProxyServerEntry(String string1, String string2) {
      this.enabled = true;
      this.prefix = "_";
      this.port = 25565;
      this.address = string1;
      this.name = string2;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public static boolean f() {
      return initialized;
   }

   public int getPort() {
      return this.port;
   }

   public ProxyServerEntry(String string1, String string2, boolean boolean3, String string4, int integer) {
      this.enabled = true;
      this.prefix = "_";
      this.port = 25565;
      this.address = string1;
      this.name = string2;
      this.enabled = boolean3;
      this.prefix = string4;
      this.port = integer;
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public String getPrefix() {
      return this.prefix;
   }

   static {
      setInitialized(true);
   }
}
