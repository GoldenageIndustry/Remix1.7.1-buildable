package optifine;

import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import optifine.Config;
import optifine.HttpListener;
import optifine.HttpPipeline;
import optifine.HttpPipelineReceiver;
import optifine.HttpPipelineRequest;
import optifine.HttpPipelineSender;
import optifine.HttpRequest;
import optifine.HttpResponse;

public class HttpPipelineConnection {
   private String host;
   private int port;
   private Proxy proxy;
   private List<HttpPipelineRequest> listRequests;
   private List<HttpPipelineRequest> listRequestsSend;
   private Socket socket;
   private InputStream inputStream;
   private OutputStream outputStream;
   private HttpPipelineSender httpPipelineSender;
   private HttpPipelineReceiver httpPipelineReceiver;
   private int countRequests;
   private boolean responseReceived;
   private long keepaliveTimeoutMs;
   private int keepaliveMaxCount;
   private long timeLastActivityMs;
   private boolean terminated;
   private static final String LF = "\n";
   public static final int TIMEOUT_CONNECT_MS = 5000;
   public static final int TIMEOUT_READ_MS = 5000;
   private static final Pattern patternFullUrl = Pattern.compile("^[a-zA-Z]+://.*");

   public HttpPipelineConnection(String s, int i) {
      this(s, i, Proxy.NO_PROXY);
   }

   public HttpPipelineConnection(String s, int i, Proxy proxyx) {
      this.host = null;
      this.port = 0;
      this.proxy = Proxy.NO_PROXY;
      this.listRequests = new LinkedList();
      this.listRequestsSend = new LinkedList();
      this.socket = null;
      this.inputStream = null;
      this.outputStream = null;
      this.httpPipelineSender = null;
      this.httpPipelineReceiver = null;
      this.countRequests = 0;
      this.responseReceived = false;
      this.keepaliveTimeoutMs = 5000L;
      this.keepaliveMaxCount = 1000;
      this.timeLastActivityMs = System.currentTimeMillis();
      this.terminated = false;
      this.host = s;
      this.port = i;
      this.proxy = proxyx;
      this.httpPipelineSender = new HttpPipelineSender(this);
      this.httpPipelineSender.start();
      this.httpPipelineReceiver = new HttpPipelineReceiver(this);
      this.httpPipelineReceiver.start();
   }

   public synchronized boolean addRequest(HttpPipelineRequest httppipelinerequest) {
      if(this.isClosed()) {
         return false;
      } else {
         this.addRequest(httppipelinerequest, this.listRequests);
         this.addRequest(httppipelinerequest, this.listRequestsSend);
         ++this.countRequests;
         return true;
      }
   }

   private void addRequest(HttpPipelineRequest httppipelinerequest, List<HttpPipelineRequest> list) {
      list.add(httppipelinerequest);
      this.notifyAll();
   }

   public synchronized void setSocket(Socket socketx) throws IOException {
      if(!this.terminated) {
         if(this.socket != null) {
            throw new IllegalArgumentException("Already connected");
         } else {
            this.socket = socketx;
            this.socket.setTcpNoDelay(true);
            this.inputStream = this.socket.getInputStream();
            this.outputStream = new BufferedOutputStream(this.socket.getOutputStream());
            this.onActivity();
            this.notifyAll();
         }
      }
   }

   public synchronized OutputStream getOutputStream() throws IOException, InterruptedException {
      while(this.outputStream == null) {
         this.checkTimeout();
         this.wait(1000L);
      }

      return this.outputStream;
   }

   public synchronized InputStream getInputStream() throws IOException, InterruptedException {
      while(this.inputStream == null) {
         this.checkTimeout();
         this.wait(1000L);
      }

      return this.inputStream;
   }

   public synchronized HttpPipelineRequest getNextRequestSend() throws InterruptedException, IOException {
      if(this.listRequestsSend.size() <= 0 && this.outputStream != null) {
         this.outputStream.flush();
      }

      return this.getNextRequest(this.listRequestsSend, true);
   }

   public synchronized HttpPipelineRequest getNextRequestReceive() throws InterruptedException {
      return this.getNextRequest(this.listRequests, false);
   }

   private HttpPipelineRequest getNextRequest(List<HttpPipelineRequest> list, boolean flag) throws InterruptedException {
      while(list.size() <= 0) {
         this.checkTimeout();
         this.wait(1000L);
      }

      this.onActivity();
      if(flag) {
         return (HttpPipelineRequest)list.remove(0);
      } else {
         return (HttpPipelineRequest)list.get(0);
      }
   }

   private void checkTimeout() {
      if(this.socket != null) {
         long i = this.keepaliveTimeoutMs;
         if(this.listRequests.size() > 0) {
            i = 5000L;
         }

         long j = System.currentTimeMillis();
         if(j > this.timeLastActivityMs + i) {
            this.terminate(new InterruptedException("Timeout " + i));
         }

      }
   }

   private void onActivity() {
      this.timeLastActivityMs = System.currentTimeMillis();
   }

   public synchronized void onRequestSent(HttpPipelineRequest var1) {
      if(!this.terminated) {
         this.onActivity();
      }
   }

