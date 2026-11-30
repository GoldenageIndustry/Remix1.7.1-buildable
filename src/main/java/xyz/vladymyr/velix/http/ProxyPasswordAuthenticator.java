package xyz.vladymyr.velix.http;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import me.remix.alt.ProxyConnectionInfo;

public class ProxyPasswordAuthenticator extends Authenticator {
   final String username;
   final String password;
   final ProxyConnectionInfo proxyConnectionInfo;

   public ProxyPasswordAuthenticator(ProxyConnectionInfo bt, String string2, String string3) {
      this.proxyConnectionInfo = bt;
      this.username = string2;
      this.password = string3;
   }

   @Override
   public PasswordAuthentication getPasswordAuthentication() {
      return new PasswordAuthentication(this.username, this.password.toCharArray());
   }
}
