package net.minecraft.client.gui;

import me.remix.util.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public final class GuiIconButton extends GuiButton {
   private int iconHeight;
   private int iconWidth;
   private final ResourceLocation iconResource;

   @Override
   public void drawButton(Minecraft mT, int integer2, int integer3) {
      this.hovered = integer2 >= this.xPosition - this.width
         && integer3 >= this.yPosition - this.height
         && integer2 <= this.xPosition + this.width
         && integer3 <= this.yPosition + this.height;
      RenderUtils.drawScaledTexture(
         this.iconResource,
         this.xPosition + this.width - this.iconWidth / 2,
         this.yPosition + this.height - this.iconHeight / 2,
         this.iconWidth,
         this.iconHeight
      );
   }

   public GuiIconButton(int integer1, int integer2, int integer3, int integer4, int integer5, int integer6, int integer7, ResourceLocation vv) {
      super(integer1, integer2, integer3, integer4, integer5, "");
      this.iconResource = vv;
      this.iconWidth = integer6;
      this.iconHeight = integer7;
   }

   public GuiIconButton(int integer1, int integer2, int integer3, ResourceLocation vv) {
      super(integer1, integer2, integer3, "");
      this.iconResource = vv;
      this.iconWidth = 20;
      this.iconHeight = 25;
   }
}
