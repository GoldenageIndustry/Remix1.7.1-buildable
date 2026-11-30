package me.remix.ui.menu;

import java.awt.Color;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;

public final class AnimatedMenuButton extends GuiButton {
   protected int hoverOffset;
   protected UnicodeFontRenderer buttonFont = RemixClientSecurityBootstrap.fontManager.roboto19;
   protected static final Color EDGE_COLOR = new Color(-14244261);
   protected static final Color ACCENT_COLOR = new Color(RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());

   @Override
   public void drawButton(Minecraft mT, int integer2, int integer3) {
      if (this.visible) {
         this.hovered = integer2 >= this.xPosition
            && integer3 >= this.yPosition
            && integer2 < this.xPosition + this.width
            && integer3 < this.yPosition + this.height;
         int var5 = this.getHoverState(this.hovered);
         if (var5 != 2) {
            this.hoverOffset--;
            if (this.hoverOffset <= 0) {
               this.hoverOffset = 0;
            }
         } else {
            this.hoverOffset++;
            if (this.hoverOffset >= 4) {
               this.hoverOffset = 4;
            }
         }

         Gui.drawRect(
            this.xPosition + this.hoverOffset, this.yPosition, this.xPosition + this.width - this.hoverOffset, this.yPosition + this.height, 1073741824
         );
         Gui.drawRect(
            this.xPosition + 4 + this.hoverOffset,
            this.yPosition + 2,
            this.xPosition + this.width - 2 - this.hoverOffset,
            this.yPosition + this.height - 2,
            -1895825408
         );
         RenderUtils.drawGradientPolygon(
            this.xPosition + this.hoverOffset, this.yPosition, this.xPosition, this.yPosition + this.height, 1.5F, EDGE_COLOR.getRGB(), ACCENT_COLOR.getRGB()
         );
         Gui.drawRect(this.xPosition, this.yPosition, this.xPosition + this.hoverOffset + 1.5, this.yPosition + this.height, ACCENT_COLOR.darker().getRGB());
         this.buttonFont.drawCenteredString(this.displayString, this.xPosition + this.width / 2, this.yPosition + (this.height - 10) / 2, -1);
      }
   }

   public AnimatedMenuButton(int integer1, int integer2, int integer3, String string) {
      super(integer1, integer2, integer3, string);
   }
}
