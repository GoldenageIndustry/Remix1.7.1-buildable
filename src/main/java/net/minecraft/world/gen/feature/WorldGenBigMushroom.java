package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHugeMushroom;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenBigMushroom extends WorldGenerator {
   private Block mushroomType;

   public WorldGenBigMushroom(Block p_i46449_1_) {
      super(true);
      this.mushroomType = p_i46449_1_;
   }

   public WorldGenBigMushroom() {
      super(false);
   }

   public boolean generate(World worldIn, Random rand, BlockPos position) {
      if(this.mushroomType == null) {
         this.mushroomType = rand.nextBoolean()?Blocks.brown_mushroom_block:Blocks.red_mushroom_block;
      }

      int i = rand.nextInt(3) + 4;
      boolean flag = true;
      if(position.getY() >= 1 && position.getY() + i + 1 < 256) {
         for(int j = position.getY(); j <= position.getY() + 1 + i; ++j) {
            byte b0 = 3;
            if(j <= position.getY() + 3) {
               b0 = 0;
            }

            BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

            for(int k = position.getX() - b0; k <= position.getX() + b0 && flag; ++k) {
               for(int l = position.getZ() - b0; l <= position.getZ() + b0 && flag; ++l) {
                  if(j >= 0 && j < 256) {
                     Block block = worldIn.getBlockState(blockpos$mutableblockpos.func_181079_c(k, j, l)).getBlock();
                     if(block.getMaterial() != Material.air && block.getMaterial() != Material.leaves) {
                        flag = false;
                     }
                  } else {
                     flag = false;
                  }
               }
            }
         }

         if(!flag) {
            return false;
         } else {
            Block block1 = worldIn.getBlockState(position.down()).getBlock();
            if(block1 != Blocks.dirt && block1 != Blocks.grass && block1 != Blocks.mycelium) {
               return false;
            } else {
               int j2 = position.getY() + i;
               if(this.mushroomType == Blocks.red_mushroom_block) {
                  j2 = position.getY() + i - 3;
               }

               for(int k2 = j2; k2 <= position.getY() + i; ++k2) {
                  int i3 = 1;
                  if(k2 < position.getY() + i) {
                     ++i3;
                  }

                  if(this.mushroomType == Blocks.brown_mushroom_block) {
                     i3 = 3;
                  }

                  int j3 = position.getX() - i3;
                  int k3 = position.getX() + i3;
                  int i1 = position.getZ() - i3;
                  int j1 = position.getZ() + i3;

                  for(int k1 = j3; k1 <= k3; ++k1) {
                     for(int l1 = i1; l1 <= j1; ++l1) {
                        int i2 = 5;
                        if(k1 == j3) {
                           --i2;
                        } else if(k1 == k3) {
                           ++i2;
                        }

                        if(l1 == i1) {
                           i2 -= 3;
                        } else if(l1 == j1) {
                           i2 += 3;
                        }

                        BlockHugeMushroom.EnumType blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.byMetadata(i2);
                        if(this.mushroomType == Blocks.brown_mushroom_block || k2 < position.getY() + i) {
                           if((k1 == j3 || k1 == k3) && (l1 == i1 || l1 == j1)) {
                              continue;
                           }

                           if(k1 == position.getX() - (i3 - 1) && l1 == i1) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.NORTH_WEST;
                           }

                           if(k1 == j3 && l1 == position.getZ() - (i3 - 1)) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.NORTH_WEST;
                           }

                           if(k1 == position.getX() + (i3 - 1) && l1 == i1) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.NORTH_EAST;
                           }

                           if(k1 == k3 && l1 == position.getZ() - (i3 - 1)) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.NORTH_EAST;
                           }

                           if(k1 == position.getX() - (i3 - 1) && l1 == j1) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.SOUTH_WEST;
                           }

                           if(k1 == j3 && l1 == position.getZ() + (i3 - 1)) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.SOUTH_WEST;
                           }

                           if(k1 == position.getX() + (i3 - 1) && l1 == j1) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.SOUTH_EAST;
                           }

                           if(k1 == k3 && l1 == position.getZ() + (i3 - 1)) {
                              blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.SOUTH_EAST;
                           }
                        }

                        if(blockhugemushroom$enumtype == BlockHugeMushroom.EnumType.CENTER && k2 < position.getY() + i) {
                           blockhugemushroom$enumtype = BlockHugeMushroom.EnumType.ALL_INSIDE;
                        }

                        if(position.getY() >= position.getY() + i - 1 || blockhugemushroom$enumtype != BlockHugeMushroom.EnumType.ALL_INSIDE) {
                           BlockPos blockpos = new BlockPos(k1, k2, l1);
                           if(!worldIn.getBlockState(blockpos).getBlock().isFullBlock()) {
                              this.setBlockAndNotifyAdequately(worldIn, blockpos, this.mushroomType.getDefaultState().withProperty(BlockHugeMushroom.VARIANT, blockhugemushroom$enumtype));
                           }
                        }
                     }
                  }
               }

               for(int l2 = 0; l2 < i; ++l2) {
                  Block block2 = worldIn.getBlockState(position.up(l2)).getBlock();
                  if(!block2.isFullBlock()) {
                     this.setBlockAndNotifyAdequately(worldIn, position.up(l2), this.mushroomType.getDefaultState().withProperty(BlockHugeMushroom.VARIANT, BlockHugeMushroom.EnumType.STEM));
                  }
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }
}
