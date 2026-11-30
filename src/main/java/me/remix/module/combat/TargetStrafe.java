package me.remix.module.combat;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.EventPriority;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RenderUtils;
import me.remix.util.vecmath.Vector2d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class TargetStrafe extends ToggleableModule {
   private final Setting renderSetting;
   private final Setting rangeSetting = new Setting("Range", this, 2.0, 0.5, 6.0, 0.1);
   private int strafeDirection;
   private final Setting controllableSetting = new Setting("Controllable", this, true);
   private final Setting spacebarSetting = new Setting("Spacebar", this, true);
   private EntityLivingBase targetEntity;

   private Vector2d calculateMotionVector(float float1, double double2) {
      double var4 = float1 * 0.017453292F;
      double var6 = -(Math.sin(var4) * double2);
      double var8 = Math.cos(var4) * double2;
      return new Vector2d(var6, var8);
   }

   @EventHandler(mc = PhasedTripleDoubleState.class, afS = EventPriority.HIGH)
   public void onStrafe(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES) {
         KillAura var3 = RemixClientBootstrap.moduleManager.killAura;
         this.targetEntity = var3.targetEntity;
         if (var3.isVisible() && this.targetEntity != null && (!this.spacebarSetting.getBooleanValue() || minecraft.gameSettings.keyBindJump.isKeyDown())) {
            double var4 = MathHelper.sqrt_double(hA.getSecondValue() * hA.getSecondValue() + hA.getFirstValue() * hA.getFirstValue());
            double var6 = this.rangeSetting.getNumberValue();
            float var8 = (float)(
                  Math.atan2(minecraft.thePlayer.posZ - this.targetEntity.posZ, minecraft.thePlayer.posX - this.targetEntity.posX) * 180.0 / 3.141592653589793
               )
               - 90.0F;
            double var9 = 0.0;
            double var11 = 0.0;
            if (this.controllableSetting.getBooleanValue()) {
               if (minecraft.gameSettings.keyBindLeft.isKeyDown()) {
                  this.strafeDirection = -1;
               } else if (minecraft.gameSettings.keyBindRight.isKeyDown()) {
                  this.strafeDirection = 1;
               }
            }

            for (int var13 = 0; var13 < 180 && MathHelper.sqrt_double(var9 * var9 + var11 * var11) < var4; var13++) {
               double var14 = (var8 + 90.0F) * 3.141592653589793 / 180.0;
               double var16 = Math.cos(var14) * var6;
               double var18 = Math.sin(var14) * var6;
               var9 = var16 + this.targetEntity.posX - minecraft.thePlayer.posX;
               var11 = var18 + this.targetEntity.posZ - minecraft.thePlayer.posZ;
               float var20 = (float)(Math.atan2(var11, var9) * 180.0 / 3.141592653589793) - 90.0F;
               Vector2d var21 = this.calculateMotionVector(var20, var4);
               boolean var22 = !minecraft.theWorld
                  .getCollidingBoundingBoxes(minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox().offset(var21.x, 0.0, var21.y))
                  .isEmpty();
               boolean var23 = minecraft.theWorld
                  .getCollidingBoundingBoxes(
                     minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox().addCoordOffset(var21.x, -8.0, var21.y, var21.x, 0.0, var21.y)
                  )
                  .isEmpty();
               if (var22 || var23) {
                  this.strafeDirection = -this.strafeDirection;
               }

               var8 += this.strafeDirection;
            }

            float var24 = (float)(Math.atan2(var11, var9) * 180.0 / 3.141592653589793) - 90.0F;
            Vector2d var25 = this.calculateMotionVector(var24, var4);
            boolean var15 = minecraft.theWorld
               .getCollidingBoundingBoxes(
                  minecraft.thePlayer, minecraft.thePlayer.getEntityBoundingBox().addCoordOffset(var25.x, -8.0, var25.y, var25.x, 0.0, var25.y)
               )
               .isEmpty();
            if (var15) {
               var24 -= 180.0F;
            }

            double var26 = var24 * 0.017453292F;
            hA.setFirstValue(-(Math.sin(var26) * var4));
            hA.setSecondValue(Math.cos(var26) * var4);
         }
      }
   }

   public TargetStrafe() {
      super("TargetStrafe", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.renderSetting = new Setting("Render", this, true);
      this.strafeDirection = 1;
      this.setDisplayName("Target Strafe");
   }

   @EventHandler(mc = WeightedPhasedEventListener.class)
   public void onRender3D(WeightedPhasedEventListener hE) {
      if (hE.getEventPhase() == EventPhase.ENUM_VALUES && this.renderSetting.getBooleanValue()) {
         KillAura var3 = RemixClientBootstrap.moduleManager.killAura;
         this.targetEntity = var3.targetEntity;
         if (var3.isVisible() && this.targetEntity != null && (!this.spacebarSetting.getBooleanValue() || minecraft.gameSettings.keyBindJump.isKeyDown())) {
            RenderUtils.disableTexture2D();
            RenderUtils.setColorRGBA(RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());
            GlStateManager.translate(
               -minecraft.getRenderManager().getViewerPosY(), -minecraft.getRenderManager().getRenderPosY(), -minecraft.getRenderManager().getViewerPosZ()
            );
            GlStateManager.setFogStart(1.0F);
            GlStateManager.begin(3);
            double var4 = 360.0;
            double var6 = this.rangeSetting.getNumberValue();
            float var8 = (float)(6.283185307179586 / var4);
            Vec3 var9 = new Vec3(
               this.targetEntity.prevPosX + (this.targetEntity.posX - this.targetEntity.prevPosX) * minecraft.timer.renderPartialTicks,
               this.targetEntity.prevPosY + (this.targetEntity.posY - this.targetEntity.prevPosY) * minecraft.timer.renderPartialTicks,
               this.targetEntity.prevPosZ + (this.targetEntity.posZ - this.targetEntity.prevPosZ) * minecraft.timer.renderPartialTicks
            );

            for (int var10 = 0; var10 < var4 + 1.0; var10++) {
               double var11 = Math.cos(var10 * var8) * var6;
               double var13 = Math.sin(var10 * var8) * var6;
               GlStateManager.vertex3d(var9.xCoord + var11, var9.yCoord, var9.zCoord + var13);
            }

            GlStateManager.end();
            RenderUtils.enableLightmap();
         }
      }
   }
}
