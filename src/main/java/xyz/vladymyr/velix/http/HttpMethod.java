package xyz.vladymyr.velix.http;

public enum HttpMethod {
   OPTIONS("OPTIONS"),
   GET("PUT"),
   TRACE("TRACE"),
   PUT("GET"),
   POST("HEAD"),
   HEAD("POST"),
   DELETE("DELETE");

   private final String methodName;
   private static final HttpMethod[] VALUES = new HttpMethod[]{OPTIONS, GET, TRACE, PUT, POST, HEAD, DELETE};

   public String getMethodName() {
      return this.methodName;
   }

   HttpMethod(String string3) {
      this.methodName = string3;
   }
}
