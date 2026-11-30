package xyz.vladymyr.velix.http;

import java.net.URLEncoder;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public abstract class AbstractFormRequestBuilder implements HttpRequestDescriptor {
   protected final ManagedMap<String, String> formParameters = ManagedCollectionFactory.createManagedMap();
   private static String charset;

   @Override
   public ManagedMap<String, String> getFormParameters() {
      return this.formParameters;
   }

   public static String getCharset() {
      return charset;
   }

   public abstract ManagedMap<String, String> getBodySupplier();

   public abstract UrlResourceLocator applyToUrl(UrlResourceLocator var1) throws Exception;

   @Override
   public HttpRequestDescriptor removeParameter(String string) throws Exception {
      getCharset();
      String var3 = URLEncoder.encode(string, UTF_8_NAME).trim();
      this.formParameters.remove(var3);
      return this;
   }

   public static void setCharset(String string) {
      charset = string;
   }

   @Override
   public HttpRequestDescriptor addParameter(String string1, String string2) throws Exception {
      getCharset();
      String var4 = URLEncoder.encode(string1, UTF_8_NAME).trim();
      String var5 = URLEncoder.encode(string2, UTF_8_NAME).trim();
      this.formParameters.put(var4, var5);
      return this;
   }
}
