package optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import optifine.Config;
import optifine.RandomMobsProperties;
import optifine.Reflector;

public class RandomMobs {
   private static Map locationProperties = new HashMap();
   private static RenderGlobal renderGlobal = null;
   private static boolean initialized = false;
   private static Random random = new Random();
   private static boolean working = false;
   public static final String SUFFIX_PNG = ".png";
   public static final String SUFFIX_PROPERTIES = ".properties";
   public static final String PREFIX_TEXTURES_ENTITY = "textures/entity/";
   public static final String PREFIX_MCPATCHER_MOB = "mcpatcher/mob/";
   private static final String[] DEPENDANT_SUFFIXES = new String[]{"_armor", "_eyes", "_exploding", "_shooting", "_fur", "_eyes", "_invulnerable", "_angry", "_tame", "_collar"};

   public static void entityLoaded(Entity entity, World world) {
      if(entity instanceof EntityLiving) {
         if(world != null) {
            EntityLiving entityliving = (EntityLiving)entity;
            entityliving.spawnPosition = entityliving.getPosition();
            entityliving.spawnBiome = world.getBiomeGenForCoords(entityliving.spawnPosition);
            UUID uuid = entityliving.getUniqueID();
            if(entityliving instanceof EntityVillager) {
               updateEntityVillager(uuid, (EntityVillager)entityliving);
            }

            long i = uuid.getLeastSignificantBits();
            int j = (int)(i & 2147483647L);
            entityliving.randomMobsId = j;
         }
      }
   }

   private static void updateEntityVillager(UUID uuid, EntityVillager entityvillager) {
      Entity entity = Config.getIntegratedServerEntity(uuid);
      if(entity instanceof EntityVillager) {
         EntityVillager entityvillager1 = (EntityVillager)entity;
         int i = entityvillager1.getProfession();
         entityvillager.setProfession(i);
         int j = Reflector.getFieldValueInt(entityvillager1, Reflector.EntityVillager_careerId, 0);
         Reflector.setFieldValueInt(entityvillager, Reflector.EntityVillager_careerId, j);
         int k = Reflector.getFieldValueInt(entityvillager1, Reflector.EntityVillager_careerLevel, 0);
         Reflector.setFieldValueInt(entityvillager, Reflector.EntityVillager_careerLevel, k);
      }
   }

   public static void worldChanged(World var0, World world) {
      if(world != null) {
         List list = world.getLoadedEntityList();

         for(int i = 0; i < list.size(); ++i) {
            Entity entity = (Entity)list.get(i);
            entityLoaded(entity, world);
         }
      }

   }

   public static ResourceLocation getTextureLocation(ResourceLocation resourcelocation) {
      if(working) {
         return resourcelocation;
      } else {
         ResourceLocation resourcelocation1;
         try {
            working = true;
            if(!initialized) {
               initialize();
            }

            if(renderGlobal != null) {
               Entity entity = renderGlobal.renderedEntity;
               if(!(entity instanceof EntityLiving)) {
                  ResourceLocation resourcelocation3 = resourcelocation;
                  return resourcelocation3;
               }

               EntityLiving entityliving = (EntityLiving)entity;
               String s = resourcelocation.getResourcePath();
               if(!s.startsWith("textures/entity/")) {
                  ResourceLocation resourcelocation4 = resourcelocation;
                  return resourcelocation4;
               }

               RandomMobsProperties randommobsproperties = getProperties(resourcelocation);
               if(randommobsproperties == null) {
                  ResourceLocation resourcelocation5 = resourcelocation;
                  return resourcelocation5;
               }

               ResourceLocation resourcelocation2 = randommobsproperties.getTextureLocation(resourcelocation, entityliving);
               return resourcelocation2;
            }

            resourcelocation1 = resourcelocation;
         } finally {
            working = false;
         }

         return resourcelocation1;
      }
   }

