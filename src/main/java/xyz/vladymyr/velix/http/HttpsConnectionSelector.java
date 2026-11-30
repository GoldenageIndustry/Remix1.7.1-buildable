package xyz.vladymyr.velix.http;

import java.io.IOException;

public interface HttpsConnectionSelector {
   String HTTPS_SCHEME = "https";
   int DEFAULT_HTTPS_PORT = 443;

   UrlConnectionOutput createHttpsConnection(UrlResourceLocator var1, TrustAllSslContextFactory var2) throws IOException;

   default boolean isHttpsUrl(UrlResourceLocator aez) {
      return aez.getPort() == 443 || aez.getProtocol().trim().equalsIgnoreCase("https");
   }
}
