package xyz.vladymyr.velix.http;

import java.io.IOException;
import javax.net.ssl.HttpsURLConnection;

public final class TrustAllHttpsConnectionSelector implements HttpsConnectionSelector {
   @Override
   public UrlConnectionOutput createHttpsConnection(UrlResourceLocator aez, TrustAllSslContextFactory afa) throws IOException {
      if (afa.isTrustAllCertificates()) {
         HttpsURLConnection var4 = aez.openConnectionOutput().getHttpsConnection();
         var4.setSSLSocketFactory(afa.getSslContext().getSocketFactory());
         var4.setHostnameVerifier(afa.getHostnameVerifier());
         return new UrlConnectionOutput(var4);
      } else {
         return new DefaultHttpsConnectionSelector().createHttpsConnection(aez, afa);
      }
   }
}
