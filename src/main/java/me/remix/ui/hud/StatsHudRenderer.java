package me.remix.ui.hud;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.PacketHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import net.minecraft.block.material.Material;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public final class StatsHudRenderer implements PacketHandler {
   private long timeUpdateDelta;
   private final Setting coordinatesSetting;
   private long previousTimeUpdateMillis;
   private final Setting armorSetting;
   public final Setting serverAddressSetting;
   public final Setting sessionAlgorithmSetting;
   private long lastTimeUpdateMillis;
   private final UnicodeFontRenderer fontRenderer;
   private final Setting fpsSetting;
   private final Setting tpsSetting;

   @EventHandler(mc = DirectionalPacketEntry.class, afS = EventPriority.HIGHEST)
   public void onPacketReceive(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
         if (!MINECRAFT.isIntegratedServerRunning()) {
            if (iq.getPacket() instanceof S03PacketTimeUpdate) {
               this.lastTimeUpdateMillis = System.currentTimeMillis();
               this.timeUpdateDelta = Math.abs(this.previousTimeUpdateMillis - this.lastTimeUpdateMillis);
               this.previousTimeUpdateMillis = this.lastTimeUpdateMillis;
            }
         } else {
            this.timeUpdateDelta = 1000L;
         }
      }
   }

   @Override
   public void render(ScaledResolution qM) {
      boolean var2 = MINECRAFT.currentScreen instanceof GuiChat;
      float var3 = var2 ? 24.5F : 12.0F;
      if (this.coordinatesSetting.getBooleanValue() || this.fpsSetting.getBooleanValue() || this.tpsSetting.getBooleanValue()) {
         String var4 = this.getStatsText();
         this.fontRenderer
            .drawStringAt(var4, 3.0, qM.getScaledHeight() - (var2 && ((GuiChat)MINECRAFT.currentScreen).apr != null ? var3 + 12.0F : var3), -1);
      }

      if (this.armorSetting.getBooleanValue()) {
         this.renderArmorHud(qM);
      }

      if (this.serverAddressSetting.getBooleanValue() || this.sessionAlgorithmSetting.getBooleanValue()) {
         StringBuilder var6 = new StringBuilder();
         if (this.sessionAlgorithmSetting.getBooleanValue()) {
            var6.append("§7");
            var6.append(
               RemixClientSecurityBootstrap.INSTANCE
                  .getTuple()
                  .getSecurityPermissionEntry()
                  .getSecurityContext()
                  .getResolverContext()
                  .getCipherKeySpec()
                  .getAlgorithm()
            );
         }

         if (this.sessionAlgorithmSetting.getBooleanValue() && this.serverAddressSetting.getBooleanValue()) {
            var6.append(" - ");
         }

         if (this.serverAddressSetting.getBooleanValue()) {
            var6.append("§f");
            var6.append(this.getServerAddressText());
         }

         String var5 = var6.toString();
         this.fontRenderer.drawStringAt(var5, qM.getScaledWidth() - this.fontRenderer.getTextWidth(var5) - 3, qM.getScaledHeight() - var3, -1);
      }
   }

   public StatsHudRenderer(Setting aA1, Setting aA2, Setting aA3, Setting aA4, Setting aA5, Setting aA6, UnicodeFontRenderer da) {
      this.coordinatesSetting = aA1;
      this.fpsSetting = aA2;
      this.tpsSetting = aA3;
      this.armorSetting = aA4;
      this.serverAddressSetting = aA5;
      this.sessionAlgorithmSetting = aA6;
      this.fontRenderer = da;
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   private String getServerAddressText() {
      return MINECRAFT.getNetHandler() != null && MINECRAFT.getCurrentServerData() != null && !MINECRAFT.getNetHandler().getNetworkManager().isLocalChannel()
         ? MINECRAFT.getCurrentServerData().gameVersion
         : "Offline";
   }

   private String getStatsText() {
      EntityPlayerSP var1 = MINECRAFT.thePlayer;
      int var2 = MathHelper.floor_double(var1.posX);
      int var3 = MathHelper.floor_double(var1.posY);
      int var4 = MathHelper.floor_double(var1.posZ);
      String var5 = this.coordinatesSetting.getBooleanValue() ? String.format("XYZ: §7 %s, %s, %s  ", var2, var3, var4) : "";
      String var6 = this.fpsSetting.getBooleanValue() ? String.format("§fFPS: §7 %s  ", MINECRAFT.debug.split(" ")[0]) : "";
      double var7 = this.timeUpdateDelta <= 0L ? 1.0 : this.timeUpdateDelta;
      long var10000 = Math.round(20.0 * var7 / 1000.0);
      long var9 = Math.min(var10000, 20L);
      String var11 = this.tpsSetting.getBooleanValue() ? String.format("§fTPS: §7 %s", var9) : "";
      return var5 + var6 + var11;
   }

   public void renderArmorHud(ScaledResolution qM) {
      if (MINECRAFT.playerController.isNotCreative()) {
         EntityPlayerSP var3 = MINECRAFT.thePlayer;
         FontRenderer var4 = MINECRAFT.fontRendererObj;
         ItemStack[] var5 = var3.inventory.armorInventory;
         RenderItem var6 = MINECRAFT.getRenderItem();
         int var7 = qM.getScaledHeight() - (var3.isInsideOfMaterial(Material.water) ? 65 : 55);
         byte var8 = 15;
         GL11.glPushMatrix();
         RenderHelper.enableGUIStandardItemLighting();

         for (int var9 = 3; var9 >= 0; var9--) {
            ItemStack var10 = var5[var9];
            if (var10 != null) {
               var6.renderItemIntoGUI(var10, qM.getScaledWidth() / 2 + var8, var7);
               var6.renderItemOverlayIntoGUI(var4, var10, qM.getScaledWidth() / 2 + var8, var7, "");
               var8 = (byte)(var8 + 18);
            }
         }

         RenderHelper.disableStandardItemLighting();
         GL11.glPopMatrix();
      }
   }
}
