package me.remix.config;

import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.remix.alt.AltFileHandler;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ClientModuleCategory;
import me.remix.module.render.ClickGuiModule;
import me.remix.ui.clickgui.CategoryPanelArea;
import me.remix.ui.clickgui.ClickGuiScreen;

public final class ClickGuiConfigStore extends AbstractJsonListFileStore {
   private List<CategoryPanelArea> savedPanels;

   public ClickGuiConfigStore(File file) {
      super(file);
   }

   public void accept(JsonObject object) throws IOException {
      this.readEntry(object);
   }

   public void readEntry(JsonObject jsonObject) throws IOException {
      if (!jsonObject.isJsonNull()) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ClickGuiModule var3 = RemixClientBootstrap.moduleManager.clickGui;
         if (jsonObject.has("checkBoxMode")) {
            var3.checkModeSetting.setModeByName(jsonObject.get("checkBoxMode").getAsString());
         }

         if (jsonObject.has("backgroundMode")) {
            var3.backgroundSetting.setModeByName(jsonObject.get("backgroundMode").getAsString());
         }

         if (jsonObject.has("optionIcon")) {
            var3.optionsSetting.setModeByName(jsonObject.get("optionIcon").getAsString());
         }

         if (jsonObject.has("categoryIcon")) {
            var3.iconSetting.setDebugFlag(jsonObject.get("categoryIcon").getAsBoolean());
         }

         if (jsonObject.has("statusBar")) {
            var3.statusBarSetting.setDebugFlag(jsonObject.get("statusBar").getAsBoolean());
         }

         var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ClickGuiScreen var4 = RemixClientBootstrap.clickGuiScreen;
         if (var4 != null) {
            List var5 = var4.getPanels();
            if (this.savedPanels == null || this.savedPanels.isEmpty()) {
               this.savedPanels = new ArrayList<>(var5);
               var5.clear();
            }

            for (ClientModuleCategory var9 : ClientModuleCategory.values()) {
               String var10 = var9.getDisplayName();
               if (jsonObject.has(var10)) {
                  JsonObject var11 = jsonObject.getAsJsonObject(var10);
                  List var12 = this.savedPanels;

                  for (int var13 = 0; var13 < var12.size(); var13++) {
                     CategoryPanelArea var14 = (CategoryPanelArea)var12.get(var13);
                     ClientModuleCategory var15 = var14.getCategory();
                     if (var15.equals(var9)) {
                        CategoryPanelArea var16;
                        if (var11.has("x") && var11.has("y")) {
                           var16 = var4.createPanel(var11.get("x").getAsDouble(), var11.get("y").getAsDouble(), var15);
                        } else {
                           var16 = var4.createPanel(var14.getMinZ(), var14.getMaxX(), var15);
                        }

                        if (var11.has("open")) {
                           var16.expanded = var11.get("open").getAsBoolean();
                        }

                        this.savedPanels.remove(var14);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void writeAll(List<JsonObject> list) throws IOException {
      JsonObject var3 = new JsonObject();
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AltFileHandler.getLineSeparators();
      ClickGuiModule var4 = RemixClientBootstrap.moduleManager.clickGui;
      var3.addProperty("checkBoxMode", var4.checkModeSetting.getModeValue().getDisplayName());
      var3.addProperty("backgroundMode", var4.backgroundSetting.getModeValue().getDisplayName());
      var3.addProperty("optionIcon", var4.optionsSetting.getModeValue().getDisplayName());
      var3.addProperty("categoryIcon", var4.iconSetting.getBooleanValue());
      var3.addProperty("statusBar", var4.statusBarSetting.getBooleanValue());
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ClickGuiScreen var5 = RemixClientBootstrap.clickGuiScreen;
      if (var5 != null) {
         for (CategoryPanelArea var8 : var5.getPanels()) {
            JsonObject var9 = new JsonObject();
            var9.addProperty("open", var8.expanded);
            var9.addProperty("x", var8.getMinZ());
            var9.addProperty("y", var8.getMaxX());
            var3.add(var8.getCategory().getDisplayName(), var9);
         }
      }

      list.add(var3);
   }
}
