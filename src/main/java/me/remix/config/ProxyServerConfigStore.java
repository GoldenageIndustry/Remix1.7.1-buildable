package me.remix.config;

import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;
import me.remix.alt.AltFileHandler;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.player.AutoConfigModule;

public final class ProxyServerConfigStore extends AbstractJsonListFileStore {
   public ProxyServerConfigStore(File file) {
      super(file);
   }

   public void loadProxyServer(JsonObject jsonObject) throws IOException {
      if (!jsonObject.isJsonNull()) {
         String var2 = "";
         String var3 = "";
         String var4 = "";
         boolean var5 = false;
         String var6 = "_";
         int var7 = 25565;
         if (jsonObject.has("config")) {
            var2 = jsonObject.get("config").getAsString();
         }

         if (jsonObject.has("name")) {
            var3 = jsonObject.get("name").getAsString();
         }

         if (jsonObject.has("ip")) {
            var4 = jsonObject.get("ip").getAsString();
         }

         if (jsonObject.has("port")) {
            var7 = jsonObject.get("port").getAsInt();
         }

         if (jsonObject.has("hypixel_game_type")) {
            var6 = jsonObject.get("hypixel_game_type").getAsString();
         }

         if (jsonObject.has("load_in_lobby")) {
            var5 = jsonObject.get("load_in_lobby").getAsBoolean();
         }

         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         AutoConfigModule var8 = RemixClientBootstrap.moduleManager.autoConfig;
         if (!var2.isEmpty()) {
            var8.serverConfigMap.put(new ProxyServerEntry(var3, var4, var5, var6, var7), var2);
         }
      }
   }

   public void accept(JsonObject object) throws IOException {
      this.loadProxyServer(object);
   }

   @Override
   public void writeAll(List<JsonObject> list) throws IOException {
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AltFileHandler.getLineSeparators();
      AutoConfigModule var3 = RemixClientBootstrap.moduleManager.autoConfig;

      for (Entry var5 : var3.serverConfigMap.entrySet()) {
         ProxyServerEntry var6 = (ProxyServerEntry)var5.getKey();
         JsonObject var7 = new JsonObject();
         var7.addProperty("config", (String)var5.getValue());
         var7.addProperty("name", var6.getAddress());
         var7.addProperty("ip", var6.getName());
         var7.addProperty("port", var6.getPort());
         var7.addProperty("hypixel_game_type", var6.getPrefix());
         var7.addProperty("load_in_lobby", var6.isEnabled());
         list.add(var7);
      }
   }
}
