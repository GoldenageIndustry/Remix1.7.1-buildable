package me.remix.ui.menu;

import java.awt.Color;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.opengl.GL11;

public final class AccentAnimatedMenuButton extends GuiButton {
   private Color accentColor;
   private int hoverInset;
   private UnicodeFontRenderer fontRenderer = RemixClientSecurityBootstrap.fontManager.roboto21;

   @Override
   public void drawButton(Minecraft mT, int integer2, int integer3) {
      if (this.visible) {
         this.hovered = integer2 >= this.xPosition
            && integer3 >= this.yPosition
            && integer2 < this.xPosition + this.width
            && integer3 < this.yPosition + this.height;
         boolean var5 = this.enabled;
         int var6 = var5 ? this.accentColor.getRGB() : -907757;
         if (!this.hovered) {
            this.hoverInset--;
            if (this.hoverInset <= 0) {
               this.hoverInset = 0;
            }

            Gui.drawRect(
               this.xPosition + this.hoverInset, this.yPosition, this.xPosition + this.width - this.hoverInset, this.yPosition + this.height, 1073741824
            );
         } else {
            this.hoverInset++;
            if (this.hoverInset >= 3) {
               this.hoverInset = 3;
            }

            Gui.drawRect(
               this.xPosition + this.hoverInset, this.yPosition, this.xPosition + this.width - this.hoverInset, this.yPosition + this.height, 1056964607
            );
         }

         Gui.drawRect(
            this.xPosition + 4 + this.hoverInset,
            this.yPosition + 2,
            this.xPosition + this.width - 2 - this.hoverInset,
            this.yPosition + this.height - 2,
            -1895825408
         );
         RenderUtils.drawGradientPolygon(
            this.xPosition + this.hoverInset, this.yPosition, this.xPosition - this.hoverInset, this.yPosition + this.height, 1.5F, var6 + 500, var6
         );
         this.mouseDragged(mT, integer2, integer3);
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         this.fontRenderer
            .drawCenteredString(this.displayString, this.xPosition + this.width / 2, this.yPosition + (this.height - 8) / 2, var5 ? -1052689 : -4210753);
      }
   }

   public AccentAnimatedMenuButton(int integer1, int integer2, int integer3, String string) {
      super(integer1, integer2, integer3, 200, 20, string);
      this.accentColor = new Color(RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());
   }

   public AccentAnimatedMenuButton(int integer1, int integer2, int integer3, int integer4, int integer5, String string) {
      super(integer1, integer2, integer3, integer4, integer5, string);
      this.accentColor = new Color(RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());
   }
}
