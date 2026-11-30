package xyz.vladymyr.velix.http;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;

public class StringConnectionResponseReader implements ConnectionResponseReader {
   private final ConnectionStreamFactory streamFactory;
   private static final String LINE_SEPARATOR = System.lineSeparator();

   @Override
   public String readResponse(URLConnection uRLConnection, boolean boolean2) throws IOException {
      HttpConnectionResponse.getRedactHeaderNames();
      StringBuilder var4 = new StringBuilder();
      InputStream var5 = this.streamFactory.openInputStream(uRLConnection);

      String var8;
      try (BufferedReader var6 = new BufferedReader(new InputStreamReader(var5))) {
         while ((var8 = var6.readLine()) != null) {
            var4.append(var8);
            if (boolean2) {
               var4.append(LINE_SEPARATOR);
            }
         }
      }

      byte var18 = 13;
      char var19 = (char)var18;
      return var4.toString().replace(String.valueOf(var19), "");
   }

   public StringConnectionResponseReader(ConnectionStreamFactory aeS) {
      this.streamFactory = aeS;
   }
}
