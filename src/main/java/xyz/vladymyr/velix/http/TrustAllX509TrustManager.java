package xyz.vladymyr.velix.http;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import xyz.vladymyr.velix.util.MarkerHolder;

final class TrustAllX509TrustManager implements X509TrustManager {
   TrustAllX509TrustManager(MarkerHolder afb) {
      this();
   }

   @Override
   public void checkServerTrusted(X509Certificate[] arr, String string) {
   }

   @Override
   public void checkClientTrusted(X509Certificate[] arr, String string) {
   }

   @Override
   public X509Certificate[] getAcceptedIssuers() {
      return null;
   }

   private TrustAllX509TrustManager() {
   }
}
