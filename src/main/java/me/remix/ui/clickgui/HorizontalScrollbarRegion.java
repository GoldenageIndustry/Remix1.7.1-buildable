package me.remix.ui.clickgui;

import java.awt.Color;
import me.remix.ui.ClickRegion;
import me.remix.ui.IconClickRegion;
import me.remix.ui.font.TextRenderState;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Mouse;

public final class HorizontalScrollbarRegion extends ClickRegion {
   private float dragStartY;
   private float wheelDelta;
   private float contentWidth;
   private TextRenderState renderState;
   private float scrollPosition;
   private float thumbOffset;

   public HorizontalScrollbarRegion(float float1, float float2, float float3, float float4, int integer, TextRenderState bC, float float7) {
      super(-1, float1, float2, float3, float4, integer);
      this.renderState = bC;
      this.contentWidth = float7;
   }

   public void setDragging(float float1) {
      this.scrollPosition = float1;
   }

   @Override
   public void setBounds(int integer1, int integer2) {
      float var4 = this.maxY - this.minY;
      double var5 = var4 / this.contentWidth * var4;
      IconClickRegion.getRegionId();
      double var7 = this.scrollPosition / this.contentWidth * var4;
      if (this.renderState.isEnabled()) {
         if (Mouse.hasWheel()) {
            int var9 = Mouse.getDWheel();
            if (var9 > 0) {
               this.wheelDelta -= 5.0F;
            }

            if (var9 < 0) {
               this.wheelDelta += 5.0F;
            }
         }

         if (this.wheelDelta > 0.0F) {
            this.wheelDelta--;
         } else if (this.wheelDelta < 0.0F) {
            this.wheelDelta++;
         }
      }

      if (this.isEnabled()) {
         this.scrollPosition = (integer2 - this.dragStartY + this.thumbOffset) / (var4 / this.contentWidth);
      }

      this.scrollPosition = Math.min(Math.max(this.scrollPosition + this.wheelDelta, 0.0F), this.contentWidth - (this.maxY - this.minY));
      Gui.drawRect(this.minX, this.minY, this.maxX, this.maxY, new Color(0, 0, 0, 30).getRGB());
      Gui.drawRect(this.minX, this.minY + var7, this.maxX, this.minY + var7 + var5, this.flags);
      this.setInside(integer1 >= this.minX && integer2 >= this.minY + var7 && integer1 <= this.maxX && integer2 <= this.minY + var7 + var5);
   }

   public float getWidth() {
      return this.scrollPosition;
   }

   @Override
   public void render(int integer1, int integer2, int integer3) {
      if (this.isInside() && integer3 == 0) {
         float var4 = this.maxY - this.minY;
         float var5 = this.scrollPosition / this.contentWidth * var4;
         this.thumbOffset = var5;
         this.dragStartY = integer2;
         this.setEnabled(true);
      }

      super.render(integer1, integer2, integer3);
   }
}
