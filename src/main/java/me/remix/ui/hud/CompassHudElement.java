package me.remix.ui.hud;


import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import me.remix.event.PacketHandler;
import me.remix.setting.Setting;
import me.remix.ui.hud.element.WatermarkHudElement;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public final class CompassHudElement implements PacketHandler {
   private String cardinalDirection = "c";
   private float zLevel;
   private final Setting hud;
   private int compassTextureIndex = 1;

   @Override
   public void render(ScaledResolution qM) {
      WatermarkHudElement.isVisible();
      int var3 = MathHelper.floor_double(MINECRAFT.thePlayer.rotationYaw * 256.0F / 360.0F - 0.5) & 0xFF;
      int var4 = this.getCenteredX(qM, 1, BossStatus.bossName != null && BossStatus.statusBarTime > 0 ? 42 : 12);
      int var5 = this.getCenteredX(qM, 65);
      MINECRAFT.getTextureManager().bindTexture(new ResourceLocation("remix/Compass.png"));
      this.compassTextureIndex = (int)this.hud.getNumberValue();
      if (var3 < 128) {
         this.drawTexturedRect(var5, var4, var3, this.compassTextureIndex * 24, 65, 12, this.zLevel);
      } else {
         this.drawTexturedRect(var5, var4, var3 - 128, this.compassTextureIndex * 24 + 12, 65, 12, this.zLevel);
      }

      MINECRAFT.fontRendererObj.drawString("§" + this.cardinalDirection.toLowerCase() + "|", var5 + 32, var4 + 1, 16777215);
      MINECRAFT.fontRendererObj.drawString("§" + this.cardinalDirection.toLowerCase() + "|§r", var5 + 32, var4 + 5, 16777215);
      RenderUtils.drawRoundedRectFilled(var5 - 1, var4 - 1, var5 + 65.0 + 1.0, var4 + 12.0 + 1.0, 1.0, -3092272);
   }

   private int getCenteredX(ScaledResolution qM, int integer) {
      return qM.getScaledWidth() / 2 - integer / 2;
   }

   private void drawTexturedRect(int integer1, int integer2, int integer3, int integer4, int integer5, int integer6, float float7) {
      float var8 = 0.00390625F;
      float var9 = 0.00390625F;
      Tessellator var10 = Tessellator.getInstance();
      WorldRenderer var11 = var10.getWorldRenderer();
      var11.begin(7, DefaultVertexFormats.POSITION_TEX);
      var11.pos(integer1, integer2 + integer6, float7).tex(integer3 * var8, (integer4 + integer6) * var9).endVertex();
      var11.pos(integer1 + integer5, integer2 + integer6, float7).tex((integer3 + integer5) * var8, (integer4 + integer6) * var9).endVertex();
      var11.pos(integer1 + integer5, integer2, float7).tex((integer3 + integer5) * var8, integer4 * var9).endVertex();
      var11.pos(integer1, integer2, float7).tex(integer3 * var8, integer4 * var9).endVertex();
      var10.draw();
   }

   private int getCenteredX(ScaledResolution qM, int integer2, int integer3) {
      return integer2 * integer3 / 2;
   }

   public CompassHudElement(Setting aA) {
      this.zLevel = -100.0F;
      this.hud = aA;
   }
}
