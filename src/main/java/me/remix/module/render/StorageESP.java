package me.remix.module.render;

import java.awt.Color;
import me.remix.event.EventHandler;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.RenderFillMode;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.enumval.PrePhaseOrdinalLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public class StorageESP extends ToggleableModule {
   private Color enderChestColor;
   public final Setting enderChestSetting;
   private Color chestColor;
   public final Setting furnaceSetting;
   private Color defaultStorageColor;
   private Color trappedChestColor;
   public final Setting chestSetting;
   private Color dropperColor;
   public final Setting trappedChestSetting;
   public final Setting dispenserSetting;
   public final Setting<RenderFillMode> renderModeSetting = new Setting<>("Mode", this, RenderFillMode.LINES);
   private Color furnaceColor;
   public final Setting dropperSetting;

   public static void renderBoundingBox(AxisAlignedBB uk, int integer, RenderFillMode com6) {
      TrajectoryShapeMode.getDecryptionKey();
      GlStateManager.setFogStart(2.0F);
      int var4 = com6 == RenderFillMode.LINES ? 3 : 7;
      float var5 = (integer >> 16 & 0xFF) / 255.0F;
      float var6 = (integer >> 8 & 0xFF) / 255.0F;
      float var7 = (integer & 0xFF) / 255.0F;
      float var8 = (integer >> 24 & 0xFF) / 255.0F;
      GlStateManager.color(var5, var6, var7, var8);
      GlStateManager.begin(3);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.end();
      GlStateManager.begin(3);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.end();
      var8 -= 0.6F;
      GlStateManager.color(var5, var6, var7, var8);
      GlStateManager.begin(var4);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.end();
      GlStateManager.begin(var4);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.end();
      GlStateManager.begin(var4);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.end();
      GlStateManager.begin(var4);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.end();
      GlStateManager.begin(var4);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.end();
      GlStateManager.begin(var4);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
      GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
      GlStateManager.end();
   }

   public static void recreateDepthRenderbuffer(Framebuffer yq) {
      EXTFramebufferObject.glDeleteRenderbuffersEXT(yq.depthBuffer);
      int var1 = EXTFramebufferObject.glGenRenderbuffersEXT();
      EXTFramebufferObject.glBindRenderbufferEXT(36161, var1);
      EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, Minecraft.getMinecraft().displayWidth, Minecraft.getMinecraft().displayHeight);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, var1);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, var1);
   }

   public static void deleteFramebufferDepthBuffer() {
      Framebuffer var0 = Minecraft.getMinecraft().getFramebuffer();
      if (var0 != null && var0.depthBuffer > -1) {
         recreateDepthRenderbuffer(var0);
         var0.depthBuffer = -1;
      }
   }

   public static void applyTileEntityColor(int integer, TileEntity vq) {
      double var2 = (integer >> 16 & 0xFF) / 255.0;
      double var4 = (integer >> 8 & 0xFF) / 255.0;
      double var6 = (integer & 0xFF) / 255.0;
      double var8 = (integer >> 24 & 0xFF) / 255.0;
      GL11.glColor4d(var2, var4, var6, var8);
   }

   public static void restoreRenderState() {
      GlStateManager.resetColor();
      RenderHelper.enableStandardItemLighting();
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.enableColorLogic();
      GlStateManager.enableTexture2D();
      GL11.glDisable(2848);
      GlStateManager.disableBlend();
      GlStateManager.popMatrix();
   }

   private boolean shouldRenderTileEntity(TileEntity vq) {
      return vq instanceof TileEntityChest
            && (
               this.chestSetting.getBooleanValue() && ((TileEntityChest)vq).getChestType() != 1
                  || ((TileEntityChest)vq).getChestType() == 1 && this.trappedChestSetting.getBooleanValue()
            )
         || vq instanceof TileEntityEnderChest && this.enderChestSetting.getBooleanValue()
         || vq instanceof TileEntityFurnace && this.furnaceSetting.getBooleanValue()
         || vq instanceof TileEntityDispenser && this.dispenserSetting.getBooleanValue()
         || vq instanceof TileEntityDropper && this.dropperSetting.getBooleanValue();
   }

   public void renderTileEntity(TileEntity vq) {
      label98: {
         double var3 = vq.getPos().getX() - minecraft.getRenderManager().viewerPosX;
         String var10000 = TrajectoryShapeMode.getDecryptionKey();
         double var5 = vq.getPos().getY() - minecraft.getRenderManager().viewerPosY;
         double var7 = vq.getPos().getZ() - minecraft.getRenderManager().viewerPosZ;
         RenderFillMode var9 = this.renderModeSetting.getModeValue();
         String var2 = var10000;
         boolean var10 = var9 == RenderFillMode.SOLID;
         GlStateManager.pushMatrix();
         GlStateManager.translate(var3, var5, var7);
         if (vq instanceof TileEntityChest) {
            TileEntityChest var11;
            int var16;
            label91: {
               var11 = (TileEntityChest)vq;
               var16 = -9868951;
               if (var11.getChestType() == 1) {
                  var16 = this.trappedChestColor.getRGB();
                  if (var2 != null) {
                     break label91;
                  }
               }

               var16 = this.chestColor.getRGB();
            }

            applyTileEntityColor(var16, vq);
            AxisAlignedBB var13 = null;
            label85:
            if (var11.adjacentChestXPos != null) {
               var13 = new AxisAlignedBB(0.0625, 0.0, 0.0625, 1.9375, 0.875, 0.9375);
               if (var10) {
                  renderSolidBox(var13);
                  if (var2 != null) {
                     break label85;
                  }
               }

               renderBoundingBox(var13, var16, var9);
            } else {
               label83:
               if (var11.adjacentChestZPos != null) {
                  var13 = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 1.9375);
                  if (var10) {
                     renderSolidBox(var13);
                     if (var2 != null) {
                        break label83;
                     }
                  }

                  renderBoundingBox(var13, var16, var9);
               } else {
                  label81:
                  if (var11.adjacentChestXNeg == null && var11.adjacentChestZNeg == null) {
                     var13 = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
                     if (var10) {
                        renderSolidBox(var13);
                        if (var2 != null) {
                           break label81;
                        }
                     }

                     renderBoundingBox(var13, var16, var9);
                  }
               }
            }

            if (var2 != null) {
               break label98;
            }
         }

         if (vq instanceof TileEntityEnderChest) {
            label63: {
               AxisAlignedBB var14 = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
               applyTileEntityColor(this.enderChestColor.getRGB(), vq);
               if (var10) {
                  renderSolidBox(var14);
                  if (var2 != null) {
                     break label63;
                  }
               }

               renderBoundingBox(var14, this.enderChestColor.getRGB(), var9);
            }

            if (var2 != null) {
               break label98;
            }
         }

         AxisAlignedBB var15;
         int var17;
         label56: {
            var15 = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
            var17 = this.defaultStorageColor.getRGB();
            if (vq instanceof TileEntityFurnace) {
               var17 = this.furnaceColor.getRGB();
               if (var2 != null) {
                  break label56;
               }
            }

            if (vq instanceof TileEntityDropper) {
               var17 = this.dropperColor.getRGB();
            }
         }

         applyTileEntityColor(var17, vq);
         if (var10) {
            renderSolidBox(var15);
            if (var2 != null) {
               break label98;
            }
         }

         renderBoundingBox(var15, var17, var9);
      }

      GlStateManager.popMatrix();
   }

   public static void refreshColors() {
      GlStateManager.pushMatrix();
      GlStateManager.enableBlend();
      GL11.glEnable(2848);
      GlStateManager.disableTexture2D();
      GlStateManager.disableColorLogic();
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      RenderHelper.disableStandardItemLighting();
   }

   @EventHandler(mc = WeightedPhasedEventListener.class)
   private void onWorldLoad(WeightedPhasedEventListener hE) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      switch (PrePhaseOrdinalLookup.ORDINAL_LOOKUP[hE.getEventPhase().ordinal()]) {
         case 1:
            RenderFillMode var3 = this.renderModeSetting.getModeValue();
            if (var3 == RenderFillMode.SOLID) {
               deleteFramebufferDepthBuffer();
               refreshColors();
               GL11.glPushAttrib(1048575);
               GlStateManager.blendFunc(770, 771);
               GlStateManager.setFogStart(1.5F);
               GL11.glHint(3154, 4354);
               GL11.glEnable(2960);
               GL11.glClear(1024);
               GL11.glClearStencil(15);
               GL11.glStencilFunc(512, 1, 15);
               GL11.glStencilOp(7681, 7681, 7681);
               GL11.glPolygonMode(1032, 6913);

               for (TileEntity var5 : minecraft.theWorld.tickableTileEntities) {
                  if (this.shouldRenderTileEntity(var5)) {
                     this.renderTileEntity(var5);
                  }

                  if (var2 == null) {
                     break;
                  }
               }

               GL11.glStencilFunc(512, 0, 15);
               GL11.glStencilOp(7681, 7681, 7681);
               GL11.glPolygonMode(1032, 6914);

               for (TileEntity var9 : minecraft.theWorld.tickableTileEntities) {
                  if (this.shouldRenderTileEntity(var9)) {
                     this.renderTileEntity(var9);
                  }

                  if (var2 == null) {
                     break;
                  }
               }

               GL11.glStencilFunc(514, 1, 15);
               GL11.glStencilOp(7680, 7680, 7680);
               GL11.glPolygonMode(1032, 6913);
               GL11.glEnable(10754);
               GlStateManager.doPolygonOffset(1.0F, -1000000.0F);

               for (TileEntity var10 : minecraft.theWorld.tickableTileEntities) {
                  if (this.shouldRenderTileEntity(var10)) {
                     this.renderTileEntity(var10);
                  }

                  if (var2 == null) {
                     break;
                  }
               }

               GlStateManager.doPolygonOffset(1.0F, 1000000.0F);
               GL11.glDisable(10754);
               GL11.glDisable(2960);
               GL11.glDisable(2848);
               GL11.glHint(3154, 4352);
               GL11.glPopAttrib();
               restoreRenderState();
               minecraft.getFramebuffer().bindFramebuffer(true);
               minecraft.getFramebuffer().bindFramebufferTexture();
               if (var2 != null) {
                  return;
               }
            }

            refreshColors();

            for (TileEntity var11 : minecraft.theWorld.tickableTileEntities) {
               if (this.shouldRenderTileEntity(var11)) {
                  this.renderTileEntity(var11);
               }

               if (var2 == null) {
                  break;
               }
            }

            restoreRenderState();
      }
   }

   public StorageESP() {
      super("StorageESP", CategoryPanelState.create(ClientModuleCategory.RENDER));
      this.chestSetting = new Setting("Chest", this, true);
      this.trappedChestSetting = new Setting("TrapChest", this, false);
      this.enderChestSetting = new Setting("EnderChest", this, true);
      this.dispenserSetting = new Setting("Dispenser", this, false);
      this.dropperSetting = new Setting("Dropper", this, false);
      this.furnaceSetting = new Setting("Furnace", this, false);
      this.setVisible(false);
      this.chestColor = new Color(16163608);
      this.enderChestColor = new Color(11409656);
      this.trappedChestColor = new Color(16716306);
      this.defaultStorageColor = new Color(16739103);
      this.dropperColor = new Color(2779898);
      this.furnaceColor = new Color(3487547);
   }

   public static void renderSolidBox(AxisAlignedBB uk) {
      if (uk != null) {
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.maxY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.end();
         GlStateManager.begin(7);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.minZ);
         GlStateManager.translate((float)uk.minX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.translate((float)uk.maxX, (float)uk.minY, (float)uk.maxZ);
         GlStateManager.end();
      }
   }
}
