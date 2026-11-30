package me.remix.util.movement;

import me.remix.util.MovementUtils;
import me.remix.util.Stopwatch;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class PlayerMovementCalculator {
   private static final double SPRINT_SPEED_MULTIPLIER = 1.3;
   public static final double USING_ITEM_SPEED_MULTIPLIER = 0.4751131221719457;
   private static final double SNEAK_SPEED_MULTIPLIER = 0.7239819004524887;
   public static final double SLIPPERY_BLOCK_SPEED_MULTIPLIER = 2.5;
   private static final double BASE_MOVEMENT_SPEED = 0.221;
   private static final Minecraft mc = Minecraft.getMinecraft();
   private static final double SNEAKING_SPEED_MULTIPLIER = 0.5203619909502263;
   private static final double SNEAK_MOVEMENT_MULTIPLIER = 0.5882352941176471;

   public static boolean isEntityMoving(Entity gL, double double2) {
      return Math.abs(gL.posX - gL.prevPosX) > double2 || Math.abs(gL.posY - gL.prevPosY) > double2 || Math.abs(gL.posZ - gL.prevPosZ) > double2;
   }

   public static double getCollisionDistance(double double1) {
      Stopwatch.getHistory();
      EntityPlayerSP var3 = mc.thePlayer;
      WorldClient var4 = mc.theWorld;
      AxisAlignedBB var5 = var3.getEntityBoundingBox();

      for (double var6 = 0.0; var6 < double1; var6 += 0.01) {
         int[] var8 = new int[]{-2, -1, 0, 1, 2};
         int var9 = 0;

         for (int var10 = var8.length; var9 < var10; var9++) {
            int var11 = var8[var9];
            if (var4.getCollidingBoundingBoxes(var3, var5.offset(var3.motionX * var11, var6, var3.motionZ * var11)).size() > 0) {
               return var6 - 0.01;
            }
         }
      }

      return double1;
   }

   public static double getPlayerMovementSpeed() {
      EntityPlayerSP var0 = mc.thePlayer;
      PotionEffect var1 = mc.thePlayer.getActivePotionEffect(Potion.moveSpeed);
      BlockPos var2 = new BlockPos(
         MathHelper.floor_double(var0.posX), MathHelper.floor_double(var0.getEntityBoundingBox().minY) - 1, MathHelper.floor_double(var0.posZ)
      );
      double var3 = 0.221;
      if (var0.isInWeb) {
         var3 *= 0.4751131221719457;
      }

      if (var0.isInWater()) {
         var3 *= 0.5203619909502263;
      }

      if (var0.isBlocking()) {
         var3 *= 0.7239819004524887;
      }

      if (var0.isSneaking()) {
         var3 *= 0.5882352941176471;
      }

      if (mc.thePlayer.isSprinting()) {
         var3 *= 1.3;
      }

      if (var1 != null) {
         var3 *= 1.0 + 0.2 * (var1.getAmplifier() + 1);
      }

      if (mc.theWorld.getBlockState(var2).getBlock().slipperiness == 0.98F) {
         var3 *= 2.5;
      }

      return var3;
   }

   public static void setPlayerMotion(double double1) {
      EntityPlayerSP var2 = mc.thePlayer;
      double var3 = MovementUtils.getMovementYaw() * 0.017453292F;
      var2.motionX = -(Math.sin(var3) * double1);
      var2.motionZ = Math.cos(var3) * double1;
   }

   public static void setMotionValues(PhasedTripleDoubleState hA, double double2) {
      float var3 = MovementUtils.getMovementYaw() * 0.017453292F;
      hA.setFirstValue(-(MathHelper.sin(var3) * double2));
      hA.setSecondValue(MathHelper.cos(var3) * double2);
   }

   public static double getBaseMovementSpeed() {
      return mc.thePlayer.isSprinting() ? 0.2872999906539917 : 0.22100000083446503;
   }

   public static double getBaseMovementSpeedWithPotion() {
      double var0 = getBaseMovementSpeed();
      PotionEffect var2 = mc.thePlayer.getActivePotionEffect(Potion.moveSpeed);
      if (var2 != null) {
         var0 *= 1.0 + 0.2 * (var2.getAmplifier() + 1);
      }

      return var0;
   }

   public static boolean isSprinting() {
      EntityPlayerSP var0 = mc.thePlayer;
      return var0.moveForward != 0.0F || var0.moveStrafing != 0.0F;
   }

   public static double getJumpMotion() {
      double var0 = 0.41999998688697815;
      PotionEffect var2 = mc.thePlayer.getActivePotionEffect(Potion.jump);
      if (var2 != null) {
         var0 += (var2.getAmplifier() + 1) * 0.1F;
      }

      return var0;
   }
}
