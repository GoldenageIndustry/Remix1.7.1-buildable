package xyz.vladymyr.velix.http;

import xyz.vladymyr.velix.auth.rule.HttpExceptionResultRule;
import xyz.vladymyr.velix.util.collection.IndexedExceptionClassCollection;
import xyz.vladymyr.velix.util.function.ResultSupplier;

public final class HttpExceptionIndexedCollection extends IndexedExceptionClassCollection<HttpException> {
   @Override
   public Class<? extends ResultSupplier> getElementType() {
      return HttpExceptionResultRule.class;
   }

   public HttpExceptionIndexedCollection() {
      super(1, new int[0], new Class[]{HttpProtocolException.class, HttpRequestException.class, HttpTimeoutException.class, HttpResponseException.class});
   }
}