   private static RandomMobsProperties getProperties(ResourceLocation resourcelocation) {
      String s = resourcelocation.getResourcePath();
      RandomMobsProperties randommobsproperties = (RandomMobsProperties)locationProperties.get(s);
      if(randommobsproperties == null) {
         randommobsproperties = makeProperties(resourcelocation);
         locationProperties.put(s, randommobsproperties);
      }

      return randommobsproperties;
   }

   private static RandomMobsProperties makeProperties(ResourceLocation resourcelocation) {
      String s = resourcelocation.getResourcePath();
      ResourceLocation resourcelocation1 = getPropertyLocation(resourcelocation);
      if(resourcelocation1 != null) {
         RandomMobsProperties randommobsproperties = parseProperties(resourcelocation1, resourcelocation);
         if(randommobsproperties != null) {
            return randommobsproperties;
         }
      }

      ResourceLocation[] aresourcelocation = getTextureVariants(resourcelocation);
      return new RandomMobsProperties(s, aresourcelocation);
   }

   private static RandomMobsProperties parseProperties(ResourceLocation resourcelocation, ResourceLocation resourcelocation1) {
      try {
         String s = resourcelocation.getResourcePath();
         Config.dbg("RandomMobs: " + resourcelocation1.getResourcePath() + ", properties: " + s);
         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            Config.warn("RandomMobs properties not found: " + s);
            return null;
         } else {
            Properties properties = new Properties();
            properties.load(inputstream);
            inputstream.close();
            RandomMobsProperties randommobsproperties = new RandomMobsProperties(properties, s, resourcelocation1);
            return !randommobsproperties.isValid(s)?null:randommobsproperties;
         }
      } catch (FileNotFoundException var6) {
         Config.warn("RandomMobs file not found: " + resourcelocation1.getResourcePath());
         return null;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return null;
      }
   }

   private static ResourceLocation getPropertyLocation(ResourceLocation resourcelocation) {
      ResourceLocation resourcelocation1 = getMcpatcherLocation(resourcelocation);
      if(resourcelocation1 == null) {
         return null;
      } else {
         String s = resourcelocation1.getResourceDomain();
         String s1 = resourcelocation1.getResourcePath();
         String s2 = s1;
         if(s1.endsWith(".png")) {
            s2 = s1.substring(0, s1.length() - ".png".length());
         }

         String s3 = s2 + ".properties";
         ResourceLocation resourcelocation2 = new ResourceLocation(s, s3);
         if(Config.hasResource(resourcelocation2)) {
            return resourcelocation2;
         } else {
            String s4 = getParentPath(s2);
            if(s4 == null) {
               return null;
            } else {
               ResourceLocation resourcelocation3 = new ResourceLocation(s, s4 + ".properties");
               return Config.hasResource(resourcelocation3)?resourcelocation3:null;
            }
         }
      }
   }

   public static ResourceLocation getMcpatcherLocation(ResourceLocation resourcelocation) {
      String s = resourcelocation.getResourcePath();
      if(!s.startsWith("textures/entity/")) {
         return null;
      } else {
         String s1 = "mcpatcher/mob/" + s.substring("textures/entity/".length());
         return new ResourceLocation(resourcelocation.getResourceDomain(), s1);
      }
   }

   public static ResourceLocation getLocationIndexed(ResourceLocation resourcelocation, int i) {
      if(resourcelocation == null) {
         return null;
      } else {
         String s = resourcelocation.getResourcePath();
         int j = s.lastIndexOf(46);
         if(j < 0) {
            return null;
         } else {
            String s1 = s.substring(0, j);
            String s2 = s.substring(j);
            String s3 = s1 + i + s2;
            ResourceLocation resourcelocation1 = new ResourceLocation(resourcelocation.getResourceDomain(), s3);
            return resourcelocation1;
         }
      }
   }

   private static String getParentPath(String s) {
      for(int i = 0; i < DEPENDANT_SUFFIXES.length; ++i) {
         String s1 = DEPENDANT_SUFFIXES[i];
         if(s.endsWith(s1)) {
            String s2 = s.substring(0, s.length() - s1.length());
            return s2;
         }
      }

      return null;
   }

   private static ResourceLocation[] getTextureVariants(ResourceLocation resourcelocation) {
      ArrayList arraylist = new ArrayList();
      arraylist.add(resourcelocation);
      ResourceLocation resourcelocation1 = getMcpatcherLocation(resourcelocation);
      if(resourcelocation1 == null) {
         return null;
      } else {
         for(int i = 1; i < arraylist.size() + 10; ++i) {
            int j = i + 1;
            ResourceLocation resourcelocation2 = getLocationIndexed(resourcelocation1, j);
            if(Config.hasResource(resourcelocation2)) {
               arraylist.add(resourcelocation2);
            }
         }

         if(arraylist.size() <= 1) {
            return null;
         } else {
            ResourceLocation[] aresourcelocation = (ResourceLocation[])((ResourceLocation[])arraylist.toArray(new ResourceLocation[arraylist.size()]));
            Config.dbg("RandomMobs: " + resourcelocation.getResourcePath() + ", variants: " + aresourcelocation.length);
            return aresourcelocation;
         }
      }
   }

   public static void resetTextures() {
      locationProperties.clear();
      if(Config.isRandomMobs()) {
         initialize();
      }

   }

   private static void initialize() {
      renderGlobal = Config.getRenderGlobal();
      if(renderGlobal != null) {
         initialized = true;
         ArrayList arraylist = new ArrayList();
         arraylist.add("bat");
         arraylist.add("blaze");
         arraylist.add("cat/black");
         arraylist.add("cat/ocelot");
         arraylist.add("cat/red");
         arraylist.add("cat/siamese");
         arraylist.add("chicken");
         arraylist.add("cow/cow");
         arraylist.add("cow/mooshroom");
         arraylist.add("creeper/creeper");
         arraylist.add("enderman/enderman");
         arraylist.add("enderman/enderman_eyes");
         arraylist.add("ghast/ghast");
         arraylist.add("ghast/ghast_shooting");
         arraylist.add("iron_golem");
         arraylist.add("pig/pig");
         arraylist.add("sheep/sheep");
         arraylist.add("sheep/sheep_fur");
         arraylist.add("silverfish");
         arraylist.add("skeleton/skeleton");
         arraylist.add("skeleton/wither_skeleton");
         arraylist.add("slime/slime");
         arraylist.add("slime/magmacube");
         arraylist.add("snowman");
         arraylist.add("spider/cave_spider");
         arraylist.add("spider/spider");
         arraylist.add("spider_eyes");
         arraylist.add("squid");
         arraylist.add("villager/villager");
         arraylist.add("villager/butcher");
         arraylist.add("villager/farmer");
         arraylist.add("villager/librarian");
         arraylist.add("villager/priest");
         arraylist.add("villager/smith");
         arraylist.add("wither/wither");
         arraylist.add("wither/wither_armor");
         arraylist.add("wither/wither_invulnerable");
         arraylist.add("wolf/wolf");
         arraylist.add("wolf/wolf_angry");
         arraylist.add("wolf/wolf_collar");
         arraylist.add("wolf/wolf_tame");
         arraylist.add("zombie_pigman");
         arraylist.add("zombie/zombie");
         arraylist.add("zombie/zombie_villager");

         for(int i = 0; i < arraylist.size(); ++i) {
            String s = (String)arraylist.get(i);
            String s1 = "textures/entity/" + s + ".png";
            ResourceLocation resourcelocation = new ResourceLocation(s1);
            if(!Config.hasResource(resourcelocation)) {
               Config.warn("Not found: " + resourcelocation);
            }

            getProperties(resourcelocation);
         }

      }
   }
}