   public synchronized void onResponseReceived(HttpPipelineRequest httppipelinerequest, HttpResponse httpresponse) {
      if(!this.terminated) {
         this.responseReceived = true;
         this.onActivity();
         if(this.listRequests.size() > 0 && this.listRequests.get(0) == httppipelinerequest) {
            this.listRequests.remove(0);
            httppipelinerequest.setClosed(true);
            String s = httpresponse.getHeader("Location");
            if(httpresponse.getStatus() / 100 == 3 && s != null && httppipelinerequest.getHttpRequest().getRedirects() < 5) {
               try {
                  s = this.normalizeUrl(s, httppipelinerequest.getHttpRequest());
                  HttpRequest httprequest = HttpPipeline.makeRequest(s, httppipelinerequest.getHttpRequest().getProxy());
                  httprequest.setRedirects(httppipelinerequest.getHttpRequest().getRedirects() + 1);
                  HttpPipelineRequest httppipelinerequest1 = new HttpPipelineRequest(httprequest, httppipelinerequest.getHttpListener());
                  HttpPipeline.addRequest(httppipelinerequest1);
               } catch (IOException ioexception) {
                  httppipelinerequest.getHttpListener().failed(httppipelinerequest.getHttpRequest(), ioexception);
               }
            } else {
               HttpListener httplistener = httppipelinerequest.getHttpListener();
               httplistener.finished(httppipelinerequest.getHttpRequest(), httpresponse);
            }

            this.checkResponseHeader(httpresponse);
         } else {
            throw new IllegalArgumentException("Response out of order: " + httppipelinerequest);
         }
      }
   }

   private String normalizeUrl(String s, HttpRequest httprequest) {
      if(patternFullUrl.matcher(s).matches()) {
         return s;
      } else if(s.startsWith("//")) {
         return "http:" + s;
      } else {
         String s1 = httprequest.getHost();
         if(httprequest.getPort() != 80) {
            s1 = s1 + ":" + httprequest.getPort();
         }

         if(s.startsWith("/")) {
            return "http://" + s1 + s;
         } else {
            String s2 = httprequest.getFile();
            int i = s2.lastIndexOf("/");
            return i >= 0?"http://" + s1 + s2.substring(0, i + 1) + s:"http://" + s1 + "/" + s;
         }
      }
   }

   private void checkResponseHeader(HttpResponse httpresponse) {
      String s = httpresponse.getHeader("Connection");
      if(s != null && !s.toLowerCase().equals("keep-alive")) {
         this.terminate(new EOFException("Connection not keep-alive"));
      }

      String s1 = httpresponse.getHeader("Keep-Alive");
      if(s1 != null) {
         String[] astring = Config.tokenize(s1, ",;");

         for(int i = 0; i < astring.length; ++i) {
            String s2 = astring[i];
            String[] astring1 = this.split(s2, '=');
            if(astring1.length >= 2) {
               if(astring1[0].equals("timeout")) {
                  int j = Config.parseInt(astring1[1], -1);
                  if(j > 0) {
                     this.keepaliveTimeoutMs = (long)(j * 1000);
                  }
               }

               if(astring1[0].equals("max")) {
                  int k = Config.parseInt(astring1[1], -1);
                  if(k > 0) {
                     this.keepaliveMaxCount = k;
                  }
               }
            }
         }
      }

   }

   private String[] split(String s, char c0) {
      int i = s.indexOf(c0);
      if(i < 0) {
         return new String[]{s};
      } else {
         String s1 = s.substring(0, i);
         String s2 = s.substring(i + 1);
         return new String[]{s1, s2};
      }
   }

   public synchronized void onExceptionSend(HttpPipelineRequest var1, Exception exception) {
      this.terminate(exception);
   }

   public synchronized void onExceptionReceive(HttpPipelineRequest var1, Exception exception) {
      this.terminate(exception);
   }

   private synchronized void terminate(Exception exception) {
      if(!this.terminated) {
         this.terminated = true;
         this.terminateRequests(exception);
         if(this.httpPipelineSender != null) {
            this.httpPipelineSender.interrupt();
         }

         if(this.httpPipelineReceiver != null) {
            this.httpPipelineReceiver.interrupt();
         }

         try {
            if(this.socket != null) {
               this.socket.close();
            }
         } catch (IOException var3) {
            ;
         }

         this.socket = null;
         this.inputStream = null;
         this.outputStream = null;
      }
   }

   private void terminateRequests(Exception exception) {
      if(this.listRequests.size() > 0) {
         if(!this.responseReceived) {
            HttpPipelineRequest httppipelinerequest = (HttpPipelineRequest)this.listRequests.remove(0);
            httppipelinerequest.getHttpListener().failed(httppipelinerequest.getHttpRequest(), exception);
            httppipelinerequest.setClosed(true);
         }

         while(this.listRequests.size() > 0) {
            HttpPipelineRequest httppipelinerequest1 = (HttpPipelineRequest)this.listRequests.remove(0);
            HttpPipeline.addRequest(httppipelinerequest1);
         }

      }
   }

   public synchronized boolean isClosed() {
      return this.terminated?true:this.countRequests >= this.keepaliveMaxCount;
   }

   public int getCountRequests() {
      return this.countRequests;
   }

   public synchronized boolean hasActiveRequests() {
      return this.listRequests.size() > 0;
   }

   public String getHost() {
      return this.host;
   }

   public int getPort() {
      return this.port;
   }

   public Proxy getProxy() {
      return this.proxy;
   }
}
