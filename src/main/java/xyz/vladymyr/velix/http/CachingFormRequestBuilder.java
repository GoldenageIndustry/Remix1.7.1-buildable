package xyz.vladymyr.velix.http;

import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class CachingFormRequestBuilder extends AbstractFormRequestBuilder {
   private HttpRequestDescriptor requestDescriptor;
   private String cachedFormBody;

   @Override
   public String getMethodName() {
      return this.requestDescriptor.getMethodName();
   }

   @Override
   public String buildFormBody() throws Exception {
      if (this.cachedFormBody != null) {
         return this.cachedFormBody;
      }

      String var1 = this.requestDescriptor.buildFormBody();
      this.cachedFormBody = var1;
      return var1;
   }

   @Override
   public int getBodyLength() {
      if (this.cachedFormBody != null) {
         return this.cachedFormBody.length();
      }

      try {
         this.cachedFormBody = this.buildFormBody();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      return this.cachedFormBody.length();
   }

   CachingFormRequestBuilder(HttpRequestDescriptor aeN) {
      this.requestDescriptor = aeN;
   }

   @Override
   public ManagedMap<String, String> getBodySupplier() {
      return this.requestDescriptor instanceof AbstractFormRequestBuilder
         ? ((AbstractFormRequestBuilder)this.requestDescriptor).getBodySupplier()
         : ManagedCollectionFactory.createManagedMap();
   }

   @Override
   public UrlResourceLocator applyToUrl(UrlResourceLocator aez) throws Exception {
      return this.requestDescriptor instanceof AbstractFormRequestBuilder ? ((AbstractFormRequestBuilder)this.requestDescriptor).applyToUrl(aez) : aez;
   }

   @Override
   public HttpMimeType2 getBodyContent() {
      return this.requestDescriptor.getBodyContent();
   }
}
