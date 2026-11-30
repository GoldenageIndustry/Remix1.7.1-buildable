package me.remix.ui.clickgui.component;

import java.awt.Color;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.SettingComponentArea;
import me.remix.util.MathUtils;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.Gui;
import net.minecraft.item.Item;

public final class NumberSettingSliderComponent extends SettingComponentArea {
   private boolean dragging;
   private final int SLIDER_HEIGHT = 5;

   public NumberSettingSliderComponent(Setting aA, double double2, double double3, double double4, double double5) {
      super(aA, double2, double3, double4, double5);
   }

   @Override
   public boolean handleMouse(int integer1, int integer2, int integer3) {
      if (MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, this.maxX, integer1, integer2) && integer3 == 0) {
         this.dragging = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean handleClick(int integer1, int integer2, int integer3) {
      if (integer3 == 0 && this.dragging) {
         this.dragging = false;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(int integer1, int integer2) {
      int var4 = this.setting.getOwner().getCategory().getColor();
      float var5 = (float)(this.minZ + this.maxX / 2.0 - FONT_RENDERER.getFontHeight() / 2.0F);
      double var6 = (this.setting.getNumberValue() - this.setting.getMaxValue()) / (this.setting.getMinimum() - this.setting.getMaxValue());
      String var8 = this.setting.getName() + ": " + MathUtils.formatDouble(this.setting.getNumberValue());
      Gui.drawRect(this.minX + 2.0, this.minZ, this.minX + this.maxZ - 2.0, this.minZ + this.maxX, -1358954496);
      FONT_RENDERER.renderString(var8, (float)this.minX + 7.0F, var5, -1);
      double var9 = this.minX + 5.0;
      double var11 = this.maxZ - 10.0;
      if (this.dragging) {
         double var13 = (integer1 - var9) / var11;
         double var15 = (this.setting.getMinimum() - this.setting.getMaxValue()) * var13 + this.setting.getMaxValue();
         var15 -= var15 % this.setting.getMinValue();
         var15 = MathUtils.normalizeDouble(MathUtils.round(MathUtils.snapToIncrement(var15, this.setting.getMinValue()), 3));
         this.setting.setNumberValue(var15);
      }

      Gui.drawRect(var9, this.minZ + this.maxX - 3.5, var9 + var11 * var6, this.minZ + this.maxX - 2.5, var4);
      RenderUtils.drawCircleF((float)(var9 + var11 * var6 - 1.0), (float)(this.minZ + this.maxX - 3.0), 1.0F, new Color(var4).darker().getRGB());
   }
}
