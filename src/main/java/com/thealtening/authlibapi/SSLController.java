package com.thealtening.authlibapi;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

public final class SSLController {
   private static final TrustManager[] a = new TrustManager[]{new TrustAllTrustManager()};
   private final SSLSocketFactory c;
   private static final HostnameVerifier b = new CustomHostVerifier();
   private final SSLSocketFactory d;
   private final HostnameVerifier e;

   private void a(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier) {
      HttpsURLConnection.setDefaultSSLSocketFactory(sSLSocketFactory);
      HttpsURLConnection.setDefaultHostnameVerifier(hostnameVerifier);
   }

   public void a() {
      this.a(this.d, this.e);
   }

   public void b() {
      this.a(this.c, b);
   }

   public SSLController() {
      SSLContext var2 = null;

      try {
         var2 = SSLContext.getInstance("SSL");
         var2.init(null, a, new SecureRandom());
      } catch (NoSuchAlgorithmException | KeyManagementException var4) {
         var4.printStackTrace();
      }

      this.c = var2.getSocketFactory();
      this.d = HttpsURLConnection.getDefaultSSLSocketFactory();
      this.e = HttpsURLConnection.getDefaultHostnameVerifier();
   }
}
