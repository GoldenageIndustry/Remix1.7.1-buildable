package optifine;

import java.util.LinkedHashMap;
import java.util.Map;

public class HttpResponse {
   private int status = 0;
   private String statusLine = null;
   private Map<String, String> headers = new LinkedHashMap();
   private byte[] body = null;

   public HttpResponse(int i, String s, Map map, byte[] abyte) {
      this.status = i;
      this.statusLine = s;
      this.headers = map;
      this.body = abyte;
   }

   public int getStatus() {
      return this.status;
   }

   public String getStatusLine() {
      return this.statusLine;
   }

   public Map getHeaders() {
      return this.headers;
   }

   public String getHeader(String s) {
      return (String)this.headers.get(s);
   }

   public byte[] getBody() {
      return this.body;
   }
}
