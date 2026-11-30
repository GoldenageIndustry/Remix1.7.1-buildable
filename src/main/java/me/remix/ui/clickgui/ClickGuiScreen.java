package me.remix.ui.clickgui;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ClickGuiConfigStore;
import me.remix.module.ClientModuleCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public final class ClickGuiScreen extends GuiScreen {
   public static int guiScaleFactor = 2;
   private int dragStartY;
   private int previousGuiScaleSetting;
   private double lastMouseX;
   private boolean draggingSelection;
   private double lastMouseY;
   private final List<CategoryPanelArea> selectedPanels;
   private int dragStartX;
   private int lastGuiScaleSetting;
   private final List<CategoryPanelArea> panels = new ArrayList<>();

   @Override
   public void updateScreen() {
      int var1 = this.mc.gameSettings.guiScale;
      if (this.lastGuiScaleSetting != var1) {
         this.previousGuiScaleSetting = this.lastGuiScaleSetting;
         this.lastGuiScaleSetting = var1;
         ScaledResolution var2 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
         guiScaleFactor = var2.getScaleFactor();
      }

      super.updateScreen();
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      for (CategoryPanelArea var5 : this.panels) {
         if (var5.handleKeyPress(integer)) {
            return;
         }
      }

      super.keyTyped(character, integer);
   }

   @Override
   public void onGuiClosed() {
      if (this.mc.entityRenderer.theShaderGroup != null) {
         this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         this.mc.entityRenderer.theShaderGroup = null;
      }

      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(ClickGuiConfigStore.class);
   }

   @Override
   public void initGui() {
      if (OpenGlHelper.shadersSupported && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(new ResourceLocation("shaders/post/blur.json"));
      }

      this.buttonList.add(new GuiButton(1, 5, 100, 55, 20, "Reset Gui"));
   }

   public List<CategoryPanelArea> getPanels() {
      return this.panels;
   }

   @Override
   public void actionPerformed(GuiButton ok) throws IOException {
      if (ok.enabled && ok.id == 1) {
         this.panels.clear();
         this.initializePanels();
      }
   }

   public void initializePanels() {
      double var2 = 25.0;
      double var4 = 120.0;
      double var6 = 20.0;

      for (ClientModuleCategory var11 : ClientModuleCategory.values()) {
         if (var11 != ClientModuleCategory.WORLD) {
            this.createPanel(var4, var6, var11);
            var6 += 25.0;
         }
      }
   }

   @Override
   public void onResize(Minecraft mT, int integer2, int integer3) {
      ScaledResolution var4 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
      guiScaleFactor = var4.getScaleFactor();
      super.onResize(mT, integer2, integer3);
   }

   @Override
   public void mouseReleased(int integer1, int integer2, int integer3) {
      double var5 = 2.0 / guiScaleFactor;
      integer1 = (int)(integer1 / var5);
      integer2 = (int)(integer2 / var5);

      for (CategoryPanelArea var8 : this.panels) {
         if (var8.handleClick(integer1, integer2, integer3)) {
            break;
         }
      }

      if (this.draggingSelection) {
         if (integer1 == this.dragStartX && integer2 == this.dragStartY && !this.selectedPanels.isEmpty()) {
            this.selectedPanels.clear();
         }

         this.draggingSelection = false;
      }
   }

   public ClickGuiScreen() {
      this.selectedPanels = new ArrayList<>();
      this.lastGuiScaleSetting = this.mc.gameSettings.guiScale;
      this.previousGuiScaleSetting = -1;
      this.initializePanels();
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      double var5 = 2.0 / guiScaleFactor;
      integer1 = (int)(integer1 / var5);
      integer2 = (int)(integer2 / var5);
      GlStateManager.pushMatrix();
      GlStateManager.scale(var5, var5, 1.0);
      if (!this.selectedPanels.isEmpty() && this.draggingSelection) {
         for (CategoryPanelArea var8 : this.selectedPanels) {
            var8.setBounds(integer1 - this.lastMouseX, integer2 - this.lastMouseY);
         }
      }

      for (int var11 = this.panels.size() - 1; var11 >= 0; var11--) {
         CategoryPanelArea var14 = this.panels.get(var11);
         var14.render(integer1, integer2);
      }

      for (CategoryPanelArea var15 : this.selectedPanels) {
         Gui.drawRect(var15.minX, var15.minZ, var15.minX + var15.maxZ, var15.minZ + 20.0, new Color(0, 0, 0, 50).getRGB());
      }

      this.lastMouseX = integer1;
      this.lastMouseY = integer2;

      for (GuiButton var16 : this.buttonList) {
         var16.drawButton(this.mc, integer1, integer2);
      }

      GlStateManager.popMatrix();
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) throws IOException {
      double var5 = 2.0 / guiScaleFactor;
      integer1 = (int)(integer1 / var5);
      integer2 = (int)(integer2 / var5);
      super.mouseClicked(integer1, integer2, integer3);

      for (CategoryPanelArea var8 : this.panels) {
         if (Keyboard.isKeyDown(29) && var8.containsBlock(integer1, integer2) && integer3 == 0) {
            if (this.selectedPanels.contains(var8)) {
               this.selectedPanels.remove(var8);
            } else {
               this.selectedPanels.add(var8);
            }

            return;
         }

         if (var8.handleMouse(integer1, integer2, integer3)) {
            this.draggingSelection = false;
            return;
         }
      }

      if (!this.selectedPanels.isEmpty()) {
         this.draggingSelection = true;
         this.dragStartX = integer1;
         this.dragStartY = integer2;
      }
   }

   public CategoryPanelArea createPanel(double double1, double double2, ClientModuleCategory eM) {
      CategoryPanelArea var6 = new CategoryPanelArea(double1, double2, 100.0, 240.0, eM);
      this.panels.add(var6);
      return var6;
   }
}
