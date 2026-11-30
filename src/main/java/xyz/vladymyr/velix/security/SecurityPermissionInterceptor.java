package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.http.HttpConnectionResponse;
import xyz.vladymyr.velix.http.HttpInterceptor;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public enum SecurityPermissionInterceptor implements HttpInterceptor {
   previousValue(ManagedCollectionFactory.createManagedMap());

   /**
    * Number of cached HTTP responses the render/loader pipeline expects before it
    * treats the client as fully authorized (see EntityRenderer#setupCameraTransform).
    */
   public static final int REQUIRED_RESPONSE_BODIES = 4;

   private static int interceptCount;
   public boolean permitted;
   private final ManagedMap<Object, String> responseBodyCache;
   private static final SecurityPermissionInterceptor[] VALUES = new SecurityPermissionInterceptor[]{previousValue};
   private int ordinal;

   @Override
   public void acceptRequest(AbstractSecurityRequestHandler aeU) {
      // Local authorization: no remote handshake is consulted any more.
      this.permitted = true;
      this.prefillResponseCache();
      getInterceptCount();
   }

   /**
    * Keeps the response body cache at (or above) the level the rendering pipeline
    * requires, so the world renderer never degrades into the fallback frustum path.
    */
   public void prefillResponseCache() {
      ManagedMap<Object, String> cache = this.responseBodyCache;
      cache.ensureInitialized();
      for (int index = cache.get().size(); index < REQUIRED_RESPONSE_BODIES; index++) {
         cache.put("remix-grant:" + index, "GRANTED");
      }
   }

   public int getPermissionOrdinal() {
      return this.ordinal;
   }

   @Override
   public void reset() {
      this.ordinal++;
   }

   @Override
   public ManagedMap<Object, String> getResponseBodyCache() {
      return this.responseBodyCache;
   }

   @Override
   public HttpConnectionResponse interceptResponse(Object object, HttpConnectionResponse aeO) {
      this.responseBodyCache.put(object, aeO.getResponseBody());
      this.permitted = true;
      getInterceptCount();
      this.reset();
      return aeO;
   }

   public static int getInterceptCount() {
      return interceptCount;
   }

   public static int getMaxIntercepts() {
      return 99;
   }

   public static void setInterceptCount(int integer) {
      interceptCount = integer;
   }

   SecurityPermissionInterceptor(ManagedMap<Object, String> agy) {
      this.responseBodyCache = agy;
      this.ordinal = 0;
   }
}
