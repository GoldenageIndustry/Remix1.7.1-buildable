package net.minecraft.world;

import com.google.common.collect.Sets;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;

public final class SpawnerAnimals {
   private static final int MOB_COUNT_DIV = (int)Math.pow(17.0D, 2.0D);
   private final Set<ChunkCoordIntPair> eligibleChunksForSpawning = Sets.<ChunkCoordIntPair>newHashSet();

   public int findChunksForSpawning(WorldServer p_77192_1_, boolean spawnHostileMobs, boolean spawnPeacefulMobs, boolean p_77192_4_) {
      if(!spawnHostileMobs && !spawnPeacefulMobs) {
         return 0;
      } else {
         this.eligibleChunksForSpawning.clear();
         int i = 0;

         for(EntityPlayer entityplayer : p_77192_1_.playerEntities) {
            if(!entityplayer.isSpectator()) {
               int j = MathHelper.floor_double(entityplayer.posX / 16.0D);
               int k = MathHelper.floor_double(entityplayer.posZ / 16.0D);
               byte b0 = 8;

               for(int l = -b0; l <= b0; ++l) {
                  for(int i1 = -b0; i1 <= b0; ++i1) {
                     boolean flag = l == -b0 || l == b0 || i1 == -b0 || i1 == b0;
                     ChunkCoordIntPair chunkcoordintpair = new ChunkCoordIntPair(l + j, i1 + k);
                     if(!this.eligibleChunksForSpawning.contains(chunkcoordintpair)) {
                        ++i;
                        if(!flag && p_77192_1_.getWorldBorder().contains(chunkcoordintpair)) {
                           this.eligibleChunksForSpawning.add(chunkcoordintpair);
                        }
                     }
                  }
               }
            }
         }

         int k3 = 0;
         BlockPos blockpos2 = p_77192_1_.getSpawnPoint();

         for(EnumCreatureType enumcreaturetype : EnumCreatureType.values()) {
            if((!enumcreaturetype.getPeacefulCreature() || spawnPeacefulMobs) && (enumcreaturetype.getPeacefulCreature() || spawnHostileMobs) && (!enumcreaturetype.getAnimal() || p_77192_4_)) {
               int l3 = p_77192_1_.countEntities(enumcreaturetype.getCreatureClass());
               int i4 = enumcreaturetype.getMaxNumberOfCreature() * i / MOB_COUNT_DIV;
               if(l3 <= i4) {
                  label374:
                  for(ChunkCoordIntPair chunkcoordintpair1 : this.eligibleChunksForSpawning) {
                     BlockPos blockpos = getRandomChunkPosition(p_77192_1_, chunkcoordintpair1.chunkXPos, chunkcoordintpair1.chunkZPos);
                     int j1 = blockpos.getX();
                     int k1 = blockpos.getY();
                     int l1 = blockpos.getZ();
                     Block block = p_77192_1_.getBlockState(blockpos).getBlock();
                     if(!block.isNormalCube()) {
                        int i2 = 0;

                        for(int j2 = 0; j2 < 3; ++j2) {
                           int k2 = j1;
                           int l2 = k1;
                           int i3 = l1;
                           byte b1 = 6;
                           BiomeGenBase.SpawnListEntry biomegenbase$spawnlistentry = null;
                           IEntityLivingData ientitylivingdata = null;

                           for(int j3 = 0; j3 < 4; ++j3) {
                              k2 += p_77192_1_.rand.nextInt(b1) - p_77192_1_.rand.nextInt(b1);
                              l2 += p_77192_1_.rand.nextInt(1) - p_77192_1_.rand.nextInt(1);
                              i3 += p_77192_1_.rand.nextInt(b1) - p_77192_1_.rand.nextInt(b1);
                              BlockPos blockpos1 = new BlockPos(k2, l2, i3);
                              float f = (float)k2 + 0.5F;
                              float f1 = (float)i3 + 0.5F;
                              if(!p_77192_1_.isAnyPlayerWithinRangeAt((double)f, (double)l2, (double)f1, 24.0D) && blockpos2.distanceSq((double)f, (double)l2, (double)f1) >= 576.0D) {
                                 if(biomegenbase$spawnlistentry == null) {
                                    biomegenbase$spawnlistentry = p_77192_1_.getSpawnListEntryForTypeAt(enumcreaturetype, blockpos1);
                                    if(biomegenbase$spawnlistentry == null) {
                                       break;
                                    }
                                 }

                                 if(p_77192_1_.canCreatureTypeSpawnHere(enumcreaturetype, biomegenbase$spawnlistentry, blockpos1) && canCreatureTypeSpawnAtLocation(EntitySpawnPlacementRegistry.getPlacementForEntity(biomegenbase$spawnlistentry.entityClass), p_77192_1_, blockpos1)) {
                                    EntityLiving entityliving;
                                    try {
                                       entityliving = (EntityLiving)biomegenbase$spawnlistentry.entityClass.getConstructor(new Class[]{World.class}).newInstance(new Object[]{p_77192_1_});
                                    } catch (Exception exception) {
                                       exception.printStackTrace();
                                       return k3;
                                    }

                                    entityliving.setLocationAndAngles((double)f, (double)l2, (double)f1, p_77192_1_.rand.nextFloat() * 360.0F, 0.0F);
                                    if(entityliving.getCanSpawnHere() && entityliving.isNotColliding()) {
                                       ientitylivingdata = entityliving.onInitialSpawn(p_77192_1_.getDifficultyForLocation(new BlockPos(entityliving)), ientitylivingdata);
                                       if(entityliving.isNotColliding()) {
                                          ++i2;
                                          p_77192_1_.spawnEntityInWorld(entityliving);
                                       }

                                       if(i2 >= entityliving.getMaxSpawnedInChunk()) {
                                          continue label374;
                                       }
                                    }

                                    k3 += i2;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return k3;
      }
   }

   protected static BlockPos getRandomChunkPosition(World worldIn, int x, int z) {
      Chunk chunk = worldIn.getChunkFromChunkCoords(x, z);
      int i = x * 16 + worldIn.rand.nextInt(16);
      int j = z * 16 + worldIn.rand.nextInt(16);
      int k = MathHelper.func_154354_b(chunk.getHeight(new BlockPos(i, 0, j)) + 1, 16);
      int l = worldIn.rand.nextInt(k > 0?k:chunk.getTopFilledSegment() + 16 - 1);
      return new BlockPos(i, l, j);
   }

   public static boolean canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType p_180267_0_, World worldIn, BlockPos pos) {
      if(!worldIn.getWorldBorder().contains(pos)) {
         return false;
      } else {
         Block block = worldIn.getBlockState(pos).getBlock();
         if(p_180267_0_ == EntityLiving.SpawnPlacementType.IN_WATER) {
            return block.getMaterial().isLiquid() && worldIn.getBlockState(pos.down()).getBlock().getMaterial().isLiquid() && !worldIn.getBlockState(pos.up()).getBlock().isNormalCube();
         } else {
            BlockPos blockpos = pos.down();
            if(!World.doesBlockHaveSolidTopSurface(worldIn, blockpos)) {
               return false;
            } else {
               Block block1 = worldIn.getBlockState(blockpos).getBlock();
               boolean flag = block1 != Blocks.bedrock && block1 != Blocks.barrier;
               return flag && !block.isNormalCube() && !block.getMaterial().isLiquid() && !worldIn.getBlockState(pos.up()).getBlock().isNormalCube();
            }
         }
      }
   }

   public static void performWorldGenSpawning(World worldIn, BiomeGenBase p_77191_1_, int p_77191_2_, int p_77191_3_, int p_77191_4_, int p_77191_5_, Random p_77191_6_) {
      List list = p_77191_1_.getSpawnableList(EnumCreatureType.CREATURE);
      if(!list.isEmpty()) {
         while(p_77191_6_.nextFloat() < p_77191_1_.getSpawningChance()) {
            BiomeGenBase.SpawnListEntry biomegenbase$spawnlistentry = (BiomeGenBase.SpawnListEntry)WeightedRandom.getRandomItem(worldIn.rand, list);
            int i = biomegenbase$spawnlistentry.minGroupCount + p_77191_6_.nextInt(1 + biomegenbase$spawnlistentry.maxGroupCount - biomegenbase$spawnlistentry.minGroupCount);
            IEntityLivingData ientitylivingdata = null;
            int j = p_77191_2_ + p_77191_6_.nextInt(p_77191_4_);
            int k = p_77191_3_ + p_77191_6_.nextInt(p_77191_5_);
            int l = j;
            int i1 = k;

            for(int j1 = 0; j1 < i; ++j1) {
               boolean flag = false;

               for(int k1 = 0; !flag && k1 < 4; ++k1) {
                  BlockPos blockpos = worldIn.getTopSolidOrLiquidBlock(new BlockPos(j, 0, k));
                  if(canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType.ON_GROUND, worldIn, blockpos)) {
                     EntityLiving entityliving;
                     try {
                        entityliving = (EntityLiving)biomegenbase$spawnlistentry.entityClass.getConstructor(new Class[]{World.class}).newInstance(new Object[]{worldIn});
                     } catch (Exception exception) {
                        exception.printStackTrace();
                        continue;
                     }

                     entityliving.setLocationAndAngles((double)((float)j + 0.5F), (double)blockpos.getY(), (double)((float)k + 0.5F), p_77191_6_.nextFloat() * 360.0F, 0.0F);
                     worldIn.spawnEntityInWorld(entityliving);
                     ientitylivingdata = entityliving.onInitialSpawn(worldIn.getDifficultyForLocation(new BlockPos(entityliving)), ientitylivingdata);
                     flag = true;
                  }

                  j += p_77191_6_.nextInt(5) - p_77191_6_.nextInt(5);

                  for(k += p_77191_6_.nextInt(5) - p_77191_6_.nextInt(5); j < p_77191_2_ || j >= p_77191_2_ + p_77191_4_ || k < p_77191_3_ || k >= p_77191_3_ + p_77191_4_; k = i1 + p_77191_6_.nextInt(5) - p_77191_6_.nextInt(5)) {
                     j = l + p_77191_6_.nextInt(5) - p_77191_6_.nextInt(5);
                  }
               }
            }
         }

      }
   }
}
