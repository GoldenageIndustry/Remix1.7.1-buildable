package me.remix.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.List;
import me.remix.alt.AltFileHandler;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.module.render.ClickGuiModule;
import me.remix.setting.Setting;
import xyz.vladymyr.velix.util.function.StringSupplier;

public final class ModuleConfigStore extends AbstractJsonListFileStore {
   public void loadModules(JsonObject jsonObject) throws IOException {
      AltFileHandler.getLineSeparators();

      for (ToggleableModule var4 : ModuleManager.MODULES) {
         String var5 = var4.getName();
         if (jsonObject.has(var5)) {
            JsonObject var6 = jsonObject.getAsJsonObject(var5);
            if (var6.has("Toggled")) {
               JsonElement var7 = var6.get("Toggled");
               if (!var7.isJsonNull() && var7.getAsBoolean() && !var4.isVisible()) {
                  var4.toggle();
               }
            }

            if (var6.has("Visible")) {
               JsonElement var12 = var6.get("Visible");
               if (!var12.isJsonNull()) {
                  var4.setVisible(var6.get("Visible").getAsBoolean());
               }
            }

            if (var6.has("Bind")) {
               var4.setKeyCode(var6.get("Bind").getAsInt());
            }

            List var13 = var4.getSettings();
            if (var13 != null && !var13.isEmpty() && var6.has("Settings")) {
               JsonObject var8 = var6.getAsJsonObject("Settings");
               if (!var8.isJsonNull()) {
                  for (Object _obj_45 : var13) {
                     Setting var10 = (Setting)_obj_45;
                     if (var8.has(var10.getName())) {
                        JsonElement var11 = var8.get(var10.getName());
                        if (!var11.isJsonNull()) {
                           if (var10.isBoolean()) {
                              var10.setDebugFlag(var11.getAsBoolean());
                           } else if (var10.isNumber()) {
                              var10.setNumberValue(var11.getAsDouble());
                           } else if (var10.isSelection()) {
                              var10.setModeByName(var11.getAsString());
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void writeAll(List<JsonObject> list) throws IOException {
      AltFileHandler.getLineSeparators();
      JsonObject var3 = new JsonObject();

      for (ToggleableModule var5 : ModuleManager.MODULES) {
         if (!(var5 instanceof ClickGuiModule)) {
            JsonObject var6 = new JsonObject();
            var6.addProperty("Toggled", var5.isVisible());
            var6.addProperty("Visible", var5.isShownInArrayList());
            var6.addProperty("Bind", var5.getKeyCode());
            List var7 = var5.getSettings();
            if (var7 != null && !var7.isEmpty()) {
               JsonObject var8 = new JsonObject();
               int var9 = 0;

               for (int var10 = var7.size(); var9 < var10; var9++) {
                  Setting var11 = (Setting)var7.get(var9);
                  String var12 = var11.getName();
                  if (var11.isBoolean()) {
                     var8.addProperty(var12, var11.getBooleanValue());
                  } else if (var11.isNumber()) {
                     var8.addProperty(var12, var11.getNumberValue());
                  } else if (var11.isSelection()) {
                     var8.addProperty(var12, ((StringSupplier)var11.getModeValue()).getDisplayName());
                  }
               }

               var6.add("Settings", var8);
            }

            var3.add(var5.getName(), var6);
         }
      }

      list.add(var3);
   }

   public ModuleConfigStore(File file) {
      super(file);
   }

   public void accept(JsonObject object) throws IOException {
      this.loadModules(object);
   }
}
