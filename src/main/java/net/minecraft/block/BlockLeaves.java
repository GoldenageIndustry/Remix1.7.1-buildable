package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeavesBase;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public abstract class BlockLeaves extends BlockLeavesBase {
   public static final PropertyBool DECAYABLE = PropertyBool.create("decayable");
   public static final PropertyBool CHECK_DECAY = PropertyBool.create("check_decay");
   int[] surroundings;
   protected int iconIndex;
   protected boolean isTransparent;

   public BlockLeaves() {
      super(Material.leaves, false);
      this.setTickRandomly(true);
      this.setCreativeTab(CreativeTabs.tabDecorations);
      this.setHardness(0.2F);
      this.setLightOpacity(1);
      this.setStepSound(soundTypeGrass);
   }

   public int getBlockColor() {
      return ColorizerFoliage.getFoliageColor(0.5D, 1.0D);
   }

   public int getRenderColor(IBlockState state) {
      return ColorizerFoliage.getFoliageColorBasic();
   }

   public int colorMultiplier(IBlockAccess worldIn, BlockPos pos, int renderPass) {
      return BiomeColorHelper.getFoliageColorAtPos(worldIn, pos);
   }

   public void breakBlock(World worldIn, BlockPos pos, IBlockState state) {
      byte b0 = 1;
      int i = b0 + 1;
      int j = pos.getX();
      int k = pos.getY();
      int l = pos.getZ();
      if(worldIn.isAreaLoaded(new BlockPos(j - i, k - i, l - i), new BlockPos(j + i, k + i, l + i))) {
         for(int i1 = -b0; i1 <= b0; ++i1) {
            for(int j1 = -b0; j1 <= b0; ++j1) {
               for(int k1 = -b0; k1 <= b0; ++k1) {
                  BlockPos blockpos = pos.add(i1, j1, k1);
                  IBlockState iblockstate = worldIn.getBlockState(blockpos);
                  if(iblockstate.getBlock().getMaterial() == Material.leaves && !((Boolean)iblockstate.getValue(CHECK_DECAY)).booleanValue()) {
                     worldIn.setBlockState(blockpos, iblockstate.withProperty(CHECK_DECAY, Boolean.valueOf(true)), 4);
                  }
               }
            }
         }
      }

   }

   public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      if(!worldIn.isRemote) {
         if(((Boolean)state.getValue(CHECK_DECAY)).booleanValue() && ((Boolean)state.getValue(DECAYABLE)).booleanValue()) {
            byte b0 = 4;
            int i = b0 + 1;
            int j = pos.getX();
            int k = pos.getY();
            int l = pos.getZ();
            byte b1 = 32;
            int i1 = b1 * b1;
            int j1 = b1 / 2;
            if(this.surroundings == null) {
               this.surroundings = new int[b1 * b1 * b1];
            }

            if(worldIn.isAreaLoaded(new BlockPos(j - i, k - i, l - i), new BlockPos(j + i, k + i, l + i))) {
               BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

               for(int k1 = -b0; k1 <= b0; ++k1) {
                  for(int l1 = -b0; l1 <= b0; ++l1) {
                     for(int i2 = -b0; i2 <= b0; ++i2) {
                        Block block = worldIn.getBlockState(blockpos$mutableblockpos.func_181079_c(j + k1, k + l1, l + i2)).getBlock();
                        if(block != Blocks.log && block != Blocks.log2) {
                           if(block.getMaterial() == Material.leaves) {
                              this.surroundings[(k1 + j1) * i1 + (l1 + j1) * b1 + i2 + j1] = -2;
                           } else {
                              this.surroundings[(k1 + j1) * i1 + (l1 + j1) * b1 + i2 + j1] = -1;
                           }
                        } else {
                           this.surroundings[(k1 + j1) * i1 + (l1 + j1) * b1 + i2 + j1] = 0;
                        }
                     }
                  }
               }

               for(int k2 = 1; k2 <= 4; ++k2) {
                  for(int l2 = -b0; l2 <= b0; ++l2) {
                     for(int i3 = -b0; i3 <= b0; ++i3) {
                        for(int j3 = -b0; j3 <= b0; ++j3) {
                           if(this.surroundings[(l2 + j1) * i1 + (i3 + j1) * b1 + j3 + j1] == k2 - 1) {
                              if(this.surroundings[(l2 + j1 - 1) * i1 + (i3 + j1) * b1 + j3 + j1] == -2) {
                                 this.surroundings[(l2 + j1 - 1) * i1 + (i3 + j1) * b1 + j3 + j1] = k2;
                              }

                              if(this.surroundings[(l2 + j1 + 1) * i1 + (i3 + j1) * b1 + j3 + j1] == -2) {
                                 this.surroundings[(l2 + j1 + 1) * i1 + (i3 + j1) * b1 + j3 + j1] = k2;
                              }

                              if(this.surroundings[(l2 + j1) * i1 + (i3 + j1 - 1) * b1 + j3 + j1] == -2) {
                                 this.surroundings[(l2 + j1) * i1 + (i3 + j1 - 1) * b1 + j3 + j1] = k2;
                              }

                              if(this.surroundings[(l2 + j1) * i1 + (i3 + j1 + 1) * b1 + j3 + j1] == -2) {
                                 this.surroundings[(l2 + j1) * i1 + (i3 + j1 + 1) * b1 + j3 + j1] = k2;
                              }

                              if(this.surroundings[(l2 + j1) * i1 + (i3 + j1) * b1 + (j3 + j1 - 1)] == -2) {
                                 this.surroundings[(l2 + j1) * i1 + (i3 + j1) * b1 + (j3 + j1 - 1)] = k2;
                              }

                              if(this.surroundings[(l2 + j1) * i1 + (i3 + j1) * b1 + j3 + j1 + 1] == -2) {
                                 this.surroundings[(l2 + j1) * i1 + (i3 + j1) * b1 + j3 + j1 + 1] = k2;
                              }
                           }
                        }
                     }
                  }
               }
            }

            int j2 = this.surroundings[j1 * i1 + j1 * b1 + j1];
            if(j2 >= 0) {
               worldIn.setBlockState(pos, state.withProperty(CHECK_DECAY, Boolean.valueOf(false)), 4);
            } else {
               this.destroy(worldIn, pos);
            }
         }

      }
   }

   public void randomDisplayTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      if(worldIn.canLightningStrike(pos.up()) && !World.doesBlockHaveSolidTopSurface(worldIn, pos.down()) && rand.nextInt(15) == 1) {
         double d0 = (double)((float)pos.getX() + rand.nextFloat());
         double d1 = (double)pos.getY() - 0.05D;
         double d2 = (double)((float)pos.getZ() + rand.nextFloat());
         worldIn.spawnParticle(EnumParticleTypes.DRIP_WATER, d0, d1, d2, 0.0D, 0.0D, 0.0D, new int[0]);
      }

   }

   private void destroy(World worldIn, BlockPos pos) {
      this.dropBlockAsItem(worldIn, pos, worldIn.getBlockState(pos), 0);
      worldIn.setBlockToAir(pos);
   }

   public int quantityDropped(Random random) {
      return random.nextInt(20) == 0?1:0;
   }

   public Item getItemDropped(IBlockState state, Random rand, int fortune) {
      return Item.getItemFromBlock(Blocks.sapling);
   }

   public void dropBlockAsItemWithChance(World worldIn, BlockPos pos, IBlockState state, float chance, int fortune) {
      if(!worldIn.isRemote) {
         int i = this.getSaplingDropChance(state);
         if(fortune > 0) {
            i -= 2 << fortune;
            if(i < 10) {
               i = 10;
            }
         }

         if(worldIn.rand.nextInt(i) == 0) {
            Item item = this.getItemDropped(state, worldIn.rand, fortune);
            spawnAsEntity(worldIn, pos, new ItemStack(item, 1, this.damageDropped(state)));
         }

         i = 200;
         if(fortune > 0) {
            i -= 10 << fortune;
            if(i < 40) {
               i = 40;
            }
         }

         this.dropApple(worldIn, pos, state, i);
      }

   }

   protected void dropApple(World worldIn, BlockPos pos, IBlockState state, int chance) {
   }

   protected int getSaplingDropChance(IBlockState state) {
      return 20;
   }

   public boolean isOpaqueCube() {
      return !this.fancyGraphics;
   }

   public void setGraphicsLevel(boolean fancy) {
      this.isTransparent = fancy;
      this.fancyGraphics = fancy;
      this.iconIndex = fancy?0:1;
   }

   public EnumWorldBlockLayer getBlockLayer() {
      return this.isTransparent?EnumWorldBlockLayer.CUTOUT_MIPPED:EnumWorldBlockLayer.SOLID;
   }

   public boolean isVisuallyOpaque() {
      return false;
   }

   public abstract BlockPlanks.EnumType getWoodType(int var1);
}
