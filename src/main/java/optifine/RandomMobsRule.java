package optifine;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.Matches;
import optifine.MathUtils;
import optifine.NbtTagValue;
import optifine.RandomMobs;
import optifine.RangeListInt;
import optifine.Reflector;
import optifine.VillagerProfession;

public class RandomMobsRule {
   private ResourceLocation baseResLoc = null;
   private int index;
   private int[] skins = null;
   private ResourceLocation[] resourceLocations = null;
   private int[] weights = null;
   private BiomeGenBase[] biomes = null;
   private RangeListInt heights = null;
   private NbtTagValue nbtName = null;
   public int[] sumWeights = null;
   public int sumAllWeights = 1;
   private VillagerProfession[] professions = null;

   public RandomMobsRule(ResourceLocation resourcelocation, int i, int[] aint, int[] aint1, BiomeGenBase[] abiomegenbase, RangeListInt rangelistint, NbtTagValue nbttagvalue, VillagerProfession[] avillagerprofession) {
      this.baseResLoc = resourcelocation;
      this.index = i;
      this.skins = aint;
      this.weights = aint1;
      this.biomes = abiomegenbase;
      this.heights = rangelistint;
      this.nbtName = nbttagvalue;
      this.professions = avillagerprofession;
   }

   public boolean isValid(String s) {
      if(this.skins != null && this.skins.length != 0) {
         if(this.resourceLocations != null) {
            return true;
         } else {
            this.resourceLocations = new ResourceLocation[this.skins.length];
            ResourceLocation resourcelocation = RandomMobs.getMcpatcherLocation(this.baseResLoc);
            if(resourcelocation == null) {
               Config.warn("Invalid path: " + this.baseResLoc.getResourcePath());
               return false;
            } else {
               for(int i = 0; i < this.resourceLocations.length; ++i) {
                  int j = this.skins[i];
                  if(j <= 1) {
                     this.resourceLocations[i] = this.baseResLoc;
                  } else {
                     ResourceLocation resourcelocation1 = RandomMobs.getLocationIndexed(resourcelocation, j);
                     if(resourcelocation1 == null) {
                        Config.warn("Invalid path: " + this.baseResLoc.getResourcePath());
                        return false;
                     }

                     if(!Config.hasResource(resourcelocation1)) {
                        Config.warn("Texture not found: " + resourcelocation1.getResourcePath());
                        return false;
                     }

                     this.resourceLocations[i] = resourcelocation1;
                  }
               }

               if(this.weights != null) {
                  if(this.weights.length > this.resourceLocations.length) {
                     Config.warn("More weights defined than skins, trimming weights: " + s);
                     int[] aint = new int[this.resourceLocations.length];
                     System.arraycopy(this.weights, 0, aint, 0, aint.length);
                     this.weights = aint;
                  }

                  if(this.weights.length < this.resourceLocations.length) {
                     Config.warn("Less weights defined than skins, expanding weights: " + s);
                     int[] aint1 = new int[this.resourceLocations.length];
                     System.arraycopy(this.weights, 0, aint1, 0, this.weights.length);
                     int l = MathUtils.getAverage(this.weights);

                     for(int j1 = this.weights.length; j1 < aint1.length; ++j1) {
                        aint1[j1] = l;
                     }

                     this.weights = aint1;
                  }

                  this.sumWeights = new int[this.weights.length];
                  int k = 0;

                  for(int i1 = 0; i1 < this.weights.length; ++i1) {
                     if(this.weights[i1] < 0) {
                        Config.warn("Invalid weight: " + this.weights[i1]);
                        return false;
                     }

                     k += this.weights[i1];
                     this.sumWeights[i1] = k;
                  }

                  this.sumAllWeights = k;
                  if(this.sumAllWeights <= 0) {
                     Config.warn("Invalid sum of all weights: " + k);
                     this.sumAllWeights = 1;
                  }
               }

               if(this.professions == ConnectedParser.PROFESSIONS_INVALID) {
                  Config.warn("Invalid professions or careers: " + s);
                  return false;
               } else {
                  return true;
               }
            }
         }
      } else {
         Config.warn("Invalid skins for rule: " + this.index);
         return false;
      }
   }

   public boolean matches(EntityLiving entityliving) {
      if(!Matches.biome(entityliving.spawnBiome, this.biomes)) {
         return false;
      } else if(this.heights != null && entityliving.spawnPosition != null) {
         return this.heights.isInRange(entityliving.spawnPosition.getY());
      } else {
         if(this.nbtName != null) {
            String s = entityliving.hasCustomName()?entityliving.getCustomNameTag():null;
            if(!this.nbtName.matchesValue(s)) {
               return false;
            }
         }

         if(this.professions != null && entityliving instanceof EntityVillager) {
            EntityVillager entityvillager = (EntityVillager)entityliving;
            int i = entityvillager.getProfession();
            int j = Reflector.getFieldValueInt(entityvillager, Reflector.EntityVillager_careerId, -1);
            if(i < 0 || j < 0) {
               return false;
            }

            boolean flag = false;

            for(int k = 0; k < this.professions.length; ++k) {
               VillagerProfession villagerprofession = this.professions[k];
               if(villagerprofession.matches(i, j)) {
                  flag = true;
                  break;
               }
            }

            if(!flag) {
               return false;
            }
         }

         return true;
      }
   }

   public ResourceLocation getTextureLocation(ResourceLocation resourcelocation, int i) {
      if(this.resourceLocations != null && this.resourceLocations.length != 0) {
         int j = 0;
         if(this.weights == null) {
            j = i % this.resourceLocations.length;
         } else {
            int k = i % this.sumAllWeights;

            for(int l = 0; l < this.sumWeights.length; ++l) {
               if(this.sumWeights[l] > k) {
                  j = l;
                  break;
               }
            }
         }

         return this.resourceLocations[j];
      } else {
         return resourcelocation;
      }
   }
}
