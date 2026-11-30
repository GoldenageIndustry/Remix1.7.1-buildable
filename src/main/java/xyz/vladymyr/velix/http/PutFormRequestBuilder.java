package xyz.vladymyr.velix.http;

import java.util.Map.Entry;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class PutFormRequestBuilder extends AbstractFormRequestBuilder {
   private static String[] DEFAULT_USER_AGENT_PARTS;
   private static final ManagedMap<String, String> defaultHeaders = ManagedCollectionFactory.createManagedMap();

   @Override
   public String buildFormBody() throws Exception {
      if (this.formParameters.get().isEmpty()) {
         return "";
      }

      StringBuilder var2 = new StringBuilder();

      for (Entry var4 : this.formParameters.get().entrySet()) {
         var2.append((String)var4.getKey()).append("=").append((String)var4.getValue()).append("&");
      }

      var2.substring(0, var2.lastIndexOf("&"));
      return var2.toString();
   }

   @Override
   public int getBodyLength() {
      try {
         return this.buildFormBody().length();
      } catch (Exception var2) {
         var2.printStackTrace();
         return -1;
      }
   }

   @Override
   public UrlResourceLocator applyToUrl(UrlResourceLocator aez) throws Exception {
      getUserAgentParts();
      String var3 = aez.toString();
      if (!var3.endsWith("?")) {
         var3 = var3.concat("?");
      }

      var3 = var3.concat(this.buildFormBody());
      return new UrlResourceLocator(var3);
   }

   @Override
   public ManagedMap<String, String> getBodySupplier() {
      return defaultHeaders;
   }

   @Override
   public String getMethodName() {
      return HttpMethod.PUT.getMethodName();
   }

   public static String[] getUserAgentParts() {
      return DEFAULT_USER_AGENT_PARTS;
   }

   public static void setUserAgentParts(String[] arr) {
      DEFAULT_USER_AGENT_PARTS = arr;
   }

   @Override
   public HttpMimeType2 getBodyContent() {
      return HttpMimeType2.AVI;
   }

   static {
      setUserAgentParts(new String[1]);
      defaultHeaders.put("User-Agent", "Mozilla/5.0 (Windows NT 6.1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/41.0.2228.0 Safari/537.36");
   }
}
