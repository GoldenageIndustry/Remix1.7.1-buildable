package xyz.vladymyr.velix.http;

import xyz.vladymyr.velix.security.AbstractSecurityRequestHandler;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public interface HttpInterceptor {
   void reset();

   HttpConnectionResponse interceptResponse(Object var1, HttpConnectionResponse var2);

   ManagedMap<Object, String> getResponseBodyCache();

   void acceptRequest(AbstractSecurityRequestHandler var1);
}
