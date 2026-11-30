package me.remix.ui.menu;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.remix.alt.ProxyManager;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.RenderUtils;
import me.remix.util.animation.SmoothVectorAnimation;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class GuiRemixMainMenu extends GuiScreen {
   private final int backgroundColor;
   private List<MenuCircleButton> circleButtons;
   private SmoothVectorAnimation expandAnimation;
   public static boolean LOGO_ANIMATION_ENABLED;
   private final ResourceLocation logoTexture = new ResourceLocation("remix/gui/menu/Logo.png");
   private static List<String> SPLASH_TEXTS;
   private boolean menuExpanded;
   public static boolean INITIALIZED;
   private final RemixClientSecurityBootstrap client;

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      if (integer != 0 && integer != 1) {
         super.keyTyped(character, integer);
      }
   }

   static Minecraft createMultiplayerButton(GuiRemixMainMenu dT) {
      return dT.mc;
   }

   static RemixClientSecurityBootstrap getClient(GuiRemixMainMenu dT) {
      return dT.client;
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      ProxyManager.getEntities();
      String var5 = "Ayo bitch, what's up hello";
      UnicodeFontRenderer var6 = RemixClientSecurityBootstrap.fontManager.comfortaa24;
      Color var7 = new Color(this.client.getTuple().getIdentifierChecksum());
      float var8 = this.expandAnimation.getAnimatedY();
      if (var8 < 0.5) {
         var8 = 0.0F;
      }

      Gui.drawRect(0.0, 0.0, this.width, this.height, this.backgroundColor);
      Gui.drawRect(
         this.width / 2.0 - var8, this.height / 2.0F + 44.0F, this.width / 2.0 + var8, this.height / 2.0 + 46.5, this.client.getTuple().getIdentifierChecksum()
      );
      Gui.drawRect(
         this.width / 2.0 - var8, this.height / 2.0F - 44.0F, this.width / 2.0 + var8, this.height / 2.0 - 46.5, this.client.getTuple().getIdentifierChecksum()
      );
      var6.renderString(
         "Ayo bitch, what's up hello",
         this.width / 2.0F - var6.getTextWidth("Ayo bitch, what's up hello") / 2.0F,
         this.height - var6.getFontHeight() - 5.0F + 40.0F - var8 / 4.0F,
         -1
      );
      GL11.glPushMatrix();
      GL11.glEnable(3089);
      RenderUtils.drawQuad(this.width / 2.0F + var8, this.height / 2.0F - 47.5F, this.width, this.height / 2.0F + 47.5F);
      RenderUtils.drawTexturedQuad(
         this.logoTexture,
         this.width / 2.0 - 47.5 + var8,
         this.height / 2 - 47,
         190.0F,
         190.0F,
         new int[]{var7.getRed(), var7.getGreen(), var7.getBlue(), var7.getAlpha()}
      );
      RenderUtils.drawQuad(0.0F, this.height / 2.0F - 47.5F, this.width / 2.0F - var8, this.height / 2.0F + 47.5F);
      RenderUtils.drawTexturedQuad(
         this.logoTexture,
         this.width / 2.0 - 47.5 - var8,
         this.height / 2.0 - 47.0,
         190.0F,
         190.0F,
         new int[]{var7.getRed(), var7.getGreen(), var7.getBlue(), var7.getAlpha()}
      );
      RenderUtils.drawQuad(this.width / 2.0F - var8, this.height / 2.0F - 47.5F, this.width / 2.0F + var8, this.height / 2.0F + 47.5F);

      for (MenuCircleButton var10 : this.circleButtons) {
         var10.render(integer1, integer2);
      }

      GL11.glDisable(3089);
      GL11.glPopMatrix();
      super.drawScreen(integer1, integer2, float3);
   }

   static SmoothVectorAnimation createExpandAnimation(GuiRemixMainMenu dT) {
      return dT.expandAnimation;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.circleButtons = new ArrayList<>();
      this.circleButtons.add(new MenuCircleButton(this, "Singleplayer", new GuiSelectWorld(this), 0, 0, 50, 50));
      this.circleButtons.add(new MenuCircleButton(this, "Multiplayer", new GuiMultiplayer(this), 0, 0, 50, 50));
      ProxyManager.getEntities();
      this.circleButtons.add(new MenuCircleButton(this, "Settings", new GuiOptions(this, this.mc.gameSettings), 0, 0, 50, 50));
      this.circleButtons.add(new MenuCircleButton(this, "Accounts", new GuiAltManager(this), 0, 0, 50, 50));
      this.circleButtons.add(new MenuCircleButton(this, "Exit", null, 0, 0, 50, 50));
      this.expandAnimation = new SmoothVectorAnimation(10.0F, new Vector2f(0.0F, 0.0F), new Vector2f(0.0F, 0.0F));
      float var2 = this.width / 2.0F - 132.0F;

      for (MenuCircleButton var4 : this.circleButtons) {
         var4.setY(var2);
         var4.setX(this.height / 2.0F - 12.0F);
         var2 += 60.0F;
      }
   }

   public GuiRemixMainMenu(RemixClientSecurityBootstrap if1) {
      this.backgroundColor = new Color(28, 28, 28).getRGB();
      this.client = if1;
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) {
      ProxyManager.getEntities();
      byte var5 = 47;
      boolean var6 = integer1 >= this.width / 2 - 47 - this.expandAnimation.getAnimatedY()
         && integer1 <= this.width / 2 - this.expandAnimation.getAnimatedY()
         && integer2 >= this.height / 2 - 47 - this.expandAnimation.getAnimatedY()
         && integer2 <= this.height / 2 + 47;
      boolean var7 = integer1 >= this.width / 2 + this.expandAnimation.getAnimatedY()
         && integer1 <= this.width / 2 + 47 + this.expandAnimation.getAnimatedY()
         && integer2 >= this.height / 2 - 47 - this.expandAnimation.getAnimatedY()
         && integer2 <= this.height / 2 + 47;
      if (!var6 && !var7) {
         for (MenuCircleButton var9 : this.circleButtons) {
            if (integer1 >= this.width / 2 - (int)this.expandAnimation.getAnimatedY()
               && integer2 >= this.height / 2 - 47
               && integer1 <= this.width / 2 + (int)this.expandAnimation.getAnimatedY()
               && integer2 <= this.height / 2 + 47
               && var9.isHovered()) {
               var9.onClick();
            }
         }
      } else {
         this.menuExpanded = !this.menuExpanded;
         this.expandAnimation.setTargetValue(new Vector2f(this.menuExpanded ? 160.0F : 0.0F, 0.0F));
      }
   }

   static Minecraft createSingleplayerButton(GuiRemixMainMenu dT) {
      return dT.mc;
   }
}
