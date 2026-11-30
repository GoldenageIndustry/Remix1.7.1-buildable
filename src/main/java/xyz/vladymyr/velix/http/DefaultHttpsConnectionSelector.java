package xyz.vladymyr.velix.http;

import java.io.IOException;

public final class DefaultHttpsConnectionSelector implements HttpsConnectionSelector {
   @Override
   public UrlConnectionOutput createHttpsConnection(UrlResourceLocator aez, TrustAllSslContextFactory afa) throws IOException {
      return aez.openConnectionOutput();
   }
}
