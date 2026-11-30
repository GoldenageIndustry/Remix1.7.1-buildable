package me.remix.ui.clickgui;

import java.awt.Color;
import me.remix.client.RemixClientBootstrap;
import me.remix.setting.Setting;
import me.remix.util.MathUtils;
import me.remix.util.RenderUtils;
import me.remix.util.enums.EspModeOrdinalTable;
import me.remix.util.enums.OutlineRenderMode;
import net.minecraft.client.gui.Gui;
import net.minecraft.item.Item;

public final class BooleanSettingArea extends SettingComponentArea {
   private final double cornerRadius;
   private final int CHECKBOX_SIZE = 6;

   @Override
   public boolean handleClick(int integer1, int integer2, int integer3) {
      return super.handleClick(integer1, integer2, integer3);
   }

   @Override
   public boolean handleMouse(int integer1, int integer2, int integer3) {
      if (MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, this.maxX, integer1, integer2)) {
         this.setting.setDebugFlag(!this.setting.getBooleanValue());
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(int integer1, int integer2) {
      double var4 = this.minZ + this.maxX / 2.0;
      float var6 = (float)(this.minZ + this.maxX / 2.0 - FONT_RENDERER.getFontHeight() / 2.0F);
      int var7 = this.setting.getOwner().getCategory().getColor();
      boolean var8 = this.setting.getBooleanValue();
      Gui.drawRect(this.minX + 2.0, this.minZ, this.minX + this.maxZ - 2.0, this.minZ + this.maxX, -1358954496);
      FONT_RENDERER.renderString(this.setting.getName(), (float)this.minX + 7.0F, var6, var8 ? -1052689 : -4210753);
      OutlineRenderMode var10 = RemixClientBootstrap.moduleManager.clickGui.checkModeSetting.getModeValue();
      switch (EspModeOrdinalTable.MODE_ORDINALS[var10.ordinal()]) {
         case 1:
            int var11 = var8 ? -13710223 : -1035212;
            if (var8) {
               RenderUtils.drawCross2D(this.minX + this.maxZ - 12.0 - 1.0, var4 - 3.0 - 1.0, var11);
            } else {
               RenderUtils.drawCross(this.minX + this.maxZ - 12.0 - 0.5, var4 - 3.0 - 0.5, var11);
            }
            break;
         case 2:
            int var9 = var8 ? var7 : 0;
            RenderUtils.drawRoundedRectWithSegments(
               this.minX + this.maxZ - 12.0 - 1.0,
               var4 - 3.0 - 1.0,
               this.minX + this.maxZ - 6.0 + 1.0,
               var4 + 3.0 + 1.0,
               0.5,
               var9,
               new Color(var7).darker().getRGB()
            );
      }
   }

   public BooleanSettingArea(Setting aA, double double2, double double3, double double4, double double5) {
      super(aA, double2, double3, double4, double5);
      this.cornerRadius = 0.5;
   }
}
