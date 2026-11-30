package optifine;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import net.minecraft.client.Minecraft;
import optifine.Config;

public class HttpUtils {
   private static String playerItemsUrl = null;
   public static final String SERVER_URL = "http://s.optifine.net";
   public static final String POST_URL = "http://optifine.net";

   public static byte[] get(String s) throws IOException {
      HttpURLConnection httpurlconnection = null;

      byte[] abyte1;
      try {
         URL url = new URL(s);
         httpurlconnection = (HttpURLConnection)url.openConnection(Minecraft.getMinecraft().getProxy());
         httpurlconnection.setDoInput(true);
         httpurlconnection.setDoOutput(false);
         httpurlconnection.connect();
         if(httpurlconnection.getResponseCode() / 100 != 2) {
            if(httpurlconnection.getErrorStream() != null) {
               Config.readAll(httpurlconnection.getErrorStream());
            }

            throw new IOException("HTTP response: " + httpurlconnection.getResponseCode());
         }

         InputStream inputstream = httpurlconnection.getInputStream();
         byte[] abyte = new byte[httpurlconnection.getContentLength()];
         int i = 0;

         while(true) {
            int j = inputstream.read(abyte, i, abyte.length - i);
            if(j < 0) {
               throw new IOException("Input stream closed: " + s);
            }

            i += j;
            if(i >= abyte.length) {
               break;
            }
         }

         abyte1 = abyte;
      } finally {
         if(httpurlconnection != null) {
            httpurlconnection.disconnect();
         }

      }

      return abyte1;
   }

   public static String post(String s, Map map, byte[] abyte) throws IOException {
      HttpURLConnection httpurlconnection = null;

      String s4;
      try {
         URL url = new URL(s);
         httpurlconnection = (HttpURLConnection)url.openConnection(Minecraft.getMinecraft().getProxy());
         httpurlconnection.setRequestMethod("POST");
         if(map != null) {
            for(String s1 : (Iterable<String>)(Iterable<?>)map.keySet()) {
               String s2 = "" + map.get(s1);
               httpurlconnection.setRequestProperty(s1, s2);
            }
         }

         httpurlconnection.setRequestProperty("Content-Type", "text/plain");
         httpurlconnection.setRequestProperty("Content-Length", "" + abyte.length);
         httpurlconnection.setRequestProperty("Content-Language", "en-US");
         httpurlconnection.setUseCaches(false);
         httpurlconnection.setDoInput(true);
         httpurlconnection.setDoOutput(true);
         OutputStream outputstream = httpurlconnection.getOutputStream();
         outputstream.write(abyte);
         outputstream.flush();
         outputstream.close();
         InputStream inputstream = httpurlconnection.getInputStream();
         InputStreamReader inputstreamreader = new InputStreamReader(inputstream, "ASCII");
         BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
         StringBuffer stringbuffer = new StringBuffer();

         String s3;
         while((s3 = bufferedreader.readLine()) != null) {
            stringbuffer.append(s3);
            stringbuffer.append('\r');
         }

         bufferedreader.close();
         s4 = stringbuffer.toString();
      } finally {
         if(httpurlconnection != null) {
            httpurlconnection.disconnect();
         }

      }

      return s4;
   }

   public static synchronized String getPlayerItemsUrl() {
      if(playerItemsUrl == null) {
         try {
            boolean flag = Config.parseBoolean(System.getProperty("player.models.local"), false);
            if(flag) {
               File file1 = Minecraft.getMinecraft().mcDataDir;
               File file2 = new File(file1, "playermodels");
               playerItemsUrl = file2.toURI().toURL().toExternalForm();
            }
         } catch (Exception exception) {
            Config.warn("" + exception.getClass().getName() + ": " + exception.getMessage());
         }

         if(playerItemsUrl == null) {
            playerItemsUrl = "http://s.optifine.net";
         }
      }

      return playerItemsUrl;
   }
}
