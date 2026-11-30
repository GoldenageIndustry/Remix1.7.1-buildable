package xyz.vladymyr.velix.http;

import java.util.Map.Entry;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class HeadFormRequestBuilder extends AbstractFormRequestBuilder {
   private static final ManagedMap<String, String> defaultHeaders = ManagedCollectionFactory.createManagedMap();

   @Override
   public String getMethodName() {
      return HttpMethod.HEAD.getMethodName();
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
   public HttpMimeType2 getBodyContent() {
      return HttpMimeType2.AVI;
   }

   @Override
   public ManagedMap<String, String> getBodySupplier() {
      PutFormRequestBuilder.getUserAgentParts();
      defaultHeaders.clear();
      defaultHeaders.put("User-Agent", "Mozilla/5.0 (Windows NT 6.1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/41.0.2228.0 Safari/537.36");
      defaultHeaders.put("Content-Type", this.getBodyContent().getMimeType());
      defaultHeaders.put("Content-Length", String.valueOf(this.getBodyLength()));
      return defaultHeaders;
   }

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
   public UrlResourceLocator applyToUrl(UrlResourceLocator aez) throws Exception {
      return aez;
   }
}
