package me.remix.ui.clickgui;

import java.awt.Color;
import me.remix.util.BoundingArea;
import me.remix.util.MathUtils;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Mouse;

public final class VerticalScrollbarArea extends BoundingArea {
   private boolean dragging;
   public double lastScrollDelta;
   public double contentLength;
   private int thumbColor;
   private double dragOffset;
   public double scrollOffset;

   @Override
   public boolean containsBlock(int integer1, int integer2) {
      return MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, this.maxX, integer1, integer2);
   }

   public double getScrollOffset() {
      double var1 = 1.0 / this.maxX * this.contentLength;
      return this.lastScrollDelta * var1;
   }

   public void setContentLength(double double1) {
      this.scrollOffset = this.scrollOffset * (1.0 / double1 * this.contentLength);
      this.contentLength = double1;
   }

   public void setScrollOffset(double double1) {
      this.maxX = double1;
   }

   @Override
   public void render(int integer1, int integer2) {
      double var4 = 1.0 / this.contentLength * this.maxX;
      BoundingArea.getName();
      double var6 = this.maxX * var4;
      byte var8 = 0;
      if (Mouse.hasWheel()) {
         int var9 = Mouse.getDWheel();
         if (var9 > 0) {
            var8 = -5;
         } else if (var9 < 0) {
            var8 = 5;
         }
      }

      double var13 = this.scrollOffset;
      if (this.dragging) {
         this.scrollOffset = integer2 - this.minZ - this.dragOffset;
      }

      this.scrollOffset = Math.max(Math.min(this.scrollOffset + var8, this.maxX - var6), 0.0);
      this.lastScrollDelta = this.scrollOffset - var13;
      if (this.contentLength > this.maxX) {
         Gui.drawRect(this.minX, this.minZ, this.minX + this.maxZ, this.minZ + this.maxX, 536870912);
         double var11 = this.minZ + this.scrollOffset;
         Gui.drawRect(this.minX, var11, this.minX + this.maxZ, var11 + var6, this.thumbColor);
      }
   }

   @Override
   public boolean handleMouse(int integer1, int integer2, int integer3) {
      if (integer3 == 0) {
         boolean var4 = MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, this.maxX, integer1, integer2);
         if (var4) {
            this.dragging = true;
            this.dragOffset = integer2 - this.minZ - this.scrollOffset;
         }

         return var4;
      } else {
         return false;
      }
   }

   @Override
   public boolean handleClick(int integer1, int integer2, int integer3) {
      boolean var4 = integer3 == 0;
      if (var4) {
         this.dragging = false;
      }

      return var4;
   }

   public VerticalScrollbarArea(int integer, double double2, double double3, double double4, double double5, double double6) {
      super(double2, double3, double4, double5);
      BoundingArea.getName();
      this.thumbColor = new Color(integer).darker().getRGB();
      this.contentLength = double6;
   }

   public boolean isDragging() {
      return this.dragging;
   }
}
