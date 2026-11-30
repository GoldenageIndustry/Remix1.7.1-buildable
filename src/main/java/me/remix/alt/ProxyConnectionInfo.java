package me.remix.alt;

import java.net.Authenticator;
import xyz.vladymyr.velix.http.ProxyPasswordAuthenticator;
import xyz.vladymyr.velix.http.ProxyType;

public class ProxyConnectionInfo {
   private String username;
   private String port;
   private String host;
   private String password;
   private ProxyType proxyType;

   public String getUsername() {
      return this.password;
   }

   public ProxyConnectionInfo(String string1, String string2, ProxyType cOm7) {
      this.host = string1;
      ProxyType.isInitialized();
      this.port = string2;
      this.proxyType = cOm7;
   }

   public String getHost() {
      return this.username;
   }

   public ProxyType getProxyType() {
      return this.proxyType;
   }

   public String getPassword() {
      return this.host;
   }

   public ProxyConnectionInfo(String string1, String string2, String string3, String string4, ProxyType cOm7) {
      this.host = string1;
      ProxyType.isInitialized();
      this.port = string2;
      this.username = string3;
      this.password = string4;
      Authenticator.setDefault(new ProxyPasswordAuthenticator(this, string3, string4));
      this.proxyType = cOm7;
   }

   public String getPort() {
      return this.port;
   }
}
