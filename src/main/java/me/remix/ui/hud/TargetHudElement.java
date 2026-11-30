package me.remix.ui.hud;

import java.awt.Color;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.PacketHandler;
import me.remix.module.combat.KillAura;
import me.remix.util.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class TargetHudElement implements PacketHandler {
   private KillAura killAura;
   private static final int BACKGROUND_COLOR = new Color(28, 28, 28).getRGB();

   private void drawPlayerHead(float float1, float float2, int integer3, int integer4, AbstractClientPlayer zH) {
      ResourceLocation var6 = zH.getLocationSkin();
      Minecraft.getMinecraft().getTextureManager().bindTexture(var6);
      GL11.glEnable(3042);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      Gui.drawModalRectWithCustomSizedTexture(float1, float2, 8.0F, 8.0F, 8.0F, 8.0F, integer3 / 2, integer4 / 2, 64.0F, 64.0F);
      GL11.glDisable(3042);
   }

   @Override
   public void render(ScaledResolution qM) {
      if (this.killAura == null) {
         RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         this.killAura = RemixClientBootstrap.moduleManager.killAura;
      }

      EntityLivingBase var3 = this.killAura.targetEntity;
      if (this.killAura.isVisible() && var3 instanceof EntityPlayer) {
         EntityPlayer var4 = (EntityPlayer)var3;
         FontRenderer var5 = MINECRAFT.fontRendererObj;
         String var6 = var3.getName();
         int var7 = -15592942;
         float var8 = qM.getScaledWidth();
         float var9 = qM.getScaledHeight();
         float var10 = var8 / 2.0F;
         float var11 = var9 / 2.0F + 50.0F;
         float var12 = 140.0F;
         float var13 = 50.0F;
         float var14 = 70.0F;
         float var15 = 25.0F;
         float var16 = var10 - 70.0F;
         float var17 = var11 - 25.0F;
         float var18 = var10 + 70.0F;
         float var19 = var11 + 25.0F;
         RenderUtils.drawPartialArc(var16, var17, var18, var19, 0.2F);
         RenderUtils.drawRoundedRectWithSegments(var16, var17, var18, var19, 2.0, BACKGROUND_COLOR, -15592942);
         byte var20 = 5;
         byte var21 = 32;
         float var22 = var16 + 5.0F;
         float var23 = var17 + 5.0F;
         float var24 = var22 + 32.0F;
         float var25 = var23 + 32.0F;
         float var26 = var17 + 5.0F;
         float var27 = var24 + 3.0F;
         var5.drawStringWithShadow(var6, var27, var26, -1);
         Gui.drawRect(var22, var23, var24, var25, 2147483647);
         this.drawPlayerHead(var22 + 1.0F, var23 + 1.0F, 60, 60, (AbstractClientPlayer)var4);
         float var28 = var24 + 3.0F;
         float var29 = var28;
         float var30 = var26 + 11.0F;
         float var31 = var30 + 15.0F;
         ItemStack[] var32 = var4.inventory.armorInventory;
         RenderItem var33 = MINECRAFT.getRenderItem();
         float var34 = 1.0F;
         GL11.glPushMatrix();
         RenderHelper.enableGUIStandardItemLighting();

         for (int var35 = 3; var35 >= 0; var35--) {
            ItemStack var36 = var32[var35];
            Gui.drawRect(var28, var30, var28 + 16.0F, var30 + 16.0F, -13027015);
            RenderUtils.drawRoundedRectFilled(var28 - 1.0F, var30 - 1.0F, var28 + 16.0F + 1.0F, var30 + 16.0F + 1.0F, 1.0, -2147483648);
            if (var36 != null) {
               var33.renderItemIntoGUI(var36, (int)var28, (int)var30);
               var33.renderItemOverlayIntoGUI(var5, var36, (int)var28, (int)var30, "");
            }

            var28 += 19.0F;
         }

         RenderHelper.disableStandardItemLighting();
         GL11.glPopMatrix();
         byte var49 = 5;
         float var50 = this.getRoundedHealth(var3);
         float var37 = 135.0F;
         float var38 = 135.0F * (var50 / var3.getMaxHealth());
         int var39 = this.getHealthColor(var3);
         Gui.drawRect(var16 + 5.0F, var17 + Math.round(40.0F), var18 - 5.0F, var19 - 5.0F, -9892341);
         Gui.drawRect(var16 + 5.0F, var17 + Math.round(40.0F), var16 + var38, var19 - 5.0F, var39);
         if (var38 != 135.0F) {
            Gui.drawRect(var16 + var38 - (var50 != 0.0F ? 1 : 0), var17 + Math.round(40.0F), var16 + var38, var19 - 5.0F, new Color(var39).darker().getRGB());
         }

         float var40 = var18 - 5.0F;
         double var41 = var3.getTotalArmorValue();
         float var43 = var40 - var29;
         double var44 = var43 * (var41 / 20.0);
         Gui.drawRect(var29, var31 + 4.0F, var29 + var43, var31 + 6.0F, -16777092);
         Gui.drawRect(var29, var31 + 4.0F, var29 + var44, var31 + 6.0F, -16776961);
         NetworkPlayerInfo var46 = MINECRAFT.getNetHandler().getPlayerInfo(var6);
         if (var46 != null) {
            String var47 = var46.getResponseTime() + "ms";
            MINECRAFT.ingameGUI.getTabList().drawPing((int)var40, 0, (int)var30 + 2, var46);
            byte var48 = 2;
            GlStateManager.scale(0.5, 0.5, 0.5);
            var5.drawStringWithShadow(var47, (var40 - var5.getStringWidth(var47) / 2) * var48, (var30 + 12.0F) * var48, -1);
            GlStateManager.scale(2.0F, 2.0F, 2.0F);
         }
      }
   }

   private float getRoundedHealth(EntityLivingBase iC) {
      int var2 = (int)Math.ceil(iC.getHealth());
      int var3 = (int)(var2 + 0.5F);
      return var3;
   }

   private int getHealthColor(EntityLivingBase iC) {
      float var2 = iC.getHealth();
      float var3 = iC.getMaxHealth();
      float var4 = Math.max(0.0F, Math.min(var2, var3) / var3);
      return RenderUtils.rgbToInt(var4 / 3.0F, 1.0F, 1.0F) | 0xFF000000;
   }
}
