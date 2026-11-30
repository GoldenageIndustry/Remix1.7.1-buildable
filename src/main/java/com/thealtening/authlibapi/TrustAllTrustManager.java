package com.thealtening.authlibapi;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public class TrustAllTrustManager implements X509TrustManager {
   @Override
   public X509Certificate[] getAcceptedIssuers() {
      return null;
   }

   @Override
   public void checkServerTrusted(X509Certificate[] arr, String string) {
   }

   @Override
   public void checkClientTrusted(X509Certificate[] arr, String string) {
   }
}
