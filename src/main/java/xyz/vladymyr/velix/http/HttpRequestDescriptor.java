package xyz.vladymyr.velix.http;

import java.nio.charset.StandardCharsets;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public interface HttpRequestDescriptor {
   String KEY_VALUE_SEPARATOR = "=";
   String QUERY_PREFIX = "?";
   String UTF_8_NAME = StandardCharsets.UTF_8.name();
   String AMPERSAND = "&";

   String getMethodName();

   HttpMimeType2 getBodyContent();

   ManagedMap<String, String> getFormParameters();

   HttpRequestDescriptor removeParameter(String var1) throws Exception;

   int getBodyLength();

   HttpRequestDescriptor addParameter(String var1, String var2) throws Exception;

   String buildFormBody() throws Exception;

   default CachingFormRequestBuilder toRequestBuilder() {
      return new CachingFormRequestBuilder(this);
   }

   default CachingFormRequestBuilder createRequestBuilder(HttpRequestDescriptor aeN) {
      return new CachingFormRequestBuilder(aeN);
   }
}
