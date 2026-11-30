package me.remix.ui.clickgui;

import me.remix.setting.Setting;
import me.remix.util.MathUtils;
import net.minecraft.client.gui.Gui;
import xyz.vladymyr.velix.util.function.StringSupplier;

public final class ModeSettingArea extends SettingComponentArea {
   @Override
   public boolean handleClick(int integer1, int integer2, int integer3) {
      return super.handleClick(integer1, integer2, integer3);
   }

   public ModeSettingArea(Setting aA, double double2, double double3, double double4, double double5) {
      super(aA, double2, double3, double4, double5);
   }

   @Override
   public void render(int integer1, int integer2) {
      float var3 = (float)(this.minZ + this.maxX / 2.0 - FONT_RENDERER.getFontHeight() / 2.0F);
      StringSupplier var4 = (StringSupplier)this.setting.getModeValue();
      Gui.drawRect(this.minX + 2.0, this.minZ, this.minX + this.maxZ - 2.0, this.minZ + this.maxX, -1358954496);
      FONT_RENDERER.renderString(this.setting.getName() + ": " + var4.getDisplayName(), (float)this.minX + 7.0F, var3, -1);
   }

   @Override
   public boolean handleMouse(int integer1, int integer2, int integer3) {
      if (MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, this.maxX, integer1, integer2) && (integer3 == 0 || integer3 == 1)) {
         int var5 = this.setting.getSelectedModeIndex();
         if (integer3 == 0) {
            if (++var5 > this.setting.getModeConstants().length - 1) {
               var5 = 0;
            }
         } else if (--var5 < 0) {
            var5 = this.setting.getModeConstants().length - 1;
         }

         this.setting.setValue(this.setting.getModeConstants()[var5]);
         return true;
      } else {
         return false;
      }
   }
}
