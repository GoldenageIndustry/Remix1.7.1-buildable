package shadersmod.client;

import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import optifine.BlockPosM;
import shadersmod.client.IteratorAxis;

public class Iterator3d implements Iterator<BlockPos> {
   private IteratorAxis iteratorAxis;
   private BlockPosM blockPos = new BlockPosM(0, 0, 0);
   private int axis = 0;
   private int kX;
   private int kY;
   private int kZ;
   private static final int AXIS_X = 0;
   private static final int AXIS_Y = 1;
   private static final int AXIS_Z = 2;

   public Iterator3d(BlockPos blockpos, BlockPos blockpos1, int i, int j) {
      boolean flag = blockpos.getX() > blockpos1.getX();
      boolean flag1 = blockpos.getY() > blockpos1.getY();
      boolean flag2 = blockpos.getZ() > blockpos1.getZ();
      blockpos = this.reverseCoord(blockpos, flag, flag1, flag2);
      blockpos1 = this.reverseCoord(blockpos1, flag, flag1, flag2);
      this.kX = flag?-1:1;
      this.kY = flag1?-1:1;
      this.kZ = flag2?-1:1;
      Vec3 vec3 = new Vec3((double)(blockpos1.getX() - blockpos.getX()), (double)(blockpos1.getY() - blockpos.getY()), (double)(blockpos1.getZ() - blockpos.getZ()));
      Vec3 vec31 = vec3.normalize();
      Vec3 vec32 = new Vec3(1.0D, 0.0D, 0.0D);
      double d0 = vec31.dotProduct(vec32);
      double d1 = Math.abs(d0);
      Vec3 vec33 = new Vec3(0.0D, 1.0D, 0.0D);
      double d2 = vec31.dotProduct(vec33);
      double d3 = Math.abs(d2);
      Vec3 vec34 = new Vec3(0.0D, 0.0D, 1.0D);
      double d4 = vec31.dotProduct(vec34);
      double d5 = Math.abs(d4);
      if(d5 >= d3 && d5 >= d1) {
         this.axis = 2;
         BlockPos blockpos5 = new BlockPos(blockpos.getZ(), blockpos.getY() - i, blockpos.getX() - j);
         BlockPos blockpos7 = new BlockPos(blockpos1.getZ(), blockpos.getY() + i + 1, blockpos.getX() + j + 1);
         int i1 = blockpos1.getZ() - blockpos.getZ();
         double d9 = (double)(blockpos1.getY() - blockpos.getY()) / (1.0D * (double)i1);
         double d11 = (double)(blockpos1.getX() - blockpos.getX()) / (1.0D * (double)i1);
         this.iteratorAxis = new IteratorAxis(blockpos5, blockpos7, d9, d11);
      } else if(d3 >= d1 && d3 >= d5) {
         this.axis = 1;
         BlockPos blockpos4 = new BlockPos(blockpos.getY(), blockpos.getX() - i, blockpos.getZ() - j);
         BlockPos blockpos6 = new BlockPos(blockpos1.getY(), blockpos.getX() + i + 1, blockpos.getZ() + j + 1);
         int l = blockpos1.getY() - blockpos.getY();
         double d8 = (double)(blockpos1.getX() - blockpos.getX()) / (1.0D * (double)l);
         double d10 = (double)(blockpos1.getZ() - blockpos.getZ()) / (1.0D * (double)l);
         this.iteratorAxis = new IteratorAxis(blockpos4, blockpos6, d8, d10);
      } else {
         this.axis = 0;
         BlockPos blockpos2 = new BlockPos(blockpos.getX(), blockpos.getY() - i, blockpos.getZ() - j);
         BlockPos blockpos3 = new BlockPos(blockpos1.getX(), blockpos.getY() + i + 1, blockpos.getZ() + j + 1);
         int k = blockpos1.getX() - blockpos.getX();
         double d6 = (double)(blockpos1.getY() - blockpos.getY()) / (1.0D * (double)k);
         double d7 = (double)(blockpos1.getZ() - blockpos.getZ()) / (1.0D * (double)k);
         this.iteratorAxis = new IteratorAxis(blockpos2, blockpos3, d6, d7);
      }

   }

   private BlockPos reverseCoord(BlockPos blockpos, boolean flag, boolean flag1, boolean flag2) {
      if(flag) {
         blockpos = new BlockPos(-blockpos.getX(), blockpos.getY(), blockpos.getZ());
      }

      if(flag1) {
         blockpos = new BlockPos(blockpos.getX(), -blockpos.getY(), blockpos.getZ());
      }

      if(flag2) {
         blockpos = new BlockPos(blockpos.getX(), blockpos.getY(), -blockpos.getZ());
      }

      return blockpos;
   }

   public boolean hasNext() {
      return this.iteratorAxis.hasNext();
   }

   public BlockPos next() {
      BlockPos blockpos = this.iteratorAxis.next();
      switch(this.axis) {
      case 0:
         this.blockPos.setXyz(blockpos.getX() * this.kX, blockpos.getY() * this.kY, blockpos.getZ() * this.kZ);
         return this.blockPos;
      case 1:
         this.blockPos.setXyz(blockpos.getY() * this.kX, blockpos.getX() * this.kY, blockpos.getZ() * this.kZ);
         return this.blockPos;
      case 2:
         this.blockPos.setXyz(blockpos.getZ() * this.kX, blockpos.getY() * this.kY, blockpos.getX() * this.kZ);
         return this.blockPos;
      default:
         this.blockPos.setXyz(blockpos.getX() * this.kX, blockpos.getY() * this.kY, blockpos.getZ() * this.kZ);
         return this.blockPos;
      }
   }

   public void remove() {
      throw new RuntimeException("Not supported");
   }

   public static void main(String[] var0) {
      BlockPos blockpos = new BlockPos(10, 20, 30);
      BlockPos blockpos1 = new BlockPos(30, 40, 20);
      Iterator3d iterator3d = new Iterator3d(blockpos, blockpos1, 1, 1);

      while(iterator3d.hasNext()) {
         BlockPos blockpos2 = iterator3d.next();
         System.out.println("" + blockpos2);
      }

   }
}
