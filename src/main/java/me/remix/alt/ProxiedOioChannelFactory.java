package me.remix.alt;

import io.netty.bootstrap.ChannelFactory;
import io.netty.channel.socket.oio.OioSocketChannel;
import java.lang.reflect.Method;
import java.net.Proxy;
import java.net.Socket;
import xyz.vladymyr.velix.http.ProxyType;

public class ProxiedOioChannelFactory implements ChannelFactory<OioSocketChannel> {
   private Proxy proxy;
   private ProxyType proxyType;

   public ProxiedOioChannelFactory(Proxy proxy, ProxyType cOm7) {
      this.proxy = proxy;
      this.proxyType = cOm7;
   }

   public OioSocketChannel newChannel() {
      return this.createOioSocketChannel();
   }

   public ProxiedOioChannelFactory(Proxy proxy) {
      this.proxy = proxy;
   }

   public OioSocketChannel createOioSocketChannel() {
      Socket var1 = new Socket(this.proxy);
      if (this.proxyType.equals(ProxyType.enumSelf4)) {
         try {
            Method var2 = var1.getClass().getDeclaredMethod("getImpl");
            var2.setAccessible(true);
            Object var3 = var2.invoke(var1);
            var2 = var3.getClass().getDeclaredMethod("setV4");
            var2.setAccessible(true);
            var2.invoke(var3);
            return new OioSocketChannel(var1);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      return new OioSocketChannel(var1);
   }
}
