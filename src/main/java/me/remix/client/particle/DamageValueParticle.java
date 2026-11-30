package me.remix.client.particle;

import me.remix.util.Stopwatch;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public final class DamageValueParticle extends EntityFX {
   protected static final float DEFAULT_PARTICLE_GRAVITY = 0.1F;
   protected float textScale;
   private final int textColor;
   protected boolean useDepthTest = true;
   protected boolean scaleIncreasing = true;
   protected static final float DEFAULT_PARTICLE_SCALE = 3.0F;
   protected static final int DEFAULT_MAX_AGE = 12;
   protected static final double MAX_RENDER_DISTANCE = 1.5;
   protected String damageText;

   public DamageValueParticle(
      String string, int integer, World xd, double double4, double double5, double double6, double double7, double double8, double double9
   ) {
      super(xd, double4, double5, double6, double7, double8, double9);
      this.textScale = 1.0F;
      this.particleTextureJitterX = 0.0F;
      this.particleTextureJitterY = 0.0F;
      this.particleGravity = 0.1F;
      this.particleScale = 3.0F;
      this.particleMaxAge = 12;
      this.damageText = string;
      this.textColor = integer;
   }

   @Override
   public void renderParticle(WorldRenderer tI, Entity gL, float float3, float float4, float float5, float float6, float float7, float float8) {
      float var10 = -Minecraft.getMinecraft().thePlayer.rotationYaw;
      Stopwatch.getHistory();
      float var11 = Minecraft.getMinecraft().thePlayer.rotationPitch;
      float var12 = (float)(this.prevPosX + (this.posX - this.prevPosX) * float3 - interpPosX);
      float var13 = (float)(this.prevPosY + (this.posY - this.prevPosY) * float4 - interpPosY);
      float var14 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * float5 - interpPosZ);
      GL11.glPushMatrix();
      if (this.useDepthTest) {
         GL11.glDepthFunc(519);
      } else {
         GL11.glDepthFunc(515);
      }

      GL11.glTranslatef(var12, var13, var14);
      GL11.glRotatef(var10, 0.0F, 1.0F, 0.0F);
      GL11.glRotatef(var11, 1.0F, 0.0F, 0.0F);
      GL11.glScalef(-1.0F, -1.0F, 1.0F);
      GL11.glScaled(this.particleScale * 0.008, this.particleScale * 0.008, this.particleScale * 0.008);
      GL11.glScaled(this.textScale, this.textScale, this.textScale);
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 0.003662109F);
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDepthMask(true);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDisable(2896);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glEnable(3008);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      FontRenderer var15 = Minecraft.getMinecraft().fontRendererObj;
      var15.drawStringWithShadow(
         this.damageText,
         -MathHelper.floor_float(var15.getStringWidth(this.damageText) / 2.0F) + 1,
         -MathHelper.floor_float(var15.FONT_HEIGHT / 2.0F) + 1,
         this.textColor
      );
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glDepthFunc(515);
      GL11.glPopMatrix();
      if (this.scaleIncreasing) {
         this.particleScale *= 1.08F;
         if (this.particleScale > 6.300000000000001) {
            this.scaleIncreasing = false;
         }
      } else {
         this.particleScale *= 0.96F;
      }
   }

   public DamageValueParticle(double double1, World xd, double double3, double double4, double double5, double double6, double double7, double double8) {
      super(xd, double3, double4, double5, double6, double7, double8);
      this.textScale = 1.0F;
      this.particleTextureJitterX = 0.0F;
      this.particleTextureJitterY = 0.0F;
      this.particleGravity = 0.1F;
      this.particleScale = 3.0F;
      this.particleMaxAge = 12;
      this.textColor = double1 < 0.0 ? -11141291 : -43691;
      this.damageText = Double.toString(Math.abs(double1));
   }

   @Override
   public void onUpdate() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      if (this.particleAge++ >= this.particleMaxAge) {
         this.setDead();
      }

      this.motionY = this.motionY - 0.04 * this.particleGravity;
      this.moveEntity(this.motionX, this.motionY, this.motionZ);
      this.motionX *= 0.9800000190734863;
      this.motionY *= 0.9800000190734863;
      this.motionZ *= 0.9800000190734863;
      if (this.onGround) {
         this.motionY = -this.motionY;
         this.setDead();
      }
   }

   @Override
   public int getFXLayer() {
      return 3;
   }

   protected DamageValueParticle(World xd, double double2, double double3, double double4) {
      this(0.0, xd, double2, double3, double4, 0.0, 0.0, 0.0);
   }
}
