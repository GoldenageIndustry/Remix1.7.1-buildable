package me.remix.ui.menu;

import java.awt.Color;
import java.io.IOException;
import javax.swing.LookAndFeel;
import javax.swing.UIManager;
import me.remix.alt.AltManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ClientModule;
import me.remix.ui.font.TextRenderState;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.menu.altmanager.AltListPanel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class AltManagerScreen extends GuiScreen {
   public AltManager altManager;
   public static final int PANEL_BORDER_COLOR = -14671840;
   private TextRenderState currentRenderState;
   public static final int PANEL_HIGHLIGHT_COLOR = new Color(-14935012).brighter().getRGB();
   public static final int PANEL_BACKGROUND_COLOR = -14935012;
   private TextRenderState nextRenderState;
   private GuiScreen parentScreen;
   public static AltEntryClickRegion selectedAlt;

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      ScaledResolution var5 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
      Gui.drawRect(0.0, 0.0, var5.getScaledWidth(), var5.getScaledHeight(), -14935012);
      UnicodeFontRenderer var10000 = RemixClientSecurityBootstrap.fontManager.comfortaa18;
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      var10000.drawCenteredString(RemixClientBootstrap.altManager.getStatusMessage(), var5.getScaledWidth() / 2, var5.getScaledHeight() / 2 - 150, -1);
      ClientModule.getDefaultHeight();
      this.currentRenderState.setStyle(integer1, integer2);
   }

   public void setParentScreen(GuiScreen nE) {
      this.parentScreen = nE;
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) throws IOException {
      this.currentRenderState.drawRect(integer1, integer2, integer3);
   }

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      this.currentRenderState.drawCharacter(character, integer);
      if (integer == 1) {
         this.closeRenderState();
      }
   }

   @Override
   public void initGui() {
      ClientModule.getId();
      ScaledResolution var2 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
      if (this.currentRenderState == null) {
         float var10004 = var2.getScaledWidth() / 2 - 200;
         float var10005 = var2.getScaledHeight() / 2 - 120;
         float var10006 = var2.getScaledWidth() / 2 + 200;
         float var10007 = var2.getScaledHeight() / 2 + 120;
         RemixClientBootstrap var10010 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         this.currentRenderState = new AltListPanel(this, var10004, var10005, var10006, var10007, -14671840, 30, RemixClientBootstrap.altManager.getAlts());
      }

      this.currentRenderState
         .setBounds(var2.getScaledWidth() / 2 - 200, var2.getScaledHeight() / 2 - 120, var2.getScaledWidth() / 2 + 200, var2.getScaledHeight() / 2 + 120);
      if (this.nextRenderState != null) {
         this.nextRenderState
            .setBounds(var2.getScaledWidth() / 2 - 200, var2.getScaledHeight() / 2 - 120, var2.getScaledWidth() / 2 + 200, var2.getScaledHeight() / 2 + 120);
      }

      this.currentRenderState.reset();
   }

   public GuiScreen getParentScreen() {
      return this.parentScreen;
   }

   public void closeRenderState() {
      if (this.nextRenderState == null && this.parentScreen != null) {
         Minecraft.getMinecraft().displayGuiScreen(this.parentScreen);
      } else {
         this.switchRenderState(this.nextRenderState);
         this.nextRenderState = null;
      }
   }

   public AltManagerScreen(GuiScreen nE) {
      this.parentScreen = nE;
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.altManager = RemixClientBootstrap.altManager;
   }

   public void switchRenderState(TextRenderState bC) {
      this.nextRenderState = this.currentRenderState;
      this.currentRenderState = bC;
      this.currentRenderState.reset();
   }

   @Override
   public void mouseReleased(int integer1, int integer2, int integer3) {
      this.currentRenderState.mouseClicked(integer1, integer2);
   }

   static {
      LookAndFeel var0 = UIManager.getLookAndFeel();

      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Throwable var2) {
         var0 = null;
      }
   }
}
