package optifine;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import optifine.Config;
import optifine.DynamicLight;
import optifine.DynamicLightsMap;

public class DynamicLights {
   private static DynamicLightsMap mapDynamicLights = new DynamicLightsMap();
   private static long timeUpdateMs = 0L;
   private static final double MAX_DIST = 7.5D;
   private static final double MAX_DIST_SQ = 56.25D;
   private static final int LIGHT_LEVEL_MAX = 15;
   private static final int LIGHT_LEVEL_FIRE = 15;
   private static final int LIGHT_LEVEL_BLAZE = 10;
   private static final int LIGHT_LEVEL_MAGMA_CUBE = 8;
   private static final int LIGHT_LEVEL_MAGMA_CUBE_CORE = 13;
   private static final int LIGHT_LEVEL_GLOWSTONE_DUST = 8;
   private static final int LIGHT_LEVEL_PRISMARINE_CRYSTALS = 8;

   public static void entityAdded(Entity var0, RenderGlobal var1) {
   }

   public static void entityRemoved(Entity entity, RenderGlobal renderglobal) {
      synchronized(mapDynamicLights) {
         DynamicLight dynamiclight = mapDynamicLights.remove(entity.getEntityId());
         if(dynamiclight != null) {
            dynamiclight.updateLitChunks(renderglobal);
         }

      }
   }

   public static void update(RenderGlobal renderglobal) {
      long i = System.currentTimeMillis();
      if(i >= timeUpdateMs + 50L) {
         timeUpdateMs = i;
         synchronized(mapDynamicLights) {
            updateMapDynamicLights(renderglobal);
            if(mapDynamicLights.size() > 0) {
               List list = mapDynamicLights.valueList();

               for(int j = 0; j < list.size(); ++j) {
                  DynamicLight dynamiclight = (DynamicLight)list.get(j);
                  dynamiclight.update(renderglobal);
               }

            }
         }
      }
   }

   private static void updateMapDynamicLights(RenderGlobal renderglobal) {
      WorldClient worldclient = renderglobal.getWorld();
      if(worldclient != null) {
         for(Entity entity : worldclient.getLoadedEntityList()) {
            int i = getLightLevel(entity);
            if(i > 0) {
               int j = entity.getEntityId();
               DynamicLight dynamiclight = mapDynamicLights.get(j);
               if(dynamiclight == null) {
                  dynamiclight = new DynamicLight(entity);
                  mapDynamicLights.put(j, dynamiclight);
               }
            } else {
               int k = entity.getEntityId();
               DynamicLight dynamiclight1 = mapDynamicLights.remove(k);
               if(dynamiclight1 != null) {
                  dynamiclight1.updateLitChunks(renderglobal);
               }
            }
         }

      }
   }

   public static int getCombinedLight(BlockPos blockpos, int i) {
      double d0 = getLightLevel(blockpos);
      i = getCombinedLight(d0, i);
      return i;
   }

   public static int getCombinedLight(Entity entity, int i) {
      double d0 = (double)getLightLevel(entity);
      i = getCombinedLight(d0, i);
      return i;
   }

   public static int getCombinedLight(double d0, int i) {
      if(d0 > 0.0D) {
         int j = (int)(d0 * 16.0D);
         int k = i & 255;
         if(j > k) {
            i = i & -256;
            i = i | j;
         }
      }

      return i;
   }

   public static double getLightLevel(BlockPos blockpos) {
      double d0 = 0.0D;
      synchronized(mapDynamicLights) {
         List list = mapDynamicLights.valueList();

         for(int i = 0; i < list.size(); ++i) {
            DynamicLight dynamiclight = (DynamicLight)list.get(i);
            int j = dynamiclight.getLastLightLevel();
            if(j > 0) {
               double d1 = dynamiclight.getLastPosX();
               double d2 = dynamiclight.getLastPosY();
               double d3 = dynamiclight.getLastPosZ();
               double d4 = (double)blockpos.getX() - d1;
               double d5 = (double)blockpos.getY() - d2;
               double d6 = (double)blockpos.getZ() - d3;
               double d7 = d4 * d4 + d5 * d5 + d6 * d6;
               if(dynamiclight.isUnderwater() && !Config.isClearWater()) {
                  j = Config.limit(j - 2, 0, 15);
                  d7 *= 2.0D;
               }

               if(d7 <= 56.25D) {
                  double d8 = Math.sqrt(d7);
                  double d9 = 1.0D - d8 / 7.5D;
                  double d10 = d9 * (double)j;
                  if(d10 > d0) {
                     d0 = d10;
                  }
               }
            }
         }
      }

      double d11 = Config.limit(d0, 0.0D, 15.0D);
      return d11;
   }

