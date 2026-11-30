package me.remix.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.thealtening.api.TheAltening;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import me.remix.alt.AltFileHandler;
import me.remix.alt.AlteningServiceManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ModuleManager;

public final class ClientPreferencesConfigStore extends AbstractJsonListFileStore {
   private long getDateDifference(Date date1, Date date2, TimeUnit timeUnit) {
      long var4 = date2.getTime() - date1.getTime();
      return timeUnit.convert(var4, TimeUnit.MILLISECONDS);
   }

   public void accept(JsonObject object) throws IOException {
      this.readEntry(object);
   }

   public void readEntry(JsonObject jsonObject) throws IOException {
      if (!jsonObject.isJsonNull()) {
         if (jsonObject.has("Prefix")) {
            JsonElement var2 = jsonObject.get("Prefix");
            if (!var2.isJsonNull()) {
               RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName = var2.getAsString();
            }
         }

         if (jsonObject.has("TheAlteningToken")) {
            JsonElement var13 = jsonObject.get("TheAlteningToken");
            if (!var13.isJsonNull()) {
               RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               AlteningServiceManager var3 = RemixClientBootstrap.alteningServiceManager;
               String var4 = var13.getAsString();
               var3.setAlteningApi(new TheAltening(var4));
               var3.setServiceName(var4);

               try {
                  Date var5 = Calendar.getInstance().getTime();
                  String var6 = var3.getAlteningApi().a().d();
                  SimpleDateFormat var7 = new SimpleDateFormat("yyyy-MM-dd");
                  Date var8 = var7.parse(var6);
                  long var9 = this.getDateDifference(var5, var8, TimeUnit.DAYS);
                  if (!var3.getAlteningApi().a().b() || var9 <= 1L) {
                     Desktop var11 = Desktop.getDesktop();
                     if (var11.isSupported(Action.BROWSE)) {
                        var11.browse(new URI("https://thealtening.com/?ref=remix"));
                     }
                  }
               } catch (Exception var13x) {
               }
            }
         }

         if (jsonObject.has("CustomName")) {
            JsonElement var14 = jsonObject.get("CustomName");
            if (!var14.isJsonNull()) {
               RemixClientBootstrap var18 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               ModuleManager var15 = RemixClientBootstrap.moduleManager;
               if (var15 != null) {
                  String var16 = var14.getAsString();
                  String var17 = RemixClientBootstrap.DECRYPTED_CLIENT_NAME.charAt(0) + "§7" + RemixClientBootstrap.DECRYPTED_CLIENT_NAME.substring(1) + " v";
                  if (!var16.equals(var17 + "1.7.1")
                     && !var16.equals(var17 + "1.6.5")
                     && !var16.equals(var17 + "1.6.6")
                     && !var16.equals(var17 + "1.6.7")
                     && !var16.equals(var17 + "1.6.8")
                     && !var16.equals(var17 + "1.6.9")
                     && !var16.equals(var17 + "1.7.0")) {
                     var15.hud.watermarkElement.titleText = var16;
                  }
               }
            }
         }
      }
   }

   @Override
   public void writeAll(List<JsonObject> list) throws IOException {
      JsonObject var3 = new JsonObject();
      AltFileHandler.getLineSeparators();
      var3.addProperty("Prefix", RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName);
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ModuleManager var4 = RemixClientBootstrap.moduleManager;
      if (var4 != null) {
         var3.addProperty("CustomName", var4.hud.watermarkElement.titleText);
      }

      RemixClientBootstrap var10002 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      var3.addProperty("TheAlteningToken", RemixClientBootstrap.alteningServiceManager.getCurrentService());
      list.add(var3);
   }

   public ClientPreferencesConfigStore(File file) {
      super(file);
   }
}
