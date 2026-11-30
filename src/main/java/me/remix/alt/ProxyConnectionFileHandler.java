package me.remix.alt;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.AbstractLineFileHandler;
import me.remix.util.io.LineFileBuilder;
import net.optifine.http.HttpPipelineHeaderList;
import xyz.vladymyr.velix.http.ProxyType;

public final class ProxyConnectionFileHandler extends AbstractLineFileHandler {
   @Override
   public void writeAll(List<LineFileBuilder> list) throws IOException {
      AltFileHandler.getLineSeparators();
      HttpPipelineHeaderList var3 = (HttpPipelineHeaderList)list;
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();

      for (ProxyConnectionInfo var5 : RemixClientBootstrap.proxyManager.getProxyConnections()) {
         LineFileBuilder var6 = var3.createEntry();
         var6.appendKeyValue(var5.getPassword());
         var6.appendKeyValue(var5.getPort());
         if (var5.getProxyType() != ProxyType.enumSelf1) {
            var6.appendText(var5.getProxyType().getDisplayName());
         } else {
            var6.appendKeyValue(var5.getProxyType().getDisplayName());
            var6.appendKeyValue(var5.getHost());
            var6.appendText(var5.getUsername());
         }

         var6.finishLine();
      }
   }

   public void parseLine(LineFileBuilder lpt4) throws IOException {
      String[] var2 = lpt4.toString().split(":");
      ProxyConnectionInfo var3 = null;
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ProxyManager var4 = RemixClientBootstrap.proxyManager;
      if (var2.length == 3) {
         ProxyType var5 = var4.getProxyTypeByName(var2[2]);
         if (var5 != null) {
            var3 = new ProxyConnectionInfo(var2[0], var2[1], var4.getProxyTypeByName(var2[2]));
         }
      } else if (var2.length == 5) {
         ProxyType var6 = var4.getProxyTypeByName(var2[3]);
         if (var6 != null) {
            var3 = new ProxyConnectionInfo(var2[0], var2[1], var2[3], var2[4], var4.getProxyTypeByName(var2[2]));
         }
      }

      if (var3 != null) {
         var4.addProxyConnection(var3);
      }
   }

   public ProxyConnectionFileHandler(File file) {
      super(file, StandardCharsets.US_ASCII);
   }

   public void accept(LineFileBuilder object) throws IOException {
      this.parseLine(object);
   }
}
