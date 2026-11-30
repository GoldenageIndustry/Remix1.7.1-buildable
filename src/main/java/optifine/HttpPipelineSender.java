package optifine;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Map;
import optifine.HttpPipelineConnection;
import optifine.HttpPipelineRequest;
import optifine.HttpRequest;

public class HttpPipelineSender extends Thread {
   private HttpPipelineConnection httpPipelineConnection = null;
   private static final String CRLF = "\r\n";
   private static Charset ASCII = Charset.forName("ASCII");

   public HttpPipelineSender(HttpPipelineConnection httppipelineconnection) {
      super("HttpPipelineSender");
      this.httpPipelineConnection = httppipelineconnection;
   }

   public void run() {
      HttpPipelineRequest httppipelinerequest = null;

      try {
         this.connect();

         while(!Thread.interrupted()) {
            httppipelinerequest = this.httpPipelineConnection.getNextRequestSend();
            HttpRequest httprequest = httppipelinerequest.getHttpRequest();
            OutputStream outputstream = this.httpPipelineConnection.getOutputStream();
            this.writeRequest(httprequest, outputstream);
            this.httpPipelineConnection.onRequestSent(httppipelinerequest);
         }
      } catch (InterruptedException var4) {
         return;
      } catch (Exception exception) {
         this.httpPipelineConnection.onExceptionSend(httppipelinerequest, exception);
      }

   }

   private void connect() throws IOException {
      String s = this.httpPipelineConnection.getHost();
      int i = this.httpPipelineConnection.getPort();
      Proxy proxy = this.httpPipelineConnection.getProxy();
      Socket socket = new Socket(proxy);
      socket.connect(new InetSocketAddress(s, i), 5000);
      this.httpPipelineConnection.setSocket(socket);
   }

   private void writeRequest(HttpRequest httprequest, OutputStream outputstream) throws IOException {
      this.write(outputstream, httprequest.getMethod() + " " + httprequest.getFile() + " " + httprequest.getHttp() + "\r\n");
      Map map = httprequest.getHeaders();

      for(String s : (Iterable<String>)(Iterable<?>)map.keySet()) {
         String s1 = (String)httprequest.getHeaders().get(s);
         this.write(outputstream, s + ": " + s1 + "\r\n");
      }

      this.write(outputstream, "\r\n");
   }

   private void write(OutputStream outputstream, String s) throws IOException {
      byte[] abyte = s.getBytes(ASCII);
      outputstream.write(abyte);
   }
}
