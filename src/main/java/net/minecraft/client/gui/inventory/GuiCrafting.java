package net.minecraft.client.gui.inventory;
import java.io.IOException;
import me.remix.client.RemixClientBootstrap;
import me.remix.module.combat.KillAura;
import me.remix.module.combat.TpAura;
import me.remix.module.player.ChestAura;
import net.minecraft.client.gui.GuiButton;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class GuiCrafting extends GuiContainer {
   private static final ResourceLocation craftingTableGuiTextures = new ResourceLocation("textures/gui/container/crafting_table.png");

   public GuiCrafting(InventoryPlayer playerInv, World worldIn) {
      this(playerInv, worldIn, BlockPos.ORIGIN);
   }

   public GuiCrafting(InventoryPlayer playerInv, World worldIn, BlockPos blockPosition) {
      super(new ContainerWorkbench(playerInv, worldIn, blockPosition));
   }

   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      this.fontRendererObj.drawString(I18n.format("container.crafting", new Object[0]), 28, 6, 4210752);
      this.fontRendererObj.drawString(I18n.format("container.inventory", new Object[0]), 8, this.ySize - 96 + 2, 4210752);
   }

   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.getTextureManager().bindTexture(craftingTableGuiTextures);
      int i = (this.width - this.xSize) / 2;
      int j = (this.height - this.ySize) / 2;
      this.drawTexturedModalRect(i, j, 0, 0, this.xSize, this.ySize);
   }

   protected void actionPerformed(GuiButton button) throws IOException {
      if (button.id == 69) { KillAura _ka = RemixClientBootstrap.moduleManager.killAura; if (_ka.isVisible()) _ka.toggle(); }
      if (button.id == 70) { TpAura _ta = RemixClientBootstrap.moduleManager.tpAura; if (_ta.isVisible()) _ta.toggle(); }
      if (button.id == 71) { ChestAura _ca = RemixClientBootstrap.moduleManager.chestAura; if (_ca.isVisible()) _ca.toggle(); }
   }
}