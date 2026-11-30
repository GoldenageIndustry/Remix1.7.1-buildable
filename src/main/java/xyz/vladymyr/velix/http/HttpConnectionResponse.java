package xyz.vladymyr.velix.http;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.List;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class HttpConnectionResponse {
   private final int statusCode;
   private final ManagedMap<String, List<String>> headerFields;
   private static String[] redactHeaderNames;
   private final String responseBody;

   public String getResponseBody() {
      return this.responseBody;
   }

   public int getStatusCode() {
      return this.statusCode;
   }

   public ManagedMap<String, List<String>> getHeaderFields() {
      return this.headerFields;
   }

   public static String[] getRedactHeaderNames() {
      return redactHeaderNames;
   }

   public static HttpConnectionResponse fromHttpConnection(HttpURLConnection httpURLConnection, ConnectionResponseReader aeP, boolean boolean3) throws IOException {
      getRedactHeaderNames();
      String var4 = readConnectionBody(httpURLConnection, aeP, boolean3);
      int var5 = httpURLConnection.getResponseCode();
      httpURLConnection.disconnect();
      return new HttpConnectionResponse(var5, var4 == null ? "" : var4, ManagedCollectionFactory.wrapManagedMap(httpURLConnection.getHeaderFields()));
   }

   private static String readConnectionBody(URLConnection uRLConnection, ConnectionResponseReader aeP, boolean boolean3) throws IOException {
      return aeP.readResponse(uRLConnection, boolean3);
   }

   private HttpConnectionResponse(int integer, String string, ManagedMap<String, List<String>> agy) {
      this.statusCode = integer;
      this.responseBody = string;
      this.headerFields = agy;
   }

   public static void setRedactHeaderNames(String[] arr) {
      redactHeaderNames = arr;
   }
}
