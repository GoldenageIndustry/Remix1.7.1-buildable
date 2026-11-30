package xyz.vladymyr.velix.http;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;

public final class HttpConnectionStreamFactory implements ConnectionStreamFactory {
   @Override
   public InputStream openInputStream(URLConnection uRLConnection) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)uRLConnection;
      return var2.getResponseCode() < 400 ? uRLConnection.getInputStream() : var2.getErrorStream();
   }
}
