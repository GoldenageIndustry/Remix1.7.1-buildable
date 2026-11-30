package me.remix.util.block;

import me.remix.util.pathfinding.AStarPathFinder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;

public class BlockPositionUtils {
   private static Minecraft mc = Minecraft.getMinecraft();

   public static boolean isTwoBlockAir(BlockPos xw) {
      AStarPathFinder.getMaxIterations();
      IBlockState var2 = mc.theWorld.getBlockState(xw);
      IBlockState var3 = mc.theWorld.getBlockState(xw.add(0, 1, 0));
      return !var2.getBlock().getMaterial().isSolid() && !var3.getBlock().getMaterial().isSolid();
   }

   public static double getManhattanDistance(BlockPos xw1, BlockPos xw2) {
      return Math.abs(xw1.getX() - xw2.getX()) + Math.abs(xw1.getY() - xw2.getY()) + Math.abs(xw1.getZ() - xw2.getZ());
   }
}
