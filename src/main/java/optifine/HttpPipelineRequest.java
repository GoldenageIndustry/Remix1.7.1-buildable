package optifine;

import optifine.HttpListener;
import optifine.HttpRequest;

public class HttpPipelineRequest {
   private HttpRequest httpRequest = null;
   private HttpListener httpListener = null;
   private boolean closed = false;

   public HttpPipelineRequest(HttpRequest httprequest, HttpListener httplistener) {
      this.httpRequest = httprequest;
      this.httpListener = httplistener;
   }

   public HttpRequest getHttpRequest() {
      return this.httpRequest;
   }

   public HttpListener getHttpListener() {
      return this.httpListener;
   }

   public boolean isClosed() {
      return this.closed;
   }

   public void setClosed(boolean flag) {
      this.closed = flag;
   }
}
