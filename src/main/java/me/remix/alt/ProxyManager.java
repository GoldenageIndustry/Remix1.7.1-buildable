package me.remix.alt;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.util.MathUtils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.http.ProxyType;

public final class ProxyManager {
   private ProxyType proxyType = ProxyType.enumSelf4;
   public String password;
   private static Entity[] entities;
   public String username;
   private ProxyConnectionInfo activeProxy;
   private List<ProxyConnectionInfo> proxyConnections = new ArrayList<>();
   private int proxyTypeIndex;

   private ProxyManager() {
   }

   private void addProxyEntry(ProxyType cOm7, String string) {
      String[] var3 = string.split(":");
      ProxyConnectionInfo var4 = null;
      switch (var3.length) {
         case 2:
            var4 = new ProxyConnectionInfo(var3[0], var3[1], cOm7);
            break;
         case 4:
            var4 = new ProxyConnectionInfo(var3[0], var3[1], var3[2], var3[3], ProxyType.enumSelf1);
      }

      if (var4 != null) {
         this.proxyConnections.add(var4);
      }
   }

   public String fetchNordVpnHost() {
      getEntities();
      ArrayList var2 = new ArrayList();

      try {
         URL var3 = new URL("https://api.nordvpn.com/server");
         URLConnection var4 = var3.openConnection();
         var4.connect();
         JsonArray var5 = new JsonParser().parse(new InputStreamReader((InputStream)var4.getContent())).getAsJsonArray();

         for (int var6 = 0; var6 < var5.size(); var6++) {
            JsonObject var7 = var5.get(var6).getAsJsonObject();
            JsonObject var8 = var7.get("features").getAsJsonObject();
            if (var7.get("flag").getAsString().equalsIgnoreCase("DE") && var8.get("socks").getAsBoolean()) {
               var2.add(var7.get("domain").getAsString());
            }
         }

         return (String)var2.get(MathUtils.RANDOM.nextInt(var2.size() - 1));
      } catch (Exception var9) {
         return null;
      }
   }

   public void setActiveProxy(ProxyConnectionInfo bt) {
      this.activeProxy = bt;
   }

   public String getProxyCredentials() {
      return this.activeProxy.getPassword() + ":" + this.activeProxy.getPort();
   }

   public static Entity[] getEntities() {
      return entities;
   }

   public ProxyType getProxyType() {
      return this.proxyType;
   }

   public void loadProxies(ProxyType cOm7) {
      if (!this.proxyConnections.isEmpty()) {
         this.proxyConnections.clear();
      }

      JFileChooser var2 = new JFileChooser();
      var2.setMultiSelectionEnabled(false);
      int var3 = var2.showOpenDialog(null);
      var2.requestFocus();
      if (var3 == 0) {
         File var4 = var2.getSelectedFile();

         try {
            Files.lines(var4.toPath()).forEach(var5 -> this.addProxyEntry(cOm7, var5));
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   }

   public void cycleProxyType() {
      this.proxyTypeIndex++;
      if (this.proxyTypeIndex >= ProxyType.values().length) {
         this.proxyTypeIndex = 0;
      }

      this.setProxyType(ProxyType.values()[this.proxyTypeIndex]);
   }

   public List<ProxyConnectionInfo> getProxyConnections() {
      return this.proxyConnections;
   }

   public static void setEntities(Entity[] arr) {
      entities = arr;
   }

   public void addProxyConnection(ProxyConnectionInfo bt) {
      this.proxyConnections.add(bt);
   }

   public ProxyConnectionInfo getActiveProxy() {
      return this.activeProxy;
   }

   public ProxyType getProxyTypeByName(String string) {
      getEntities();

      for (ProxyType var6 : ProxyType.values()) {
         if (var6.getDisplayName().equals(string)) {
            return var6;
         }
      }

      return null;
   }

   public void setProxyType(ProxyType cOm7) {
      this.proxyType = cOm7;
   }

   public void rotateProxy() {
      if (this.proxyType != ProxyType.enumSelf2) {
         if (!GuiScreen.isShiftKeyDown()) {
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            if (!RemixClientBootstrap.proxyManager.getProxyConnections().isEmpty()) {
               this.setActiveProxy(this.proxyConnections.get(MathUtils.RANDOM.nextInt(this.proxyConnections.size() - 1)));
               return;
            }
         }

         RemixClientBootstrap var3 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ProxyManager var4 = RemixClientBootstrap.proxyManager;
         RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         var4.loadProxies(RemixClientBootstrap.proxyManager.getProxyType());
      } else {
         String var2 = this.fetchNordVpnHost();
         this.setActiveProxy(new ProxyConnectionInfo(var2, "1080", ProxyType.enumSelf2));
      }
   }

   static {
      setEntities(null);
   }
}
