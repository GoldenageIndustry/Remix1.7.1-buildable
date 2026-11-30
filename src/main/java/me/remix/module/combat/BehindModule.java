package me.remix.module.combat;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class BehindModule extends ToggleableModule {
   private final Setting distanceSetting;
   private final Setting delaySetting = new Setting("Delay", this, 2000.0, 100.0, 5000.0, 100.0);

   private float getYawDifference(EntityPlayer iu) {
      float[] var2 = this.getPlayerRotations(iu);
      if (var2 != null) {
         float var3 = iu.rotationYaw - var2[0];
         float var4 = iu.rotationPitch - var2[1];
         return MathHelper.sqrt_float(var3 * var3 + var4 * var4);
      } else {
         return -1.0F;
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.stopwatch.hasElapsed((long)this.delaySetting.getNumberValue())) {
         EntityPlayer var3 = this.findNearestTarget();
         if (var3 == null) {
            return;
         }

         float var4 = this.getYawDifference(var3);
         float var5 = minecraft.thePlayer.getDistanceToEntity(var3) + 0.001F;
         if (var5 > this.distanceSetting.getNumberValue()) {
            return;
         }

         if (var4 <= 60.0F) {
            float[] var6 = this.getPlayerRotations(var3);
            float var7 = 0.0F;
            float var8 = var6[0];
            float var9 = MathHelper.cos(-var7 * 0.017453292F - 3.1415927F);
            float var10 = MathHelper.sin(-var7 * 0.017453292F - 3.1415927F);
            float var11 = -MathHelper.cos(-var8 * 0.017453292F);
            float var12 = MathHelper.sin(-var8 * 0.017453292F);
            Vec3 var13 = new Vec3(var10 * var11, var12, var9 * var11);
            double var14 = var3.posX - var13.xCoord * 2.0;
            double var16 = minecraft.thePlayer.posY;
            double var18 = var3.posZ - var13.zCoord * 2.0;
            BlockPos var20 = new BlockPos(var14, var16, var18);
            double var21 = 0.0;
            double var23 = minecraft.thePlayer.posX;
            double var25 = minecraft.thePlayer.posY;
            double var27 = minecraft.thePlayer.posZ;
            double var29 = var20.getX();
            double var31 = var20.getY();
            double var33 = var20.getZ();
            double var35 = Math.abs(var23 - var29) + Math.abs(var25 - var31) + Math.abs(var27 - var33);

            for (int var37 = 0; var35 > var21; var37++) {
               var35 = Math.abs(var23 - var29) + Math.abs(var25 - var31) + Math.abs(var27 - var33);
               if (var37 > 90) {
                  break;
               }

               double var38 = var23 - var29;
               double var40 = var25 - var31;
               double var42 = var27 - var33;
               if (minecraft.thePlayer.getDistance(var23, var25, var27) > 4.5) {
                  break;
               }

               double var44 = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
               if (var38 < 0.0) {
                  if (Math.abs(var38) > var44) {
                     var23 += var44;
                  } else {
                     var23 += Math.abs(var38);
                  }
               }

               if (var38 > 0.0) {
                  if (Math.abs(var38) > var44) {
                     var23 -= var44;
                  } else {
                     var23 -= Math.abs(var38);
                  }
               }

               if (var40 < 0.0) {
                  if (Math.abs(var40) > 0.25) {
                     var25 += 0.25;
                  } else {
                     var25 += Math.abs(var40);
                  }
               }

               if (var40 > 0.0) {
                  if (Math.abs(var40) > 0.25) {
                     var25 -= 0.25;
                  } else {
                     var25 -= Math.abs(var40);
                  }
               }

               if (var42 < 0.0) {
                  if (Math.abs(var42) > var44) {
                     var27 += var44;
                  } else {
                     var27 += Math.abs(var42);
                  }
               }

               if (var42 > 0.0) {
                  if (Math.abs(var42) > var44) {
                     var27 -= var44;
                  } else {
                     var27 -= Math.abs(var42);
                  }
               }

               this.onKeyInput(new C04PacketPlayerPosition(var23, minecraft.thePlayer.posY, var27, true));
            }

            this.stopwatch.reset();
            minecraft.thePlayer.setPosition(var20.getX() + 0.5, minecraft.thePlayer.posY + 0.1, var20.getZ() + 0.5);
            minecraft.thePlayer.motionY -= 0.01;
            float[] var46 = this.getRotationsToEntity(var3);
            minecraft.thePlayer.rotationYaw = var46[0];
            minecraft.thePlayer.rotationPitch = var46[1];
            minecraft.thePlayer.playSound("mob.endermen.portal", 1.0F, 1.0F);
         }
      }
   }

   private EntityPlayer findNearestTarget() {
      BlockUpdateStrategy.getOrdinalTable();
      float[] var2 = new float[]{10000.0F};
      EntityPlayer[] var3 = new EntityPlayer[]{null};

      for (EntityPlayer var5 : minecraft.theWorld.playerEntities) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         if (!RemixClientBootstrap.nameAliasRegistry.hasAlias(var5.getName())
            && var5 != minecraft.thePlayer
            && minecraft.thePlayer.getDistanceToEntity(var5) < 6.0F) {
            float var6 = this.getYawDifference(var5);
            if (var6 < var2[0]) {
               var2[0] = var6;
               var3[0] = var5;
            }
         }
      }

      return var3[0];
   }

   public BehindModule() {
      super("Behind", new CategoryPanelState(ClientModuleCategory.HIDDEN));
      this.distanceSetting = new Setting("Distance", this, 3.0, 1.0, 5.0, 1.0);
   }

   private float[] getRotationsToEntity(EntityLivingBase iC) {
      double var2 = iC.posX - minecraft.thePlayer.posX;
      double var4 = iC.posZ - minecraft.thePlayer.posZ;
      double var6 = iC.posY - minecraft.thePlayer.posY;
      double var8 = MathHelper.sqrt_double(var2 * var2 + var4 * var4);
      float var10 = (float)(Math.atan2(var4, var2) * 180.0 / 3.141592653589793) - 90.0F;
      float var11 = (float)(-(Math.atan2(var6, var8) * 180.0 / 3.141592653589793));
      return new float[]{var10, var11};
   }

   private float[] getPlayerRotations(EntityPlayer iu) {
      if (iu == null) {
         return null;
      }

      double var2 = minecraft.thePlayer.posX - iu.posX;
      double var4 = minecraft.thePlayer.posZ - iu.posZ;
      double var6 = minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight() / 2.0F - (iu.posY + iu.getEyeHeight());
      double var8 = MathHelper.sqrt_double(var2 * var2 + var4 * var4);
      float var10 = (float)(Math.atan2(var4, var2) * 180.0 / 3.141592653589793) - 90.0F;
      float var11 = (float)(-(Math.atan2(var6, var8) * 180.0 / 3.141592653589793));
      return new float[]{
         iu.rotationYaw + MathHelper.wrapAngleTo180_float(var10 - iu.rotationYaw), iu.rotationPitch + MathHelper.wrapAngleTo180_float(var11 - iu.rotationPitch)
      };
   }
}
