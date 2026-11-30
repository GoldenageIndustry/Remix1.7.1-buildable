package me.remix.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.List;
import me.remix.alt.AltFileHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.module.player.AutoConfigModule;
import me.remix.setting.Setting;
import xyz.vladymyr.velix.util.function.StringSupplier;

public final class NonRenderModuleConfigStore extends AbstractJsonListFileStore {
   public void loadModules(JsonObject jsonObject) throws IOException {
      AltFileHandler.getLineSeparators();

      for (ToggleableModule var4 : ModuleManager.MODULES) {
         if (var4.getCategory() != ClientModuleCategory.RENDER && !(var4 instanceof AutoConfigModule)) {
            String var5 = var4.getName();
            if (jsonObject.has(var5)) {
               JsonObject var6 = jsonObject.getAsJsonObject(var5);
               if (var6.has("Toggled")) {
                  JsonElement var7 = var6.get("Toggled");
                  if (!var7.isJsonNull()) {
                     if (var7.getAsBoolean()) {
                        if (!var4.isVisible()) {
                           var4.toggle();
                        }
                     } else if (var4.isVisible()) {
                        var4.toggle();
                     }
                  }
               }

               List var12 = var4.getSettings();
               if (var12 != null && !var12.isEmpty() && var6.has("Settings")) {
                  JsonObject var8 = var6.getAsJsonObject("Settings");
                  if (!var8.isJsonNull()) {
                     for (Object _obj_42 : var12) {
                        Setting var10 = (Setting)_obj_42;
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
   }

   @Override
   public void writeAll(List<JsonObject> list) throws IOException {
      AltFileHandler.getLineSeparators();
      JsonObject var3 = new JsonObject();

      for (ToggleableModule var5 : ModuleManager.MODULES) {
         JsonObject var6 = new JsonObject();
         var6.addProperty("Toggled", var5.isVisible());
         List var7 = var5.getSettings();
         if (var7 != null && !var7.isEmpty()) {
            JsonObject var8 = new JsonObject();

            for (Object _obj_74 : var7) {
               Setting var10 = (Setting)_obj_74;
               String var11 = var10.getName();
               if (var10.isBoolean()) {
                  var8.addProperty(var11, var10.getBooleanValue());
               } else if (var10.isNumber()) {
                  var8.addProperty(var11, var10.getNumberValue());
               } else if (var10.isSelection()) {
                  var8.addProperty(var11, ((StringSupplier)var10.getModeValue()).getDisplayName());
               }
            }

            var6.add("Settings", var8);
         }

         var3.add(var5.getName(), var6);
      }

      list.add(var3);
   }

   public NonRenderModuleConfigStore(File file) {
      super(file);
   }

   public void accept(JsonObject object) throws IOException {
      this.loadModules(object);
   }
}
