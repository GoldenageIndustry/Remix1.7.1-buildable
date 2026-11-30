package me.remix.util.pathfinding;

import java.util.ArrayList;
import java.util.List;
import me.remix.util.animation.AnimationKeyframe;
import me.remix.util.block.BlockPositionUtils;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class AStarPathFinder {
   private final List<AnimationKeyframe> openKeyframes;
   private BlockPos targetPos;
   private AnimationKeyframe finalKeyframe;
   private long searchStartTime;
   private final List<AnimationKeyframe> pathKeyframes = new ArrayList<>();
   private final List<AnimationKeyframe> closedKeyframes;
   private static int maxIterations;
   private BlockPos startPos;
   private static final long STEP_TIMEOUT_MS = 20L;

   public void findPath() {
      this.initializeSearch();
      if (BlockPositionUtils.isTwoBlockAir(new BlockPos(this.startPos)) && BlockPositionUtils.isTwoBlockAir(this.targetPos)) {
         while (!this.openKeyframes.isEmpty() && !this.searchStep()) {
         }

         this.reconstructPath();
      }
   }

   public static void setMaxIterations(int integer) {
      maxIterations = integer;
   }

   private void initializeSearch() {
      BlockPos var1 = this.targetPos;
      AnimationKeyframe var2 = new AnimationKeyframe(var1.getX(), var1.getY(), var1.getZ());
      var2.setValue(-1.0);
      this.openKeyframes.add(var2);
      this.searchStartTime = System.currentTimeMillis();
   }

   public List<AnimationKeyframe> getPathKeyframes() {
      return this.pathKeyframes;
   }

   public AStarPathFinder(BlockPos xw1, BlockPos xw2) {
      getDefaultMaxIterations();
      this.openKeyframes = new ArrayList<>();
      this.closedKeyframes = new ArrayList<>();
      this.targetPos = xw2;
      this.startPos = xw1;
   }

   public List<Vec3> getPathPoints() {
      List var2 = this.pathKeyframes;
      getMaxIterations();
      ArrayList var3 = new ArrayList();
      int var4 = 0;

      for (int var5 = var2.size(); var4 < var5; var4++) {
         AnimationKeyframe var6 = (AnimationKeyframe)var2.get(var4);
         var3.add(new Vec3(var6.getY() + 0.5, var6.getTime(), var6.getX() + 0.5));
      }

      return var3;
   }

   public static int getMaxIterations() {
      return maxIterations;
   }

   private boolean isClosedKeyframe(AnimationKeyframe cO) {
      for (AnimationKeyframe var3 : this.closedKeyframes) {
         if (cO.getY() == var3.getY() && cO.getTime() == var3.getTime() && cO.getX() == var3.getX()) {
            return true;
         }
      }

      return false;
   }

   private boolean searchStep() {
      getDefaultMaxIterations();
      double var2 = this.startPos.getX();
      double var4 = this.startPos.getY();
      double var6 = this.startPos.getZ();
      if (this.targetPos.getX() == var2 && this.targetPos.getY() == var4 && this.targetPos.getZ() == var6) {
         return true;
      }

      long var10000 = System.currentTimeMillis() - this.searchStartTime;
      if (var10000 >= 20L) {
         return true;
      }

      int var8 = -1;
      List var9 = this.openKeyframes;

      for (int var10 = 0; var10 < var9.size(); var10++) {
         if (var8 == -1 || ((AnimationKeyframe)var9.get(var10)).getValue() < ((AnimationKeyframe)var9.get(var8)).getValue()) {
            var8 = var10;
         }
      }

      List var24 = this.closedKeyframes;
      var24.add(var9.get(var8));
      var9.remove(var8);
      AnimationKeyframe var11 = (AnimationKeyframe)var24.get(var24.size() - 1);
      double var12 = var11.getY();
      double var14 = var11.getTime();
      double var16 = var11.getX();

      for (double var18 = var12 - 1.0; var18 <= var12 + 1.0; var18++) {
         AnimationKeyframe var20 = new AnimationKeyframe(var18, var14, var16);
         BlockPos var21 = new BlockPos(var18, var14, var16);
         if (BlockPositionUtils.isTwoBlockAir(var21) && !this.isClosedKeyframe(var20)) {
            double var22 = BlockPositionUtils.getManhattanDistance(new BlockPos(var2, var4, var6), var21);
            var20.setValue(var22);
            var20.setNextKeyframe(var11);
            var9.add(var20);
            if (var2 == var18 && var4 == var14 && var6 == var16) {
               this.finalKeyframe = var20;
               return true;
            }
         }
      }

      for (double var25 = var16 - 1.0; var25 <= var16 + 1.0; var25++) {
         AnimationKeyframe var27 = new AnimationKeyframe(var12, var14, var25);
         BlockPos var29 = new BlockPos(var12, var14, var25);
         if (BlockPositionUtils.isTwoBlockAir(var29) && !this.isClosedKeyframe(var27)) {
            double var31 = BlockPositionUtils.getManhattanDistance(new BlockPos(var2, var4, var6), var29);
            var27.setValue(var31);
            var27.setNextKeyframe(var11);
            var9.add(var27);
            if (var2 == var12 && var4 == var14 && var6 == var25) {
               this.finalKeyframe = var27;
               return true;
            }
         }
      }

      for (double var26 = var14 - 1.0; var26 <= var14 + 1.0; var26++) {
         AnimationKeyframe var28 = new AnimationKeyframe(var12, var26, var16);
         BlockPos var30 = new BlockPos(var12, var26, var16);
         if (BlockPositionUtils.isTwoBlockAir(var30) && !this.isClosedKeyframe(var28)) {
            double var32 = BlockPositionUtils.getManhattanDistance(new BlockPos(var2, var4, var6), var30);
            var28.setValue(var32);
            var28.setNextKeyframe(var11);
            var9.add(var28);
            if (var2 == var12 && var4 == var26 && var6 == var16) {
               this.finalKeyframe = var28;
               return true;
            }
         }
      }

      return false;
   }

   private void reconstructPath() {
      if (this.finalKeyframe != null) {
         AnimationKeyframe var2 = this.finalKeyframe;
         List var3 = this.pathKeyframes;
         var3.add(var2);

         while ((var2 = var2.getNextKeyframe()) != null) {
            var3.add(var2);
         }
      }
   }

   public static int getDefaultMaxIterations() {
      return 8;
   }
}
