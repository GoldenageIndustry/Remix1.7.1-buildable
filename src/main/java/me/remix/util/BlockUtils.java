package me.remix.util;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class BlockUtils {
   private static final Minecraft MINECRAFT = Minecraft.getMinecraft();

   public static MovingObjectPosition rayTrace(double double1, float[] arr) {
      Vec3 var3 = MINECRAFT.thePlayer.getPositionEyes(1.0F);
      Vec3 var4 = MINECRAFT.thePlayer.getVectorForRotation(arr[1], arr[0]);
      Vec3 var5 = var3.addVector(var4.xCoord * double1, var4.yCoord * double1, var4.zCoord * double1);
      return MINECRAFT.theWorld.rayTraceBlocks(var3, var5, false, false, true);
   }

   public static double getHeightAboveGround() {
      Stopwatch.getHistory();
      double var1 = 0.0;

      for (double var3 = Math.round(MINECRAFT.thePlayer.posY); var3 > 0.0; var3--) {
         BlockPos var5 = new BlockPos(MINECRAFT.thePlayer.posX, var3, MINECRAFT.thePlayer.posZ);
         Block var6 = MINECRAFT.theWorld.getBlockState(var5).getBlock();
         if (var6.getMaterial() != Material.air && var6.isFullCube() && var6.isCollidable() && !(var6 instanceof BlockAir)) {
            var1 = var3;
            break;
         }

         if (var3 < 0.0) {
            break;
         }
      }

      return MINECRAFT.thePlayer.posY - var1 - 1.0;
   }

   public static Block getBlockAt(int integer1, int integer2, int integer3) {
      return MINECRAFT.theWorld.getBlockState(new BlockPos(integer1, integer2, integer3)).getBlock();
   }

   public static boolean isOnLowBlock() {
      double var0 = MINECRAFT.thePlayer.posX;
      double var2 = MINECRAFT.thePlayer.getEntityBoundingBox().minY;
      double var4 = MINECRAFT.thePlayer.posZ;
      IBlockState var6 = MINECRAFT.theWorld.getBlockState(new BlockPos(var0, var2, var4));
      return var6.getBlock().getMetaFromState(var6) < 4;
   }
}
