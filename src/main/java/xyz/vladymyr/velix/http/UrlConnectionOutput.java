package xyz.vladymyr.velix.http;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

public class UrlConnectionOutput {
   private final URLConnection connection;

   public OutputStream getOutputStream() throws IOException {
      return this.connection.getOutputStream();
   }

   public boolean isDoOutput() {
      return this.connection.getDoOutput();
   }

   public URLConnection getConnection() {
      return this.connection;
   }

   public void setDoOutput(boolean boolean1) {
      this.connection.setDoOutput(boolean1);
   }

   public HttpURLConnection getHttpConnection() {
      return (HttpURLConnection)this.connection;
   }

   public HttpsURLConnection getHttpsConnection() {
      return (HttpsURLConnection)this.connection;
   }

   public UrlConnectionOutput(URLConnection uRLConnection) {
      this.connection = uRLConnection;
   }
}