   public static int getLightLevel(ItemStack itemstack) {
      if(itemstack == null) {
         return 0;
      } else {
         Item item = itemstack.getItem();
         if(item instanceof ItemBlock) {
            ItemBlock itemblock = (ItemBlock)item;
            Block block = itemblock.getBlock();
            if(block != null) {
               return block.getLightValue();
            }
         }

         return item == Items.lava_bucket?Blocks.lava.getLightValue():(item != Items.blaze_rod && item != Items.blaze_powder?(item == Items.glowstone_dust?8:(item == Items.prismarine_crystals?8:(item == Items.magma_cream?8:(item == Items.nether_star?Blocks.beacon.getLightValue() / 2:0)))):10);
      }
   }

   public static int getLightLevel(Entity entity) {
      if(entity == Config.getMinecraft().getRenderViewEntity() && !Config.isDynamicHandLight()) {
         return 0;
      } else {
         if(entity instanceof EntityPlayer) {
            EntityPlayer entityplayer = (EntityPlayer)entity;
            if(entityplayer.isSpectator()) {
               return 0;
            }
         }

         if(entity.isBurning()) {
            return 15;
         } else if(entity instanceof EntityFireball) {
            return 15;
         } else if(entity instanceof EntityTNTPrimed) {
            return 15;
         } else if(entity instanceof EntityBlaze) {
            EntityBlaze entityblaze = (EntityBlaze)entity;
            return entityblaze.func_70845_n()?15:10;
         } else if(entity instanceof EntityMagmaCube) {
            EntityMagmaCube entitymagmacube = (EntityMagmaCube)entity;
            return (double)entitymagmacube.squishFactor > 0.6D?13:8;
         } else {
            if(entity instanceof EntityCreeper) {
               EntityCreeper entitycreeper = (EntityCreeper)entity;
               if((double)entitycreeper.getCreeperFlashIntensity(0.0F) > 0.001D) {
                  return 15;
               }
            }

            if(entity instanceof EntityLivingBase) {
               EntityLivingBase entitylivingbase = (EntityLivingBase)entity;
               ItemStack itemstack2 = entitylivingbase.getHeldItem();
               int i = getLightLevel(itemstack2);
               ItemStack itemstack1 = entitylivingbase.getEquipmentInSlot(4);
               int j = getLightLevel(itemstack1);
               return Math.max(i, j);
            } else if(entity instanceof EntityItem) {
               EntityItem entityitem = (EntityItem)entity;
               ItemStack itemstack = getItemStack(entityitem);
               return getLightLevel(itemstack);
            } else {
               return 0;
            }
         }
      }
   }

   public static void removeLights(RenderGlobal renderglobal) {
      synchronized(mapDynamicLights) {
         List list = mapDynamicLights.valueList();

         for(int i = 0; i < list.size(); ++i) {
            DynamicLight dynamiclight = (DynamicLight)list.get(i);
            dynamiclight.updateLitChunks(renderglobal);
         }

         list.clear();
      }
   }

   public static void clear() {
      synchronized(mapDynamicLights) {
         mapDynamicLights.clear();
      }
   }

   public static int getCount() {
      synchronized(mapDynamicLights) {
         return mapDynamicLights.size();
      }
   }

   public static ItemStack getItemStack(EntityItem entityitem) {
      ItemStack itemstack = entityitem.getDataWatcher().getWatchableObjectItemStack(10);
      return itemstack;
   }
}
