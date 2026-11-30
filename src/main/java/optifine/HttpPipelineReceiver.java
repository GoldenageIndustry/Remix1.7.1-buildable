package optifine;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import optifine.Config;
import optifine.HttpPipelineConnection;
import optifine.HttpPipelineRequest;
import optifine.HttpResponse;

public class HttpPipelineReceiver extends Thread {
   private HttpPipelineConnection httpPipelineConnection = null;
   private static final Charset ASCII = Charset.forName("ASCII");
   private static final String HEADER_CONTENT_LENGTH = "Content-Length";
   private static final char CR = '\r';
   private static final char LF = '\n';

   public HttpPipelineReceiver(HttpPipelineConnection httppipelineconnection) {
      super("HttpPipelineReceiver");
      this.httpPipelineConnection = httppipelineconnection;
   }

   public void run() {
      while(!Thread.interrupted()) {
         HttpPipelineRequest httppipelinerequest = null;

         try {
            httppipelinerequest = this.httpPipelineConnection.getNextRequestReceive();
            InputStream inputstream = this.httpPipelineConnection.getInputStream();
            HttpResponse httpresponse = this.readResponse(inputstream);
            this.httpPipelineConnection.onResponseReceived(httppipelinerequest, httpresponse);
         } catch (InterruptedException var4) {
            return;
         } catch (Exception exception) {
            this.httpPipelineConnection.onExceptionReceive(httppipelinerequest, exception);
         }
      }

   }

   private HttpResponse readResponse(InputStream inputstream) throws IOException {
      String s = this.readLine(inputstream);
      String[] astring = Config.tokenize(s, " ");
      if(astring.length < 3) {
         throw new IOException("Invalid status line: " + s);
      } else {
         String s1 = astring[0];
         int i = Config.parseInt(astring[1], 0);
         String s2 = astring[2];
         LinkedHashMap linkedhashmap = new LinkedHashMap();

         while(true) {
            String s3 = this.readLine(inputstream);
            if(s3.length() <= 0) {
               byte[] abyte = null;
               String s6 = (String)linkedhashmap.get("Content-Length");
               if(s6 != null) {
                  int k = Config.parseInt(s6, -1);
                  if(k > 0) {
                     abyte = new byte[k];
                     this.readFull(abyte, inputstream);
                  }
               } else {
                  String s7 = (String)linkedhashmap.get("Transfer-Encoding");
                  if(Config.equals(s7, "chunked")) {
                     abyte = this.readContentChunked(inputstream);
                  }
               }

               return new HttpResponse(i, s, linkedhashmap, abyte);
            }

            int j = s3.indexOf(":");
            if(j > 0) {
               String s4 = s3.substring(0, j).trim();
               String s5 = s3.substring(j + 1).trim();
               linkedhashmap.put(s4, s5);
            }
         }
      }
   }

   private byte[] readContentChunked(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      while(true) {
         String s = this.readLine(inputstream);
         String[] astring = Config.tokenize(s, "; ");
         int i = Integer.parseInt(astring[0], 16);
         byte[] abyte = new byte[i];
         this.readFull(abyte, inputstream);
         bytearrayoutputstream.write(abyte);
         this.readLine(inputstream);
         if(i == 0) {
            break;
         }
      }

      return bytearrayoutputstream.toByteArray();
   }

   private void readFull(byte[] abyte, InputStream inputstream) throws IOException {
      int j;
      for(int i = 0; i < abyte.length; i += j) {
         j = inputstream.read(abyte, i, abyte.length - i);
         if(j < 0) {
            throw new EOFException();
         }
      }

   }

   private String readLine(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      int i = -1;
      boolean flag = false;

      while(true) {
         int j = inputstream.read();
         if(j < 0) {
            break;
         }

         bytearrayoutputstream.write(j);
         if(i == 13 && j == 10) {
            flag = true;
            break;
         }

         i = j;
      }

      byte[] abyte = bytearrayoutputstream.toByteArray();
      String s = new String(abyte, ASCII);
      if(flag) {
         s = s.substring(0, s.length() - 2);
      }

      return s;
   }
}
