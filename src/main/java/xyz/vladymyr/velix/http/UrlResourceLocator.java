package xyz.vladymyr.velix.http;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import xyz.vladymyr.velix.util.ReflectiveCallException;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;

public final class UrlResourceLocator {
   private final URL url;

   public boolean hasProtocol(String string) {
      return this.getProtocol().equals(string);
   }

   public static int getDefaultPort() {
      return 101;
   }

   public UrlResourceLocator(String string) {
      getDefaultPort();

      URL var3;
      try {
         var3 = new ReflectedTypeAccessor<>(URL.class).createInstance(new Object[]{string}, new Class[]{String.class});
      } catch (ReflectiveCallException var5) {
         var3 = null;
      }

      this.url = var3;
   }

   @Override
   public String toString() {
      return this.url.toString();
   }

   public UrlConnectionOutput openConnectionOutput() throws IOException {
      return new UrlConnectionOutput(this.url.openConnection());
   }

   public URL getUrl() {
      return this.url;
   }

   public boolean isPort(int integer) {
      return this.getPort() == integer;
   }

   public UrlResourceLocator(URL uRL) {
      this.url = uRL;
   }

   public UrlResourceLocator(URI uRI) {
      getDefaultPort();

      URL var3;
      try {
         var3 = uRI.toURL();
      } catch (MalformedURLException var5) {
         var3 = null;
      }

      this.url = var3;
   }

   public String getProtocol() {
      return this.url.getProtocol();
   }

   public int getPort() {
      return this.url.getPort();
   }
}
