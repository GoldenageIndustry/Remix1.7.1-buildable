package net.minecraft.client.gui.inventory;
import java.io.IOException;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.combat.KillAura;
import me.remix.module.combat.TpAura;
import me.remix.module.player.ChestAura;
import net.minecraft.client.gui.GuiButton;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiChest extends GuiContainer {
   private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
   private IInventory upperChestInventory;
   private IInventory lowerChestInventory;
   private int inventoryRows;

   public GuiChest(IInventory upperInv, IInventory lowerInv) {
      super(new ContainerChest(upperInv, lowerInv, Minecraft.getMinecraft().thePlayer));
      this.upperChestInventory = upperInv;
      this.lowerChestInventory = lowerInv;
      this.allowUserInput = false;
      short short1 = 222;
      int i = short1 - 108;
      this.inventoryRows = lowerInv.getSizeInventory() / 9;
      this.ySize = i + this.inventoryRows * 18;
   }

   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      this.fontRendererObj.drawString(this.lowerChestInventory.getDisplayName().getUnformattedText(), 8, 6, 4210752);
      this.fontRendererObj.drawString(this.upperChestInventory.getDisplayName().getUnformattedText(), 8, this.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.getTextureManager().bindTexture(CHEST_GUI_TEXTURE);
      int i = (this.width - this.xSize) / 2;
      int j = (this.height - this.ySize) / 2;
      this.drawTexturedModalRect(i, j, 0, 0, this.xSize, this.inventoryRows * 18 + 17);
      this.drawTexturedModalRect(i, j + this.inventoryRows * 18 + 17, 0, 126, this.xSize, 96);
   }

   public void initGui() {
      super.initGui();
      this.buttonList.add(new GuiButton(69, this.width - 5 - 100, 5, 100, 20, "Disable Aura"));
      this.buttonList.add(new GuiButton(70, this.width - 5 - 100, 25, 100, 20, "Disable TP Aura"));
      this.buttonList.add(new GuiButton(71, this.width - 5 - 100, 45, 100, 20, "Disable Chest Aura"));
      RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ChestAura _ca = RemixClientBootstrap.moduleManager.chestAura;
      if (_ca.isVisible() && _ca.openedChest != null) {
         _ca.openedChests.add(_ca.openedChest);
         this.mc.inGameHasFocus = true;
         this.mc.mouseHelper.grabMouseCursor();
         this.mc.leftClickCounter = 10000;
      }
   }
   public void onGuiClosed() {
      RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ChestAura _ca = RemixClientBootstrap.moduleManager.chestAura;
      if (_ca.isVisible()) {
         _ca.openedChest = null;
         _ca.openDelayStopwatch.reset();
      }
      super.onGuiClosed();
   }
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ChestAura _ca = RemixClientBootstrap.moduleManager.chestAura;
      if (!_ca.isVisible() || !_ca.hideChestSetting.getBooleanValue() || _ca.openedChest == null) {
         super.drawScreen(mouseX, mouseY, partialTicks);
      }
   }
   protected void actionPerformed(GuiButton button) throws IOException {
      if (button.id == 69) { KillAura _ka = RemixClientBootstrap.moduleManager.killAura; if (_ka.isVisible()) _ka.toggle(); }
      if (button.id == 70) { TpAura _ta = RemixClientBootstrap.moduleManager.tpAura; if (_ta.isVisible()) _ta.toggle(); }
      if (button.id == 71) { ChestAura _ca = RemixClientBootstrap.moduleManager.chestAura; if (_ca.isVisible()) _ca.toggle(); }
   }
}