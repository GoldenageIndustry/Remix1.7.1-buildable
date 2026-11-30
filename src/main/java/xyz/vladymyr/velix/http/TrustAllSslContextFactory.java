package xyz.vladymyr.velix.http;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

public final class TrustAllSslContextFactory {
   private boolean trustAllCertificates;
   private final SSLContext sslContext;
   private final HostnameVerifier hostnameVerifier;
   private final TrustManager[] trustManagers;
   private static int DEFAULT_TIMEOUT_MILLIS;
   private final HttpsConnectionSelector connectionFactory;

   public TrustManager[] getTrustManagers() {
      return this.trustManagers;
   }

   public void setTrustAllCertificates(boolean boolean1) {
      this.trustAllCertificates = boolean1;
   }

   public TrustAllSslContextFactory(boolean boolean1, HttpsConnectionSelector aeA) throws NoSuchAlgorithmException, KeyManagementException {
      this.setTrustAllCertificates(boolean1);
      this.hostnameVerifier = new TrustAllHostnameVerifier(null);
      this.trustManagers = new TrustManager[]{new TrustAllX509TrustManager(null)};
      this.sslContext = SSLContext.getInstance("SSL");
      this.connectionFactory = aeA;
      this.sslContext.init(null, this.trustManagers, new SecureRandom());
   }

   public HttpsConnectionSelector getConnectionFactory() {
      return this.connectionFactory;
   }

   public TrustAllSslContextFactory(HttpsConnectionSelector aeA) throws NoSuchAlgorithmException, KeyManagementException {
      this(true, aeA);
   }

   public static void setTimeout(int integer) {
      DEFAULT_TIMEOUT_MILLIS = integer;
   }

   public HostnameVerifier getHostnameVerifier() {
      return this.hostnameVerifier;
   }

   public SSLContext getSslContext() {
      return this.sslContext;
   }

   public static int getTimeout() {
      return DEFAULT_TIMEOUT_MILLIS;
   }

   public static int getDefaultTimeout() {
      return 0;
   }

   public boolean isTrustAllCertificates() {
      return this.trustAllCertificates;
   }

   static {
      setTimeout(120);
   }
}
