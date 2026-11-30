package me.remix.ui.clickgui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ToggleableModule;
import me.remix.module.render.ClickGuiModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.component.NumberSettingSliderComponent;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.BoundingArea;
import me.remix.util.RenderUtils;
import me.remix.util.enums.TrajectoryLineStyleOrdinalTable;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.util.ResourceLocation;

public final class ModuleButtonArea extends BoundingArea {
   private final List<BoundingArea> settingAreas;
   private final ToggleableModule module;
   private boolean settingsExpanded;
   private static final UnicodeFontRenderer FONT_RENDERER = RemixClientSecurityBootstrap.fontManager.roboto18;
   private boolean bindingKey;
   private double statusBarWidth;
   private final CategoryPanelArea categoryPanel;
   private static final ResourceLocation LINES_TEXTURE = new ResourceLocation("remix/gui/clickgui/Lines.png");
   private static final ResourceLocation DOTS_TEXTURE = new ResourceLocation("remix/gui/clickgui/Dots.png");

   @Override
   public boolean handleClick(int integer1, int integer2, int integer3) {
      if (this.settingsExpanded) {
         for (BoundingArea var6 : this.settingAreas) {
            if (var6.handleClick(integer1, integer2, integer3)) {
               return true;
            }
         }
      }

      return false;
   }

   public ModuleButtonArea(CategoryPanelArea bj, ToggleableModule c, double double3, double double4, double double5, double double6) {
      super(double3, double4, double5, double6);
      ToggleableModule.getDefaultKeyCode();
      this.settingAreas = new ArrayList<>();
      this.categoryPanel = bj;
      this.module = c;
      this.rebuildSettingAreas();
   }

   @Override
   public double getMaxZ() {
      ToggleableModule.getModuleId();
      double var2 = this.maxX;
      if (this.settingsExpanded) {
         for (BoundingArea var5 : this.settingAreas) {
            var2 += var5.getMaxZ();
         }
      }

      return var2;
   }

   @Override
   public void rebuildSettingAreas() {
      ToggleableModule.getDefaultKeyCode();
      List var2 = this.module.getSettings();
      double var3 = this.minZ + this.maxX;

      for (Object _obj_72 : var2) {
         Setting var6 = (Setting)_obj_72;
         SettingComponentArea var7;
         if (var6.isSelection()) {
            var7 = new ModeSettingArea(var6, this.minX, var3, this.maxZ, this.maxX);
         } else if (var6.isNumber()) {
            var7 = new NumberSettingSliderComponent(var6, this.minX, var3, this.maxZ, this.maxX);
         } else {
            var7 = new BooleanSettingArea(var6, this.minX, var3, this.maxZ, this.maxX);
         }

         this.settingAreas.add(var7);
         var3 += var7.getMaxZ();
      }
   }

   @Override
   public boolean handleKeyPress(int integer) {
      if (this.bindingKey) {
         if (integer != 1) {
            this.module.setKeyCode(integer);
         }

         this.bindingKey = false;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void setBounds(double double1, double double2) {
      ToggleableModule.getModuleId();

      for (BoundingArea var7 : this.settingAreas) {
         var7.setBounds(double1, double2);
      }

      super.setBounds(double1, double2);
   }

   @Override
   public boolean handleMouse(int integer1, int integer2, int integer3) {
      ToggleableModule.getModuleId();
      boolean var5 = this.containsBlock(integer1, integer2);
      if (var5) {
         switch (integer3) {
            case 0:
               if (!(this.module instanceof ClickGuiModule)) {
                  this.module.toggle();
               }
               break;
            case 1:
               if (!this.settingAreas.isEmpty()) {
                  this.settingsExpanded = !this.settingsExpanded;
                  this.categoryPanel.layoutModuleAreas();
               }
               break;
            case 2:
               this.bindingKey = !this.bindingKey;
         }
      } else if (this.settingsExpanded) {
         for (BoundingArea var7 : this.settingAreas) {
            if (var7.handleMouse(integer1, integer2, integer3)) {
               return true;
            }
         }
      }

      return var5;
   }

   @Override
   public void render(int integer1, int integer2) {
      ToggleableModule.getModuleId();
      float var4 = (float)(this.minX + this.maxZ / 2.0);
      float var5 = (float)(this.minZ + this.maxX / 2.0 - FONT_RENDERER.getFontHeight() / 2.0F);
      String var6 = this.bindingKey ? "Press any key..." : this.module.getName();
      boolean var7 = this.module.isVisible();
      boolean var8 = var7 || this.bindingKey;
      int var9 = var8 ? -1052689 : -4210753;
      int var10 = var8 ? WorldRenderer.withAlpha(-1744830464, 0.75F) : -1744830464;
      int var11 = this.bindingKey ? -662245 : (var7 ? -13710223 : -1035212);
      Gui.drawRect(this.minX, this.minZ, this.minX + this.maxZ, this.minZ + this.maxX, var10);
      ClickGuiModule var12 = RemixClientBootstrap.moduleManager.clickGui;
      if (var12.statusBarSetting.getBooleanValue() && !(this.module instanceof ClickGuiModule)) {
         if (this.settingsExpanded || this.bindingKey) {
            this.statusBarWidth = 3.0;
         } else if (this.containsBlock(integer1, integer2)) {
            if (this.statusBarWidth < 3.0) {
               this.statusBarWidth += 0.25;
            }
         } else if (this.statusBarWidth > 0.0) {
            this.statusBarWidth -= 0.5;
         }

         Gui.drawRect(this.minX, this.minZ, this.minX + this.statusBarWidth, this.minZ + this.maxX, new Color(var11).brighter().getRGB());
         Gui.drawRect(this.minX, this.minZ, this.minX + (this.statusBarWidth < 2.0 ? 0.0 : this.statusBarWidth / 1.5), this.minZ + this.maxX, var11);
      }

      if (!this.settingAreas.isEmpty()) {
         switch (TrajectoryLineStyleOrdinalTable.STYLE_ORDINALS[var12.optionsSetting.getModeValue().ordinal()]) {
            case 1:
               RenderUtils.drawScaledTexture(LINES_TEXTURE, (float)(this.minX + this.maxZ - 17.0), (float)this.minZ + 5.0F, 20.0F, 20.0F);
               break;
            case 2:
               RenderUtils.drawScaledTexture(DOTS_TEXTURE, (float)(this.minX + this.maxZ - 17.0), (float)this.minZ + 5.0F, 25.0F, 25.0F);
         }
      }

      FONT_RENDERER.drawCenteredString(var6, var4 - 5.0F, var5, var9);
      if (this.settingsExpanded) {
         for (BoundingArea var14 : this.settingAreas) {
            var14.render(integer1, integer2);
         }
      }
   }
}
