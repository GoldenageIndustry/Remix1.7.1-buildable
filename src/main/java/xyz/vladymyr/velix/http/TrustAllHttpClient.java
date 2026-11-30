package xyz.vladymyr.velix.http;

import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map.Entry;
import xyz.vladymyr.velix.scripting.ScriptEngineProvider;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class TrustAllHttpClient {
   public static String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 6.1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/41.0.2228.0 Safari/537.36";
   private final TrustAllSslContextFactory sslContextFactory;

   public TrustAllHttpClient(TrustAllSslContextFactory afa) {
      this.sslContextFactory = afa;
   }

   public HttpConnectionResponse execute(String string, FormRequestSnapshot aeE) throws Exception {
      return this.execute((UrlResourceLocator)ScriptEngineProvider.INSTANCE.getInvoker().invokeFunction("tUrl", string), aeE, true);
   }

   public TrustAllHttpClient() throws KeyManagementException, NoSuchAlgorithmException {
      this(new TrustAllSslContextFactory(new TrustAllHttpsConnectionSelector()));
   }

   public HttpConnectionResponse execute(UrlResourceLocator aez, FormRequestSnapshot aeE, boolean boolean3) throws Exception {
      AbstractFormRequestBuilder var5 = aeE.getRequestBuilder();
      String var6 = var5.buildFormBody();
      TrustAllSslContextFactory.getDefaultTimeout();
      aez = var5.applyToUrl(aez);
      UrlConnectionOutput var7 = this.sslContextFactory.getConnectionFactory().createHttpsConnection(aez, this.sslContextFactory);
      String var8 = var5.getMethodName();
      if (var8.equals(HttpMethod.HEAD.getMethodName())) {
         var7.setDoOutput(true);
      }

      HttpURLConnection var9 = var7.getHttpConnection();
      int var10 = aeE.getFieldCount();
      int var11 = aeE.getEntityCount();
      if (var11 >= 0) {
         var9.setReadTimeout(var11);
      }

      if (var10 >= 0) {
         var9.setConnectTimeout(var10);
      }

      var9.setRequestMethod(var8);
      this.applyHeaders(var9, var5.getBodySupplier());
      this.applyHeaders(var9, aeE.getFormFields());
      if (var7.isDoOutput()) {
         try (DataOutputStream var12 = new DataOutputStream(var7.getOutputStream())) {
            var12.writeBytes(var6);
            var12.flush();
         }
      }

      return HttpConnectionResponse.fromHttpConnection(var9, new StringConnectionResponseReader(new HttpConnectionStreamFactory()), boolean3);
   }

   private void applyHeaders(URLConnection uRLConnection, ManagedMap<String, String> agy) {
      TrustAllSslContextFactory.getTimeout();

      for (Object _obj_166 : agy.get().entrySet()) {
         Entry var5 = (Entry)_obj_166;
         uRLConnection.addRequestProperty((String)var5.getKey(), (String)var5.getValue());
      }
   }

   public HttpConnectionResponse execute(UrlResourceLocator aez, FormRequestSnapshot aeE) throws Exception {
      return this.execute(aez, aeE, true);
   }

   public HttpConnectionResponse execute(URI uRI, FormRequestSnapshot aeE) throws Exception {
      return this.execute(new UrlResourceLocator(uRI), aeE, true);
   }
}
