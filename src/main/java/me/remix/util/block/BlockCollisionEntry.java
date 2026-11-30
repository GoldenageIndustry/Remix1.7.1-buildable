package me.remix.util.block;

import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public class BlockCollisionEntry implements UnusedMarkerInterface {
   private AxisAlignedBB boundingBox;
   private Block block;
   private BlockPos blockPos;

   public void setBoundingBox(AxisAlignedBB uk) {
      this.boundingBox = uk;
   }

   public AxisAlignedBB getBoundingBox() {
      return this.boundingBox;
   }

   public Block getBlock() {
      return this.block;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   public BlockCollisionEntry(Block lG, BlockPos xw, AxisAlignedBB uk) {
      this.block = lG;
      this.blockPos = xw;
      this.boundingBox = uk;
   }
}
