package optifine;

import java.net.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;

public class HttpRequest {
   private String host = null;
   private int port = 0;
   private Proxy proxy = Proxy.NO_PROXY;
   private String method = null;
   private String file = null;
   private String http = null;
   private Map<String, String> headers = new LinkedHashMap();
   private byte[] body = null;
   private int redirects = 0;
   public static final String METHOD_GET = "GET";
   public static final String METHOD_HEAD = "HEAD";
   public static final String METHOD_POST = "POST";
   public static final String HTTP_1_0 = "HTTP/1.0";
   public static final String HTTP_1_1 = "HTTP/1.1";

   public HttpRequest(String s, int i, Proxy proxyx, String s1, String s2, String s3, Map<String, String> map, byte[] abyte) {
      this.host = s;
      this.port = i;
      this.proxy = proxyx;
      this.method = s1;
      this.file = s2;
      this.http = s3;
      this.headers = map;
      this.body = abyte;
   }

   public String getHost() {
      return this.host;
   }

   public int getPort() {
      return this.port;
   }

   public String getMethod() {
      return this.method;
   }

   public String getFile() {
      return this.file;
   }

   public String getHttp() {
      return this.http;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }

   public byte[] getBody() {
      return this.body;
   }

   public int getRedirects() {
      return this.redirects;
   }

   public void setRedirects(int i) {
      this.redirects = i;
   }

   public Proxy getProxy() {
      return this.proxy;
   }
}
