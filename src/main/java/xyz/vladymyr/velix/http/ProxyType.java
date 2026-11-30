package xyz.vladymyr.velix.http;

public enum ProxyType {
   enumSelf4("Socks4"),
   enumSelf3("Socks5"),
   enumSelf5("HTTP"),
   enumSelf2("Nord VPN"),
   enumSelf1("Auth");

   private String displayName;
   private static final ProxyType[] VALUES = new ProxyType[]{enumSelf4, enumSelf3, enumSelf5, enumSelf2, enumSelf1};
   private static boolean initialized;

   public static boolean isSupported() {
      return true;
   }

   ProxyType(String string3) {
      this.displayName = string3;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public static boolean isInitialized() {
      return initialized;
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   static {
      setInitialized(false);
   }
}
