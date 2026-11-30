package me.remix.ui.clickgui;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.ClickRegion;
import me.remix.ui.font.UnicodeFontRenderer;
import net.minecraft.client.gui.Gui;

public final class LabelButtonRegion extends ClickRegion {
   private String label;

   public float getHeight() {
      return this.maxY - this.minY;
   }

   @Override
   public void setBounds(int integer1, int integer2) {
      Gui.drawRect(this.minX, this.minY, this.maxX, this.maxY, this.flags);
      this.drawLabel(this.label, 1);
      super.setBounds(integer1, integer2);
   }

   public LabelButtonRegion(int integer1, String string, float float3, float float4, float float5, float float6, int integer7) {
      super(integer1, float3, float4, float5, float6, integer7);
      this.label = string;
   }

   public void setLabel(String string) {
      this.label = string;
   }

   public void drawLabel(String string, int integer) {
      UnicodeFontRenderer var3 = RemixClientSecurityBootstrap.fontManager.comfortaa18;
      float var4 = var3.getTextWidth(string);
      float var5 = this.getWidth() / 2.0F - var4 / 2.0F + this.minX;
      float var6 = this.getHeight() / 2.0F - var3.getFontHeight() / 2.0F + this.minY;
      var3.renderString(string, var5, var6 + integer, -1);
   }

   public float getWidth() {
      return this.maxX - this.minX;
   }
}
