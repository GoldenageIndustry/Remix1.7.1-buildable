package optifine;

import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.NbtTagValue;
import optifine.RandomMobsRule;
import optifine.RangeInt;
import optifine.RangeListInt;
import optifine.VillagerProfession;

public class RandomMobsProperties {
   public String name = null;
   public String basePath = null;
   public ResourceLocation[] resourceLocations = null;
   public RandomMobsRule[] rules = null;

   public RandomMobsProperties(String s, ResourceLocation[] aresourcelocation) {
      ConnectedParser connectedparser = new ConnectedParser("RandomMobs");
      this.name = connectedparser.parseName(s);
      this.basePath = connectedparser.parseBasePath(s);
      this.resourceLocations = aresourcelocation;
   }

   public RandomMobsProperties(Properties properties, String s, ResourceLocation resourcelocation) {
      ConnectedParser connectedparser = new ConnectedParser("RandomMobs");
      this.name = connectedparser.parseName(s);
      this.basePath = connectedparser.parseBasePath(s);
      this.rules = this.parseRules(properties, s, resourcelocation, connectedparser);
   }

   public ResourceLocation getTextureLocation(ResourceLocation resourcelocation, EntityLiving entityliving) {
      if(this.rules != null) {
         for(int i = 0; i < this.rules.length; ++i) {
            RandomMobsRule randommobsrule = this.rules[i];
            if(randommobsrule.matches(entityliving)) {
               return randommobsrule.getTextureLocation(resourcelocation, entityliving.randomMobsId);
            }
         }
      }

      if(this.resourceLocations != null) {
         int j = entityliving.randomMobsId;
         int k = j % this.resourceLocations.length;
         return this.resourceLocations[k];
      } else {
         return resourcelocation;
      }
   }

   private RandomMobsRule[] parseRules(Properties properties, String s, ResourceLocation resourcelocation, ConnectedParser connectedparser) {
      ArrayList arraylist = new ArrayList();
      int i = properties.size();

      for(int j = 0; j < i; ++j) {
         int k = j + 1;
         String s1 = properties.getProperty("skins." + k);
         if(s1 != null) {
            int[] aint = connectedparser.parseIntList(s1);
            int[] aint1 = connectedparser.parseIntList(properties.getProperty("weights." + k));
            BiomeGenBase[] abiomegenbase = connectedparser.parseBiomes(properties.getProperty("biomes." + k));
            RangeListInt rangelistint = connectedparser.parseRangeListInt(properties.getProperty("heights." + k));
            if(rangelistint == null) {
               rangelistint = this.parseMinMaxHeight(properties, k);
            }

            NbtTagValue nbttagvalue = connectedparser.parseNbtTagValue("name", properties.getProperty("name." + k));
            VillagerProfession[] avillagerprofession = connectedparser.parseProfessions(properties.getProperty("professions." + k));
            RandomMobsRule randommobsrule = new RandomMobsRule(resourcelocation, k, aint, aint1, abiomegenbase, rangelistint, nbttagvalue, avillagerprofession);
            if(randommobsrule.isValid(s)) {
               arraylist.add(randommobsrule);
            }
         }
      }

      RandomMobsRule[] arandommobsrule = (RandomMobsRule[])((RandomMobsRule[])arraylist.toArray(new RandomMobsRule[arraylist.size()]));
      return arandommobsrule;
   }

   private RangeListInt parseMinMaxHeight(Properties properties, int i) {
      String s = properties.getProperty("minHeight." + i);
      String s1 = properties.getProperty("maxHeight." + i);
      if(s == null && s1 == null) {
         return null;
      } else {
         int j = 0;
         if(s != null) {
            j = Config.parseInt(s, -1);
            if(j < 0) {
               Config.warn("Invalid minHeight: " + s);
               return null;
            }
         }

         int k = 256;
         if(s1 != null) {
            k = Config.parseInt(s1, -1);
            if(k < 0) {
               Config.warn("Invalid maxHeight: " + s1);
               return null;
            }
         }

         if(k < 0) {
            Config.warn("Invalid minHeight, maxHeight: " + s + ", " + s1);
            return null;
         } else {
            RangeListInt rangelistint = new RangeListInt();
            rangelistint.addRange(new RangeInt(j, k));
            return rangelistint;
         }
      }
   }

   public boolean isValid(String s) {
      if(this.resourceLocations == null && this.rules == null) {
         Config.warn("No skins specified: " + s);
         return false;
      } else {
         if(this.rules != null) {
            for(int i = 0; i < this.rules.length; ++i) {
               RandomMobsRule randommobsrule = this.rules[i];
               if(!randommobsrule.isValid(s)) {
                  return false;
               }
            }
         }

         if(this.resourceLocations != null) {
            for(int j = 0; j < this.resourceLocations.length; ++j) {
               ResourceLocation resourcelocation = this.resourceLocations[j];
               if(!Config.hasResource(resourcelocation)) {
                  Config.warn("Texture not found: " + resourcelocation.getResourcePath());
                  return false;
               }
            }
         }

         return true;
      }
   }
}
