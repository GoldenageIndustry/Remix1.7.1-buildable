package me.remix.ui.menu;

import java.awt.Color;
import me.remix.util.RenderUtils;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import xyz.vladymyr.velix.security.reflection.StaticFieldAccessor;

class MenuCircleButton {
   private float x;
   private ResourceLocation iconTexture;
   private boolean hovered;
   private float height;
   private float hoverAnimation;
   private float width;
   private float y;
   final GuiRemixMainMenu parentScreen;
   private GuiScreen targetScreen;

   MenuCircleButton(GuiRemixMainMenu dT, String string, GuiScreen nE, int integer4, int integer5, int integer6, int integer7) {
      this.parentScreen = dT;
      this.targetScreen = nE;
      this.x = integer4;
      this.y = integer5;
      this.width = integer6;
      this.height = integer7;
      this.iconTexture = new ResourceLocation("remix/gui/menu/" + string + ".png");
   }

   public void render(int integer1, int integer2) {
      this.hovered = integer1 >= this.x - this.width / 2.0F
         && integer2 >= this.y - this.height / 2.0F
         && integer1 <= this.x + this.width / 2.0F
         && integer2 <= this.y + this.height / 2.0F;
      this.hoverAnimation = Math.max(Math.min(this.hoverAnimation + (this.hovered ? 0.2F : -0.2F), 1.0F), 0.0F);
      RenderUtils.drawCircleF(
         this.x + this.width / 4.0F,
         this.y + this.width / 4.0F,
         this.width / 2.0F - 5.0F + this.hoverAnimation,
         GuiRemixMainMenu.getClient(this.parentScreen).getTuple().getIdentifierChecksum()
      );
      RenderUtils.drawCircleF(
         this.x + this.width / 4.0F, this.y + this.width / 4.0F, this.width / 2.0F - 6.0F + this.hoverAnimation, new Color(28, 28, 28).getRGB()
      );
      RenderUtils.drawScaledTexture(this.iconTexture, this.x, this.y, this.width, this.height);
   }

   public void onClick() {
      if (this.hovered) {
         if (this.targetScreen != null) {
            GuiRemixMainMenu.createExpandAnimation(this.parentScreen).setTargetValue(new Vector2f(0.0F, 0.0F));
            GuiRemixMainMenu.createSingleplayerButton(this.parentScreen).displayGuiScreen(this.targetScreen);
         } else {
            GuiRemixMainMenu.createMultiplayerButton(this.parentScreen).shutdown();
         }
      }
   }

   public void setY(float float1) {
      this.x = float1;
   }

   public boolean isHovered() {
      return this.hovered;
   }

   public void setX(float float1) {
      this.y = float1;
   }
}
