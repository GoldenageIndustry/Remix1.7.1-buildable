package me.remix.ui.menu;

import java.awt.Color;
import me.remix.alt.ProxyManager;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.util.animation.SmoothVectorAnimation;
import me.remix.util.render.RenderUtils;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCustomTextField;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class RemixLoginScreen extends GuiScreen {
   private static final ResourceLocation USER_TEXTURE = new ResourceLocation("remix/gui/menu/User.png");
   private boolean focused;
   private int spinnerStage;
   private SmoothVectorAnimation panelAnimation;
   protected int spinnerProgress;
   private GuiCustomTextField userIdField;
   private int lastSpinnerTick;
   private SmoothVectorAnimation pageSlideAnimation;
   private ScaledResolution scaledResolution;
   private boolean loginPanelHidden = true;
   private static final ResourceLocation LOGIN_TEXTURE = new ResourceLocation("remix/gui/menu/Login.png");
   private SmoothVectorAnimation titleAnimation;

   @Override
   public void actionPerformed(GuiButton ok) {
      switch (ok.id) {
         case 0:
            try {
               RemixClientSecurityBootstrap.INSTANCE.loadObfuscatedStringTable(this.userIdField.getText());
            } catch (Exception var4) {
               var4.printStackTrace();
            }
            break;
         case 1:
            this.mc.shutdown();
            break;
         case 2:
            this.focused = !this.focused;
            this.updateScreen();
      }
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) {
      try {
         if (!this.loginPanelHidden) {
            super.mouseClicked(integer1, integer2, integer3);
         }

         if (integer1 >= this.width / 2 - 47 - this.pageSlideAnimation.getAnimatedY()
               && integer1 <= this.width / 2 - this.pageSlideAnimation.getAnimatedY()
               && integer2 >= this.height / 2 - 47 - this.pageSlideAnimation.getAnimatedY()
               && integer2 <= this.height / 2 + 47
            || integer1 >= this.width / 2 + this.pageSlideAnimation.getAnimatedY()
               && integer1 <= this.width / 2 + 47 + this.pageSlideAnimation.getAnimatedY()
               && integer2 >= this.height / 2 - 47 - this.pageSlideAnimation.getAnimatedY()
               && integer2 <= this.height / 2 + 47) {
            this.pageSlideAnimation.setTargetValue(new Vector2f(this.loginPanelHidden ? 160.0F : 0.0F, this.height / 4));
            this.panelAnimation.setTargetValue(new Vector2f(this.loginPanelHidden ? 10.0F : 0.0F, 100.0F));
            this.titleAnimation
               .setTargetValue(
                  new Vector2f(
                     0.0F,
                     this.loginPanelHidden
                        ? this.userIdField.yPosition - RemixClientSecurityBootstrap.fontManager.comfortaa24.getFontHeight()
                        : -RemixClientSecurityBootstrap.fontManager.comfortaa24.getFontHeight()
                  )
               );
            this.loginPanelHidden = !this.loginPanelHidden;
         }

         if (!this.loginPanelHidden) {
            this.userIdField.mouseClicked(integer1, integer2, integer3);
         }
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      this.scaledResolution = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
      int var5 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum();
      float var6 = (int)this.pageSlideAnimation.getAnimatedY();
      ProxyManager.getEntities();
      Color var7 = new Color(28, 28, 28);
      Gui.drawRect(0.0, 0.0, this.width, this.height, var7.getRGB());
      float var8 = this.titleAnimation.getAnimatedX();
      if (this.pageSlideAnimation.getTargetValue().x == 160.0F || Math.round(this.pageSlideAnimation.getAnimatedY()) > 0.5) {
         RenderUtils.drawGradientPolygon(
            this.width / 2.0F - var6,
            var8 / 3.0F,
            this.width / 2.0F + var6,
            this.height - var8 / 3.0F,
            2.0F,
            var5,
            var7.darker().getRGB(),
            var7.darker().getRGB()
         );
      }

      float var9 = this.height / 4 + 9;
      float var10 = this.width / 2 - 120 - 5 - 2;
      float var11 = var9 - 5.0F + 26.0F;
      float var12 = this.width / 2 - 120 + 12;
      float var13 = var9 + 40.0F;
      float var14 = var10 - 1.0F;
      float var15 = var9 - 5.0F - 2.0F - 3.0F + 30.0F;
      byte var16 = 23;
      byte var17 = 23;
      byte var18 = 1;
      boolean var19 = true;
      byte var20 = 23;
      if (var19) {
         this.spinnerProgress++;
         if (this.spinnerProgress >= var20) {
            if (this.spinnerStage == 4) {
               this.spinnerStage = 0;
            }

            this.spinnerStage++;
            this.lastSpinnerTick = this.spinnerProgress;
            this.spinnerProgress = 0;
         }

         this.lastSpinnerTick--;
      } else {
         this.spinnerProgress--;
         this.lastSpinnerTick++;
         if (this.spinnerProgress <= 0) {
            this.spinnerProgress = 0;
         }

         if (this.lastSpinnerTick >= 0) {
            this.lastSpinnerTick = 0;
         }

         if (this.spinnerStage == 5) {
            this.spinnerStage = 1;
         }
      }

      Color var21 = new Color(var5);
      RemixClientSecurityBootstrap.fontManager
         .comfortaa24
         .renderString(
            "Remix Login",
            this.width / 2 - RemixClientSecurityBootstrap.fontManager.comfortaa24.getTextWidth("Remix Login") / 2,
            -RemixClientSecurityBootstrap.fontManager.comfortaa24.getFontHeight() - 15.0F + var6 / 4.0F,
            -1
         );
      RemixClientSecurityBootstrap.fontManager.roboto18.renderString("UID", this.width / 2 - 100, this.titleAnimation.getAnimatedX(), 10526880);
      GL11.glPushMatrix();
      GL11.glEnable(3089);
      int[] var22 = new int[]{var21.getRed(), var21.getGreen(), var21.getBlue(), var21.getAlpha()};
      me.remix.util.RenderUtils.drawQuad(this.width / 2.0F + var6, this.height / 2.0F - 47.5F, this.width, this.height / 2.0F + 47.5F);
      me.remix.util.RenderUtils.drawTexturedQuad(LOGIN_TEXTURE, (float)(this.width / 2.0F - 47.5 + var6), this.height / 2 - 47, 190.0F, 190.0F, var22);
      me.remix.util.RenderUtils.drawQuad(0.0F, this.height / 2.0F - 47.5F, this.width / 2.0F - var6, this.height / 2.0F + 47.5F);
      me.remix.util.RenderUtils.drawTexturedQuad(LOGIN_TEXTURE, (float)(this.width / 2.0F - 47.5 - var6), this.height / 2 - 47, 190.0F, 190.0F, var22);
      me.remix.util.RenderUtils.drawQuad(this.width / 2.0F - var6, 0.0F, this.width / 2.0F + var6, this.height);
      RenderUtils.drawCircle(var10, var11, var12 + 2.0F, var13 + 2.0F, 1056964607);
      RenderUtils.drawGradientPolygon(var10 + 2.0F, var11 + 2.0F, var12, var13, 1.5F, var5, var5);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      RenderUtils.drawScaledTexturedRect(
         this.width / 2 - 120 - 4 - RemixClientSecurityBootstrap.fontManager.roboto18.getTextWidth("") / 2.0F - 1.0000095F,
         var9 - 4.0F + 30.0F - 7.0F + 3.0F,
         USER_TEXTURE,
         18,
         18
      );
      switch (this.spinnerStage) {
         case 1:
            RenderUtils.drawCircle(var14, var15 + var16 - this.spinnerProgress, var14 + var18, var15, var5);
            RenderUtils.drawCircle(var14, var15, var14 + this.spinnerProgress, var15 + var18, var5);
            break;
         case 2:
            RenderUtils.drawCircle(var14 + this.spinnerProgress, var15, var14 + var17, var15 + var18, var5);
            RenderUtils.drawCircle(var14 + var17 - var18, var15, var14 + var17, var15 + this.spinnerProgress, var5);
            break;
         case 3:
            RenderUtils.drawCircle(var14 + var17 - var18, var15 + this.spinnerProgress, var14 + var17, var15 + var16, var5);
            RenderUtils.drawCircle(var14 + var17, var15 + var16, var14 + var17 - this.spinnerProgress, var15 + var16 - var18, var5);
            break;
         case 4:
            RenderUtils.drawCircle(var14 + var17 - this.spinnerProgress, var15 + var16, var14, var15 + var16 - var18, var5);
            RenderUtils.drawCircle(var14, var15 + var16, var14 + var18, var15 + var16 - this.spinnerProgress, var5);
      }

      super.drawScreen(integer1, integer2, float3);
      this.userIdField.drawTextBox();
      GL11.glDisable(3089);
      GL11.glPopMatrix();
   }

   @Override
   public void onResize(Minecraft mT, int integer2, int integer3) {
      this.pageSlideAnimation = new SmoothVectorAnimation(10.0F, new Vector2f(0.0F, 0.0F), new Vector2f(0.0F, 0.0F));
      this.panelAnimation = new SmoothVectorAnimation(10.0F, new Vector2f(0.0F, 0.0F), new Vector2f(0.0F, 0.0F));
      this.titleAnimation.setTargetValue(new Vector2f(0.0F, -RemixClientSecurityBootstrap.fontManager.comfortaa24.getFontHeight()));
      this.loginPanelHidden = true;
      super.onResize(mT, integer2, integer3);
   }

   @Override
   public void updateScreen() {
      this.userIdField.updateCursorCounter();
      ScaledResolution var1 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
      if (this.scaledResolution.getScaledHeight() != var1.getScaledHeight() && this.scaledResolution.getScaledWidth() != var1.getScaledWidth()) {
         this.loginPanelHidden = true;
         this.pageSlideAnimation.setTargetValue(new Vector2f(0.0F, 0.0F));
      }

      super.updateScreen();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      String var1 = RemixClientSecurityBootstrap.sessionTokenStore.readToken();
      if (var1 != null) {
         try {
            RemixClientSecurityBootstrap.INSTANCE.loadObfuscatedStringTable(var1);
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }

      this.buttonList.clear();
      this.buttonList.add(new AnimatedMenuButton(0, this.width / 2 - 101, this.height / 4 + 70 + 18, "Login"));
      this.buttonList.add(new AnimatedMenuButton(1, this.width / 2 - 101, this.height / 4 + 92 + 18, "Exit"));
      this.userIdField = new GuiCustomTextField(
         "User ID", this.width / 2 - 100, this.height / 4 + 30, 200, 20, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.userIdField.setFocused(true);
      this.pageSlideAnimation = new SmoothVectorAnimation(10.0F, new Vector2f(0.0F, 0.0F), new Vector2f(0.0F, 0.0F));
      this.panelAnimation = new SmoothVectorAnimation(10.0F, new Vector2f(0.0F, 0.0F), new Vector2f(0.0F, 0.0F));
      this.titleAnimation = new SmoothVectorAnimation(
         10.0F, new Vector2f(0.0F, -20.0F), new Vector2f(0.0F, -RemixClientSecurityBootstrap.fontManager.comfortaa24.getFontHeight())
      );
   }

   public RemixLoginScreen() {
      this.spinnerStage = 1;
      this.focused = true;
   }

   @Override
   public void keyTyped(char character, int integer) {
      ProxyManager.getEntities();
      this.userIdField.textboxKeyTyped(character, integer);
      if (integer == 15) {
         this.userIdField.setFocused(!this.userIdField.isFocused());
      } else if (integer == 28) {
         try {
            RemixClientSecurityBootstrap.INSTANCE.loadObfuscatedStringTable(this.userIdField.getText());
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }
   }
}
