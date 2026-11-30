package me.remix.util;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class MovementUtils {
   private static final Minecraft MC = Minecraft.getMinecraft();
   public static final List<Double> STEP_HEIGHTS = Arrays.asList(0.0, 0.015625, 0.0625, 0.125, 0.1875, 0.25, 0.3125, 0.375, 0.5, 0.625, 0.75, 0.875);

   public static boolean intersectsSolidBlock(AxisAlignedBB uk) {
      Stopwatch.getHistory();
      WorldClient var2 = MC.theWorld;

      for (int var3 = MathHelper.floor_double(uk.minX); var3 <= MathHelper.floor_double(uk.maxX); var3++) {
         for (int var4 = MathHelper.floor_double(uk.minY); var4 <= MathHelper.floor_double(uk.maxY); var4++) {
            for (int var5 = MathHelper.floor_double(uk.minZ); var5 <= MathHelper.floor_double(uk.maxZ); var5++) {
               BlockPos var6 = new BlockPos(var3, var4, var5);
               Block var7 = var2.getBlockState(var6).getBlock();
               if (var7 != null && !(var7 instanceof BlockAir)) {
                  AxisAlignedBB var8 = var7.getCollisionBoundingBox(var2, var6, var2.getBlockState(var6));
                  if (var8 != null && uk.intersectsWith(var8)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public static double getHorizontalSpeed() {
      EntityPlayerSP var0 = MC.thePlayer;
      double var1 = var0.motionX;
      double var3 = var0.motionZ;
      return MathHelper.sqrt_double(var1 * var1 + var3 * var3);
   }

   private static Vec3 interpolatePositions(Vec3 xu1, Vec3 xu2, float float3) {
      double var3 = xu1.xCoord + (xu1.xCoord - xu2.xCoord) * float3;
      double var5 = xu1.yCoord + (xu1.yCoord - xu2.yCoord) * float3;
      double var7 = xu1.zCoord + (xu1.zCoord - xu2.zCoord) * float3;
      return new Vec3(var3, var5, var7);
   }

   public static float getJumpHeight() {
      EntityPlayerSP var0 = MC.thePlayer;
      PotionEffect var1 = var0.getActivePotionEffect(Potion.jump);
      int var2 = var1 != null ? var1.getAmplifier() + 1 : 0;
      return var0.getMaxFallHeight() + var2;
   }

   public static Vec3 getInterpolatedPosition(Entity gL, float float2) {
      return interpolatePositions(new Vec3(gL.posX, gL.posY, gL.posZ), new Vec3(gL.prevPosX, gL.prevPosY, gL.prevPosZ), float2);
   }

   public static boolean isMovingIntoBlock(int integer) {
      EntityPlayerSP var2 = MC.thePlayer;
      WorldClient var3 = MC.theWorld;
      AxisAlignedBB var4 = var2.getEntityBoundingBox();
      Stopwatch.getHistory();

      for (int var5 = 0; var5 < integer; var5++) {
         if (!var3.getCollidingBoundingBoxes(var2, var4.addCoord(var2.motionX * var5, 0.0, var2.motionZ * var5)).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static float getMovementYaw() {
      Stopwatch.getHistory();
      EntityPlayerSP var1 = MC.thePlayer;
      float var2 = var1.moveForward;
      float var3 = var1.moveStrafing;
      float var4 = var2 == 0.0F ? 90.0F : (var2 < 0.0F ? -45.0F : 45.0F);
      float var5 = var1.rotationYawHead;
      if (var2 < 0.0F) {
         var5 += 180.0F;
      }

      if (var3 < 0.0F) {
         var5 += var4;
      } else if (var3 > 0.0F) {
         var5 -= var4;
      }

      return var5;
   }

   public static Vec3 offsetByMovementYaw(Vec3 xu, double double2) {
      if (double2 == 0.0) {
         return xu;
      }

      float var3 = getMovementYaw();
      double var4 = (var3 + 90.0F) * 3.141592653589793 / 180.0;
      double var6 = Math.cos(var4) * double2;
      double var8 = Math.sin(var4) * double2;
      return xu.addVector(var6, 0.0, var8);
   }
}
