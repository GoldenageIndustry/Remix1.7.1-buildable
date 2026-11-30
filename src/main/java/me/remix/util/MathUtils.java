package me.remix.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class MathUtils {
   public static final Random RANDOM = ThreadLocalRandom.current();
   private static final Minecraft MINECRAFT = Minecraft.getMinecraft();

   public static double snapToIncrement(double double1, double double2) {
      return Math.round(double1 / double2) * double2;
   }

   public static double getDistanceToVec(Vec3 xu) {
      return MINECRAFT.thePlayer.getDistanceSq(xu.xCoord, xu.yCoord, xu.zCoord);
   }

   public static double getDistance3d(double double1, double double2, double double3, double double4, double double5, double double6) {
      double var12 = double1 - double4;
      double var14 = double2 - double5;
      double var16 = double3 - double6;
      return MathHelper.sqrt_double(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public static String formatDouble(double double1) {
      return double1 == (long)double1 ? String.format("%d", (long)double1) : String.format("%s", double1);
   }

   public static double getStringSimilarity(String string1, String string2) {
      String var2 = string1;
      String var3 = string2;
      if (string1.length() < string2.length()) {
         var2 = string2;
         var3 = string1;
      }

      int var4 = var2.length();
      return var4 == 0 ? 1.0 : (double)(var4 - getLevenshteinDistance(var2, var3)) / var4;
   }

   public static float randomBetween(float float1, float float2) {
      return float1 + RANDOM.nextFloat() * (float2 - float1);
   }

   public static double nextDouble() {
      return RANDOM.nextDouble();
   }

   public static double round(double double1, int integer) {
      return integer < 0 ? double1 : new BigDecimal(double1).setScale(integer, RoundingMode.HALF_UP).doubleValue();
   }

   public static boolean isWithinDistance(double double1, double double2, double double3, double double4, double double5, double double6) {
      return double5 >= double1 && double6 > double2 && double5 <= double1 + double3 && double6 <= double2 + double4;
   }

   public static double normalizeDouble(double double1) {
      return Double.parseDouble(formatDouble(double1));
   }

   public static double roundToScale(double double1) {
      return double1 * double1;
   }

   public static double randomBetween(double double1, double double2) {
      return double1 + RANDOM.nextFloat() * (double2 - double1);
   }

   public static int getLevenshteinDistance(String string1, String string2) {
      string1 = string1.toLowerCase();
      string2 = string2.toLowerCase();
      int var3 = string2.length();
      int var4 = string1.length();
      int[] var5 = new int[var3 + 1];
      Stopwatch.getHistory();

      for (int var6 = 0; var6 <= var4; var6++) {
         int var7 = var6;

         for (int var8 = 0; var8 <= var3; var8++) {
            if (var6 == 0) {
               var5[var8] = var8;
            } else if (var8 > 0) {
               int var9 = var5[var8 - 1];
               if (string1.charAt(var6 - 1) != string2.charAt(var8 - 1)) {
                  var9 = Math.min(Math.min(var9, var7), var5[var8]) + 1;
               }

               var5[var8 - 1] = var7;
               var7 = var9;
            }
         }

         if (var6 > 0) {
            var5[var3] = var7;
         }
      }

      return var5[var3];
   }

   public static float nextFloat() {
      return RANDOM.nextFloat();
   }

   public static double getDistanceSqToEntity(Entity gL) {
      double var2 = gL.posX;
      Stopwatch.getHistory();
      double var4 = gL.posY;
      double var6 = gL.posZ;
      if (var4 > -0.2) {
         var4 = gL.posY - (MINECRAFT.thePlayer.posY + 1.0);
      } else if (var4 < 0.3) {
         var4 = gL.posY + 1.0 - MINECRAFT.thePlayer.posY;
      }

      return var2 * var2 + var4 * var4 + var6 * var6;
   }
}
