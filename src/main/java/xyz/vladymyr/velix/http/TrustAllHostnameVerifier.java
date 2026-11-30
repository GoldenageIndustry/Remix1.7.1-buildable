package xyz.vladymyr.velix.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import xyz.vladymyr.velix.util.MarkerHolder;

final class TrustAllHostnameVerifier implements HostnameVerifier {
   @Override
   public boolean verify(String string, SSLSession sSLSession) {
      return true;
   }

   TrustAllHostnameVerifier(MarkerHolder afb) {
      this();
   }

   private TrustAllHostnameVerifier() {
   }
}
