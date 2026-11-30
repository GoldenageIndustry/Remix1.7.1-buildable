package optifine;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public class BlockPosM extends BlockPos {
   private int mx;
   private int my;
   private int mz;
   private int level;
   private BlockPosM[] facings;
   private boolean needsUpdate;

   public BlockPosM(int i, int j, int k) {
      this(i, j, k, 0);
   }

   public BlockPosM(double d0, double d1, double d2) {
      this(MathHelper.floor_double(d0), MathHelper.floor_double(d1), MathHelper.floor_double(d2));
   }

   public BlockPosM(int i, int j, int k, int l) {
      super(0, 0, 0);
      this.mx = i;
      this.my = j;
      this.mz = k;
      this.level = l;
   }

   public int getX() {
      return this.mx;
   }

   public int getY() {
      return this.my;
   }

   public int getZ() {
      return this.mz;
   }

   public void setXyz(int i, int j, int k) {
      this.mx = i;
      this.my = j;
      this.mz = k;
      this.needsUpdate = true;
   }

   public void setXyz(double d0, double d1, double d2) {
      this.setXyz(MathHelper.floor_double(d0), MathHelper.floor_double(d1), MathHelper.floor_double(d2));
   }

   public BlockPos offset(EnumFacing enumfacing) {
      if(this.level <= 0) {
         return super.offset(enumfacing, 1);
      } else {
         if(this.facings == null) {
            this.facings = new BlockPosM[EnumFacing.VALUES.length];
         }

         if(this.needsUpdate) {
            this.update();
         }

         int i = enumfacing.getIndex();
         BlockPosM blockposm = this.facings[i];
         if(blockposm == null) {
            int j = this.mx + enumfacing.getFrontOffsetX();
            int k = this.my + enumfacing.getFrontOffsetY();
            int l = this.mz + enumfacing.getFrontOffsetZ();
            blockposm = new BlockPosM(j, k, l, this.level - 1);
            this.facings[i] = blockposm;
         }

         return blockposm;
      }
   }

   public BlockPos offset(EnumFacing enumfacing, int i) {
      return i == 1?this.offset(enumfacing):super.offset(enumfacing, i);
   }

   private void update() {
      for(int i = 0; i < 6; ++i) {
         BlockPosM blockposm = this.facings[i];
         if(blockposm != null) {
            EnumFacing enumfacing = EnumFacing.VALUES[i];
            int j = this.mx + enumfacing.getFrontOffsetX();
            int k = this.my + enumfacing.getFrontOffsetY();
            int l = this.mz + enumfacing.getFrontOffsetZ();
            blockposm.setXyz(j, k, l);
         }
      }

      this.needsUpdate = false;
   }

   public static Iterable getAllInBoxMutable(BlockPos blockpos, BlockPos blockpos1) {
      final BlockPos blockpos2 = new BlockPos(Math.min(blockpos.getX(), blockpos1.getX()), Math.min(blockpos.getY(), blockpos1.getY()), Math.min(blockpos.getZ(), blockpos1.getZ()));
      final BlockPos blockpos3 = new BlockPos(Math.max(blockpos.getX(), blockpos1.getX()), Math.max(blockpos.getY(), blockpos1.getY()), Math.max(blockpos.getZ(), blockpos1.getZ()));
      return new Iterable() {
         public Iterator iterator() {
            return new AbstractIterator() {
               private BlockPosM theBlockPosM = null;

               protected BlockPosM computeNext0() {
                  if(this.theBlockPosM == null) {
                     this.theBlockPosM = new BlockPosM(blockpos2.getX(), blockpos2.getY(), blockpos2.getZ(), 3);
                     return this.theBlockPosM;
                  } else if(this.theBlockPosM.equals(blockpos3)) {
                     return (BlockPosM)this.endOfData();
                  } else {
                     int i = this.theBlockPosM.getX();
                     int j = this.theBlockPosM.getY();
                     int k = this.theBlockPosM.getZ();
                     if(i < blockpos3.getX()) {
                        ++i;
                     } else if(j < blockpos3.getY()) {
                        i = blockpos2.getX();
                        ++j;
                     } else if(k < blockpos3.getZ()) {
                        i = blockpos2.getX();
                        j = blockpos2.getY();
                        ++k;
                     }

                     this.theBlockPosM.setXyz(i, j, k);
                     return this.theBlockPosM;
                  }
               }

               protected Object computeNext() {
                  return this.computeNext0();
               }
            };
         }
      };
   }

   public BlockPos getImmutable() {
      return new BlockPos(this.getX(), this.getY(), this.getZ());
   }
}
