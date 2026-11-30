package me.remix.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class RotationUtils {
   private static final Minecraft MINECRAFT = Minecraft.getMinecraft();

   public static float getYawToEntity(Entity gL) {
      EntityPlayerSP var1 = MINECRAFT.thePlayer;
      double var2 = gL.posX - var1.posX;
      double var4 = gL.posZ - var1.posZ;
      return (float)(Math.atan2(var4, var2) * 180.0 / 3.141592653589793) - 90.0F;
   }

   public static float[] getRotationsToEntity(EntityLivingBase iC, double double2, boolean boolean3, float[] arr, double double5, double double6) {
      Vec3 var9 = boolean3 ? MovementUtils.getInterpolatedPosition(iC, 3.0F) : iC.getPositionVector();
      EntityPlayerSP var10 = MINECRAFT.thePlayer;
      double var11 = var9.yCoord + iC.getEyeHeight() / 2.0F - (var10.posY + var10.getEyeHeight());
      double var13 = var9.xCoord - var10.posX;
      double var15 = var9.zCoord - var10.posZ;
      double var17 = MathHelper.sqrt_double(var13 * var13 + var15 * var15);
      float var19 = (float)(Math.atan2(var15, var13) * 180.0 / 3.141592653589793) - 90.0F;
      float var20 = (float)(-Math.toDegrees(getProjectilePitch(double5, double6, var17, var11)));
      float var21 = MathHelper.wrapAngleTo180_float(var19 - arr[0]);
      float var22 = MathHelper.wrapAngleTo180_float(var20 - arr[1]);
      var19 = (float)(arr[0] + var21 / 100.0F * (100.0 - double2));
      var20 = (float)(arr[1] + var22 / 100.0F * (100.0 - double2));
      return new float[]{var19, var20};
   }

   public static float[] getRotationsToVec(Vec3 xu) {
      EntityPlayerSP var1 = MINECRAFT.thePlayer;
      float[] var2 = new float[]{var1.rotationYaw, var1.rotationPitch};
      return getRotationsTowards(xu, var2, 0.0F);
   }

   private static float getProjectilePitch(double double1, double double2, double double3, double double4) {
      double var8 = 2.0 * double4 * (double1 * double1);
      double var10 = double2 * (double3 * double3);
      double var12 = double2 * (var10 + var8);
      double var14 = double1 * double1 * double1 * double1 - var12;
      double var16 = MathHelper.sqrt_double(var14);
      double var18 = double1 * double1 + var16;
      double var20 = double1 * double1 - var16;
      double var22 = Math.atan2(var18, double2 * double3);
      double var24 = Math.atan2(var20, double2 * double3);
      return (float)Math.min(var22, var24);
   }

   public static float[] getRotationsTowards(Vec3 xu, float[] arr, float float3) {
      EntityPlayerSP var3 = MINECRAFT.thePlayer;
      return getRotationsBetween(var3.getPositionEyes(1.0F), xu, arr, float3);
   }

   public static float[] getRotationsBetween(Vec3 xu1, Vec3 xu2, float[] arr, float float4) {
      double var4 = xu2.xCoord - xu1.xCoord;
      double var6 = xu2.yCoord - xu1.yCoord;
      double var8 = xu2.zCoord - xu1.zCoord;
      double var10 = MathHelper.sqrt_double(var4 * var4 + var8 * var8);
      float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
      float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
      float var14 = MathHelper.wrapAngleTo180_float(var12 - arr[0]);
      float var15 = MathHelper.clamp_float(var13 - arr[1], -90.0F, 90.0F);
      var12 = arr[0] + var14 / 100.0F * (100.0F - float4);
      var13 = arr[1] + var15 / 100.0F * (100.0F - float4);
      float var16 = MINECRAFT.gameSettings.mouseSensitivity;
      float var17 = var16 * 0.6F + 0.2F;
      float var18 = var17 * var17 * var17 * 8.0F;
      double var19 = var18 * 0.15F;
      var12 = (float)(var12 - var12 % var19);
      var13 = (float)(var13 - var13 % var19);
      return new float[]{var12, var13};
   }

   public static float getAngleDifference(float float1, float float2) {
      float var2 = Math.abs(float1 % 360.0F - float2 % 360.0F);
      return Math.min(var2, 360.0F - var2);
   }

   public static float[] getRawRotationsBetween(Vec3 xu1, Vec3 xu2) {
      double var2 = xu1.xCoord - xu2.xCoord;
      double var4 = xu1.yCoord - xu2.yCoord;
      double var6 = xu1.zCoord - xu2.zCoord;
      double var8 = MathHelper.sqrt_double(var2 * var2 + var6 * var6);
      float var10 = (float)(Math.atan2(var6, var2) * 180.0 / 3.141592653589793) - 90.0F;
      float var11 = (float)(-(Math.atan2(var4, var8) * 180.0 / 3.141592653589793));
      return new float[]{var10, var11};
   }
}
