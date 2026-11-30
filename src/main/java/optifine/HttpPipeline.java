package optifine;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import optifine.Config;
import optifine.HttpListener;
import optifine.HttpPipelineConnection;
import optifine.HttpPipelineRequest;
import optifine.HttpRequest;
import optifine.HttpResponse;

public class HttpPipeline {
   private static Map mapConnections = new HashMap();
   public static final String HEADER_USER_AGENT = "User-Agent";
   public static final String HEADER_HOST = "Host";
   public static final String HEADER_ACCEPT = "Accept";
   public static final String HEADER_LOCATION = "Location";
   public static final String HEADER_KEEP_ALIVE = "Keep-Alive";
   public static final String HEADER_CONNECTION = "Connection";
   public static final String HEADER_VALUE_KEEP_ALIVE = "keep-alive";
   public static final String HEADER_TRANSFER_ENCODING = "Transfer-Encoding";
   public static final String HEADER_VALUE_CHUNKED = "chunked";

   public static void addRequest(String s, HttpListener httplistener) throws IOException {
      addRequest(s, httplistener, Proxy.NO_PROXY);
   }

   public static void addRequest(String s, HttpListener httplistener, Proxy proxy) throws IOException {
      HttpRequest httprequest = makeRequest(s, proxy);
      HttpPipelineRequest httppipelinerequest = new HttpPipelineRequest(httprequest, httplistener);
      addRequest(httppipelinerequest);
   }

   public static HttpRequest makeRequest(String s, Proxy proxy) throws IOException {
      URL url = new URL(s);
      if(!url.getProtocol().equals("http")) {
         throw new IOException("Only protocol http is supported: " + url);
      } else {
         String s1 = url.getFile();
         String s2 = url.getHost();
         int i = url.getPort();
         if(i <= 0) {
            i = 80;
         }

         String s3 = "GET";
         String s4 = "HTTP/1.1";
         LinkedHashMap linkedhashmap = new LinkedHashMap();
         linkedhashmap.put("User-Agent", "Java/" + System.getProperty("java.version"));
         linkedhashmap.put("Host", s2);
         linkedhashmap.put("Accept", "text/html, image/gif, image/png");
         linkedhashmap.put("Connection", "keep-alive");
         byte[] abyte = new byte[0];
         HttpRequest httprequest = new HttpRequest(s2, i, proxy, s3, s1, s4, linkedhashmap, abyte);
         return httprequest;
      }
   }

   public static void addRequest(HttpPipelineRequest httppipelinerequest) {
      HttpRequest httprequest = httppipelinerequest.getHttpRequest();

      for(HttpPipelineConnection httppipelineconnection = getConnection(httprequest.getHost(), httprequest.getPort(), httprequest.getProxy()); !httppipelineconnection.addRequest(httppipelinerequest); httppipelineconnection = getConnection(httprequest.getHost(), httprequest.getPort(), httprequest.getProxy())) {
         removeConnection(httprequest.getHost(), httprequest.getPort(), httprequest.getProxy(), httppipelineconnection);
      }

   }

   private static synchronized HttpPipelineConnection getConnection(String s, int i, Proxy proxy) {
      String s1 = makeConnectionKey(s, i, proxy);
      HttpPipelineConnection httppipelineconnection = (HttpPipelineConnection)mapConnections.get(s1);
      if(httppipelineconnection == null) {
         httppipelineconnection = new HttpPipelineConnection(s, i, proxy);
         mapConnections.put(s1, httppipelineconnection);
      }

      return httppipelineconnection;
   }

   private static synchronized void removeConnection(String s, int i, Proxy proxy, HttpPipelineConnection httppipelineconnection) {
      String s1 = makeConnectionKey(s, i, proxy);
      HttpPipelineConnection httppipelineconnection1 = (HttpPipelineConnection)mapConnections.get(s1);
      if(httppipelineconnection1 == httppipelineconnection) {
         mapConnections.remove(s1);
      }

   }

   private static String makeConnectionKey(String s, int i, Proxy proxy) {
      String s1 = s + ":" + i + "-" + proxy;
      return s1;
   }

   public static byte[] get(String s) throws IOException {
      return get(s, Proxy.NO_PROXY);
   }

   public static byte[] get(String s, Proxy proxy) throws IOException {
      if(s.startsWith("file:")) {
         URL url = new URL(s);
         InputStream inputstream = url.openStream();
         byte[] abyte = Config.readAll(inputstream);
         return abyte;
      } else {
         HttpRequest httprequest = makeRequest(s, proxy);
         HttpResponse httpresponse = executeRequest(httprequest);
         if(httpresponse.getStatus() / 100 != 2) {
            throw new IOException("HTTP response: " + httpresponse.getStatus());
         } else {
            return httpresponse.getBody();
         }
      }
   }

   public static HttpResponse executeRequest(HttpRequest httprequest) throws IOException {
      final HashMap hashmap = new HashMap();
      String s = "Response";
      String s1 = "Exception";
      HttpListener httplistener = new HttpListener() {
         public void finished(HttpRequest var1, HttpResponse httpresponse1) {
            synchronized(hashmap) {
               hashmap.put("Response", httpresponse1);
               hashmap.notifyAll();
            }
         }

         public void failed(HttpRequest var1, Exception exception1) {
            synchronized(hashmap) {
               hashmap.put("Exception", exception1);
               hashmap.notifyAll();
            }
         }
      };
      synchronized(hashmap) {
         HttpPipelineRequest httppipelinerequest = new HttpPipelineRequest(httprequest, httplistener);
         addRequest(httppipelinerequest);

         try {
            hashmap.wait();
         } catch (InterruptedException var10) {
            throw new InterruptedIOException("Interrupted");
         }

         Exception exception = (Exception)hashmap.get("Exception");
         if(exception != null) {
            if(exception instanceof IOException) {
               throw (IOException)exception;
            } else if(exception instanceof RuntimeException) {
               throw (RuntimeException)exception;
            } else {
               throw new RuntimeException(exception.getMessage(), exception);
            }
         } else {
            HttpResponse httpresponse = (HttpResponse)hashmap.get("Response");
            if(httpresponse == null) {
               throw new IOException("Response is null");
            } else {
               return httpresponse;
            }
         }
      }
   }

   public static boolean hasActiveRequests() {
      for(HttpPipelineConnection httppipelineconnection : (Iterable<HttpPipelineConnection>)(Iterable<?>)mapConnections.values()) {
         if(httppipelineconnection.hasActiveRequests()) {
            return true;
         }
      }

      return false;
   }
}
