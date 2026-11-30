package optifine;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionHelper;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.BlockPosM;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.CustomColorFader;
import optifine.CustomColormap;
import optifine.LightMap;
import optifine.LightMapPack;
import optifine.MatchBlock;
import optifine.Reflector;
import optifine.RenderEnv;
import optifine.ResUtils;
import optifine.StrUtils;
import optifine.TextureUtils;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomColors {
   private static String paletteFormatDefault = "vanilla";
   private static CustomColormap waterColors = null;
   private static CustomColormap foliagePineColors = null;
   private static CustomColormap foliageBirchColors = null;
   private static CustomColormap swampFoliageColors = null;
   private static CustomColormap swampGrassColors = null;
   private static CustomColormap[] colorsBlockColormaps = null;
   private static CustomColormap[][] blockColormaps = (CustomColormap[][])null;
   private static CustomColormap skyColors = null;
   private static CustomColorFader skyColorFader = new CustomColorFader();
   private static CustomColormap fogColors = null;
   private static CustomColorFader fogColorFader = new CustomColorFader();
   private static CustomColormap underwaterColors = null;
   private static CustomColorFader underwaterColorFader = new CustomColorFader();
   private static CustomColormap underlavaColors = null;
   private static CustomColorFader underlavaColorFader = new CustomColorFader();
   private static LightMapPack[] lightMapPacks = null;
   private static int lightmapMinDimensionId = 0;
   private static CustomColormap redstoneColors = null;
   private static CustomColormap xpOrbColors = null;
   private static int xpOrbTime = -1;
   private static CustomColormap durabilityColors = null;
   private static CustomColormap stemColors = null;
   private static CustomColormap stemMelonColors = null;
   private static CustomColormap stemPumpkinColors = null;
   private static CustomColormap myceliumParticleColors = null;
   private static boolean useDefaultGrassFoliageColors = true;
   private static int particleWaterColor = -1;
   private static int particlePortalColor = -1;
   private static int lilyPadColor = -1;
   private static int expBarTextColor = -1;
   private static int bossTextColor = -1;
   private static int signTextColor = -1;
   private static Vec3 fogColorNether = null;
   private static Vec3 fogColorEnd = null;
   private static Vec3 skyColorEnd = null;
   private static int[] spawnEggPrimaryColors = null;
   private static int[] spawnEggSecondaryColors = null;
   private static float[][] wolfCollarColors = (float[][])null;
   private static float[][] sheepColors = (float[][])null;
   private static int[] textColors = null;
   private static int[] mapColorsOriginal = null;
   private static int[] potionColors = null;
   private static final IBlockState BLOCK_STATE_DIRT = Blocks.dirt.getDefaultState();
   private static final IBlockState BLOCK_STATE_WATER = Blocks.water.getDefaultState();
   public static Random random = new Random();
   private static final CustomColors.IColorizer COLORIZER_GRASS = new CustomColors.IColorizer() {
      public int getColor(IBlockAccess iblockaccess, BlockPos blockpos) {
         BiomeGenBase biomegenbase = CustomColors.getColorBiome(iblockaccess, blockpos);
         return CustomColors.swampGrassColors != null && biomegenbase == BiomeGenBase.swampland?CustomColors.swampGrassColors.getColor(biomegenbase, blockpos):biomegenbase.getGrassColorAtPos(blockpos);
      }

      public boolean isColorConstant() {
         return false;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_FOLIAGE = new CustomColors.IColorizer() {
      public int getColor(IBlockAccess iblockaccess, BlockPos blockpos) {
         BiomeGenBase biomegenbase = CustomColors.getColorBiome(iblockaccess, blockpos);
         return CustomColors.swampFoliageColors != null && biomegenbase == BiomeGenBase.swampland?CustomColors.swampFoliageColors.getColor(biomegenbase, blockpos):biomegenbase.getFoliageColorAtPos(blockpos);
      }

      public boolean isColorConstant() {
         return false;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_FOLIAGE_PINE = new CustomColors.IColorizer() {
      public int getColor(IBlockAccess iblockaccess, BlockPos blockpos) {
         return CustomColors.foliagePineColors != null?CustomColors.foliagePineColors.getColor(iblockaccess, blockpos):ColorizerFoliage.getFoliageColorPine();
      }

      public boolean isColorConstant() {
         return CustomColors.foliagePineColors == null;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_FOLIAGE_BIRCH = new CustomColors.IColorizer() {
      public int getColor(IBlockAccess iblockaccess, BlockPos blockpos) {
         return CustomColors.foliageBirchColors != null?CustomColors.foliageBirchColors.getColor(iblockaccess, blockpos):ColorizerFoliage.getFoliageColorBirch();
      }

      public boolean isColorConstant() {
         return CustomColors.foliageBirchColors == null;
      }
   };
   private static final CustomColors.IColorizer COLORIZER_WATER = new CustomColors.IColorizer() {
      public int getColor(IBlockAccess iblockaccess, BlockPos blockpos) {
         BiomeGenBase biomegenbase = CustomColors.getColorBiome(iblockaccess, blockpos);
         return CustomColors.waterColors != null?CustomColors.waterColors.getColor(biomegenbase, blockpos):(Reflector.ForgeBiome_getWaterColorMultiplier.exists()?Reflector.callInt(biomegenbase, Reflector.ForgeBiome_getWaterColorMultiplier, new Object[0]):biomegenbase.waterColorMultiplier);
      }

      public boolean isColorConstant() {
         return false;
      }
   };

   public static void update() {
      paletteFormatDefault = "vanilla";
      waterColors = null;
      foliageBirchColors = null;
      foliagePineColors = null;
      swampGrassColors = null;
      swampFoliageColors = null;
      skyColors = null;
      fogColors = null;
      underwaterColors = null;
      underlavaColors = null;
      redstoneColors = null;
      xpOrbColors = null;
      xpOrbTime = -1;
      durabilityColors = null;
      stemColors = null;
      myceliumParticleColors = null;
      lightMapPacks = null;
      particleWaterColor = -1;
      particlePortalColor = -1;
      lilyPadColor = -1;
      expBarTextColor = -1;
      bossTextColor = -1;
      signTextColor = -1;
      fogColorNether = null;
      fogColorEnd = null;
      skyColorEnd = null;
      colorsBlockColormaps = null;
      blockColormaps = (CustomColormap[][])null;
      useDefaultGrassFoliageColors = true;
      spawnEggPrimaryColors = null;
      spawnEggSecondaryColors = null;
      wolfCollarColors = (float[][])null;
      sheepColors = (float[][])null;
      textColors = null;
      setMapColors(mapColorsOriginal);
      potionColors = null;
      PotionHelper.clearPotionColorCache();
      paletteFormatDefault = getValidProperty("mcpatcher/color.properties", "palette.format", CustomColormap.FORMAT_STRINGS, "vanilla");
      String s = "mcpatcher/colormap/";
      String[] astring = new String[]{"water.png", "watercolorX.png"};
      waterColors = getCustomColors(s, astring, 256, 256);
      updateUseDefaultGrassFoliageColors();
      if(Config.isCustomColors()) {
         String[] astring1 = new String[]{"pine.png", "pinecolor.png"};
         foliagePineColors = getCustomColors(s, astring1, 256, 256);
         String[] astring2 = new String[]{"birch.png", "birchcolor.png"};
         foliageBirchColors = getCustomColors(s, astring2, 256, 256);
         String[] astring3 = new String[]{"swampgrass.png", "swampgrasscolor.png"};
         swampGrassColors = getCustomColors(s, astring3, 256, 256);
         String[] astring4 = new String[]{"swampfoliage.png", "swampfoliagecolor.png"};
         swampFoliageColors = getCustomColors(s, astring4, 256, 256);
         String[] astring5 = new String[]{"sky0.png", "skycolor0.png"};
         skyColors = getCustomColors(s, astring5, 256, 256);
         String[] astring6 = new String[]{"fog0.png", "fogcolor0.png"};
         fogColors = getCustomColors(s, astring6, 256, 256);
         String[] astring7 = new String[]{"underwater.png", "underwatercolor.png"};
         underwaterColors = getCustomColors(s, astring7, 256, 256);
         String[] astring8 = new String[]{"underlava.png", "underlavacolor.png"};
         underlavaColors = getCustomColors(s, astring8, 256, 256);
         String[] astring9 = new String[]{"redstone.png", "redstonecolor.png"};
         redstoneColors = getCustomColors(s, astring9, 16, 1);
         xpOrbColors = getCustomColors(s + "xporb.png", -1, -1);
         durabilityColors = getCustomColors(s + "durability.png", -1, -1);
         String[] astring10 = new String[]{"stem.png", "stemcolor.png"};
         stemColors = getCustomColors(s, astring10, 8, 1);
         stemPumpkinColors = getCustomColors(s + "pumpkinstem.png", 8, 1);
         stemMelonColors = getCustomColors(s + "melonstem.png", 8, 1);
         String[] astring11 = new String[]{"myceliumparticle.png", "myceliumparticlecolor.png"};
         myceliumParticleColors = getCustomColors(s, astring11, -1, -1);
         Pair pair = parseLightMapPacks();
         lightMapPacks = (LightMapPack[])pair.getLeft();
         lightmapMinDimensionId = ((Integer)pair.getRight()).intValue();
         readColorProperties("mcpatcher/color.properties");
         blockColormaps = readBlockColormaps(new String[]{s + "custom/", s + "blocks/"}, colorsBlockColormaps, 256, 256);
         updateUseDefaultGrassFoliageColors();
      }
   }

   private static String getValidProperty(String s, String s1, String[] astring, String s2) {
      try {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            return s2;
         } else {
            Properties properties = new Properties();
            properties.load(inputstream);
            inputstream.close();
            String s3 = properties.getProperty(s1);
            if(s3 == null) {
               return s2;
            } else {
               List list = Arrays.asList(astring);
               if(!list.contains(s3)) {
                  warn("Invalid value: " + s1 + "=" + s3);
                  warn("Expected values: " + Config.arrayToString((Object[])astring));
                  return s2;
               } else {
                  dbg("" + s1 + "=" + s3);
                  return s3;
               }
            }
         }
      } catch (FileNotFoundException var9) {
         return s2;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return s2;
      }
   }

   private static Pair<LightMapPack[], Integer> parseLightMapPacks() {
      String s = "mcpatcher/lightmap/world";
      String s1 = ".png";
      String[] astring = ResUtils.collectFiles(s, s1);
      HashMap hashmap = new HashMap();

      for(int i = 0; i < astring.length; ++i) {
         String s2 = astring[i];
         String s3 = StrUtils.removePrefixSuffix(s2, s, s1);
         int j = Config.parseInt(s3, Integer.MIN_VALUE);
         if(j == Integer.MIN_VALUE) {
            warn("Invalid dimension ID: " + s3 + ", path: " + s2);
         } else {
            hashmap.put(Integer.valueOf(j), s2);
         }
      }

      Set set = hashmap.keySet();
      Integer[] ainteger = (Integer[])set.toArray(new Integer[set.size()]);
      Arrays.sort((Object[])ainteger);
      if(ainteger.length <= 0) {
         return new ImmutablePair((Object)null, Integer.valueOf(0));
      } else {
         int j1 = ainteger[0].intValue();
         int k1 = ainteger[ainteger.length - 1].intValue();
         int k = k1 - j1 + 1;
         CustomColormap[] acustomcolormap = new CustomColormap[k];

         for(int l = 0; l < ainteger.length; ++l) {
            Integer integer = ainteger[l];
            String s4 = (String)hashmap.get(integer);
            CustomColormap customcolormap = getCustomColors(s4, -1, -1);
            if(customcolormap != null) {
               if(customcolormap.getWidth() < 16) {
                  warn("Invalid lightmap width: " + customcolormap.getWidth() + ", path: " + s4);
               } else {
                  int i1 = integer.intValue() - j1;
                  acustomcolormap[i1] = customcolormap;
               }
            }
         }

         LightMapPack[] alightmappack = new LightMapPack[acustomcolormap.length];

         for(int l1 = 0; l1 < acustomcolormap.length; ++l1) {
            CustomColormap customcolormap3 = acustomcolormap[l1];
            if(customcolormap3 != null) {
               String s5 = customcolormap3.name;
               String s6 = customcolormap3.basePath;
               CustomColormap customcolormap1 = getCustomColors(s6 + "/" + s5 + "_rain.png", -1, -1);
               CustomColormap customcolormap2 = getCustomColors(s6 + "/" + s5 + "_thunder.png", -1, -1);
               LightMap lightmap = new LightMap(customcolormap3);
               LightMap lightmap1 = customcolormap1 != null?new LightMap(customcolormap1):null;
               LightMap lightmap2 = customcolormap2 != null?new LightMap(customcolormap2):null;
               LightMapPack lightmappack = new LightMapPack(lightmap, lightmap1, lightmap2);
               alightmappack[l1] = lightmappack;
            }
         }

         return new ImmutablePair(alightmappack, Integer.valueOf(j1));
      }
   }

   private static int getTextureHeight(String s, int i) {
      try {
         InputStream inputstream = Config.getResourceStream(new ResourceLocation(s));
         if(inputstream == null) {
            return i;
         } else {
            BufferedImage bufferedimage = ImageIO.read(inputstream);
            inputstream.close();
            return bufferedimage == null?i:bufferedimage.getHeight();
         }
      } catch (IOException var4) {
         return i;
      }
   }

   private static void readColorProperties(String s) {
      try {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            return;
         }

         dbg("Loading " + s);
         Properties properties = new Properties();
         properties.load(inputstream);
         inputstream.close();
         particleWaterColor = readColor(properties, new String[]{"particle.water", "drop.water"});
         particlePortalColor = readColor(properties, "particle.portal");
         lilyPadColor = readColor(properties, "lilypad");
         expBarTextColor = readColor(properties, "text.xpbar");
         bossTextColor = readColor(properties, "text.boss");
         signTextColor = readColor(properties, "text.sign");
         fogColorNether = readColorVec3(properties, "fog.nether");
         fogColorEnd = readColorVec3(properties, "fog.end");
         skyColorEnd = readColorVec3(properties, "sky.end");
         colorsBlockColormaps = readCustomColormaps(properties, s);
         spawnEggPrimaryColors = readSpawnEggColors(properties, s, "egg.shell.", "Spawn egg shell");
         spawnEggSecondaryColors = readSpawnEggColors(properties, s, "egg.spots.", "Spawn egg spot");
         wolfCollarColors = readDyeColors(properties, s, "collar.", "Wolf collar");
         sheepColors = readDyeColors(properties, s, "sheep.", "Sheep");
         textColors = readTextColors(properties, s, "text.code.", "Text");
         int[] aint = readMapColors(properties, s, "map.", "Map");
         if(aint != null) {
            if(mapColorsOriginal == null) {
               mapColorsOriginal = getMapColors();
            }

            setMapColors(aint);
         }

         potionColors = readPotionColors(properties, s, "potion.", "Potion");
         xpOrbTime = Config.parseInt(properties.getProperty("xporb.time"), -1);
      } catch (FileNotFoundException var5) {
         return;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }

   }

   private static CustomColormap[] readCustomColormaps(Properties properties, String s) {
      ArrayList arraylist = new ArrayList();
      String s1 = "palette.block.";
      HashMap hashmap = new HashMap();

      for(String s2 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s3 = properties.getProperty(s2);
         if(s2.startsWith(s1)) {
            hashmap.put(s2, s3);
         }
      }

      String[] astring = (String[])((String[])hashmap.keySet().toArray(new String[hashmap.size()]));

      for(int j = 0; j < astring.length; ++j) {
         String s7 = astring[j];
         String s4 = properties.getProperty(s7);
         dbg("Block palette: " + s7 + " = " + s4);
         String s5 = s7.substring(s1.length());
         String s6 = TextureUtils.getBasePath(s);
         s5 = TextureUtils.fixResourcePath(s5, s6);
         CustomColormap customcolormap = getCustomColors(s5, 256, 256);
         if(customcolormap == null) {
            warn("Colormap not found: " + s5);
         } else {
            ConnectedParser connectedparser = new ConnectedParser("CustomColors");
            MatchBlock[] amatchblock = connectedparser.parseMatchBlocks(s4);
            if(amatchblock != null && amatchblock.length > 0) {
               for(int i = 0; i < amatchblock.length; ++i) {
                  MatchBlock matchblock = amatchblock[i];
                  customcolormap.addMatchBlock(matchblock);
               }

               arraylist.add(customcolormap);
            } else {
               warn("Invalid match blocks: " + s4);
            }
         }
      }

      if(arraylist.size() <= 0) {
         return null;
      } else {
         CustomColormap[] acustomcolormap = (CustomColormap[])((CustomColormap[])arraylist.toArray(new CustomColormap[arraylist.size()]));
         return acustomcolormap;
      }
   }

   private static CustomColormap[][] readBlockColormaps(String[] astring, CustomColormap[] acustomcolormap, int i, int j) {
      String[] astring1 = ResUtils.collectFiles(astring, new String[]{".properties"});
      Arrays.sort((Object[])astring1);
      ArrayList arraylist = new ArrayList();

      for(int k = 0; k < astring1.length; ++k) {
         String s = astring1[k];
         dbg("Block colormap: " + s);

         try {
            ResourceLocation resourcelocation = new ResourceLocation("minecraft", s);
            InputStream inputstream = Config.getResourceStream(resourcelocation);
            if(inputstream == null) {
               warn("File not found: " + s);
            } else {
               Properties properties = new Properties();
               properties.load(inputstream);
               CustomColormap customcolormap = new CustomColormap(properties, s, i, j, paletteFormatDefault);
               if(customcolormap.isValid(s) && customcolormap.isValidMatchBlocks(s)) {
                  addToBlockList(customcolormap, arraylist);
               }
            }
         } catch (FileNotFoundException var12) {
            warn("File not found: " + s);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      if(acustomcolormap != null) {
         for(int l = 0; l < acustomcolormap.length; ++l) {
            CustomColormap customcolormap1 = acustomcolormap[l];
            addToBlockList(customcolormap1, arraylist);
         }
      }

      if(arraylist.size() <= 0) {
         return (CustomColormap[][])null;
      } else {
         CustomColormap[][] acustomcolormap1 = blockListToArray(arraylist);
         return acustomcolormap1;
      }
   }

   private static void addToBlockList(CustomColormap customcolormap, List list) {
      int[] aint = customcolormap.getMatchBlockIds();
      if(aint != null && aint.length > 0) {
         for(int i = 0; i < aint.length; ++i) {
            int j = aint[i];
            if(j < 0) {
               warn("Invalid block ID: " + j);
            } else {
               addToList(customcolormap, list, j);
            }
         }

      } else {
         warn("No match blocks: " + Config.arrayToString(aint));
      }
   }

   private static void addToList(CustomColormap customcolormap, List list, int i) {
      while(i >= list.size()) {
         list.add(null);
      }

      Object object = (List)list.get(i);
      if(object == null) {
         object = new ArrayList();
         list.set(i, object);
      }

      ((List)object).add(customcolormap);
   }

   private static CustomColormap[][] blockListToArray(List list) {
      CustomColormap[][] acustomcolormap = new CustomColormap[list.size()][];

      for(int i = 0; i < list.size(); ++i) {
         List list1 = (List)list.get(i);
         if(list1 != null) {
            CustomColormap[] acustomcolormap1 = (CustomColormap[])((CustomColormap[])list1.toArray(new CustomColormap[list1.size()]));
            acustomcolormap[i] = acustomcolormap1;
         }
      }

      return acustomcolormap;
   }

   private static int readColor(Properties properties, String[] astring) {
      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         int j = readColor(properties, s);
         if(j >= 0) {
            return j;
         }
      }

      return -1;
   }

   private static int readColor(Properties properties, String s) {
      String s1 = properties.getProperty(s);
      if(s1 == null) {
         return -1;
      } else {
         s1 = s1.trim();
         int i = parseColor(s1);
         if(i < 0) {
            warn("Invalid color: " + s + " = " + s1);
            return i;
         } else {
            dbg(s + " = " + s1);
            return i;
         }
      }
   }

   private static int parseColor(String s) {
      if(s == null) {
         return -1;
      } else {
         s = s.trim();

         try {
            int i = Integer.parseInt(s, 16) & 16777215;
            return i;
         } catch (NumberFormatException var2) {
            return -1;
         }
      }
   }

   private static Vec3 readColorVec3(Properties properties, String s) {
      int i = readColor(properties, s);
      if(i < 0) {
         return null;
      } else {
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         return new Vec3((double)f, (double)f1, (double)f2);
      }
   }

   private static CustomColormap getCustomColors(String s, String[] astring, int i, int j) {
      for(int k = 0; k < astring.length; ++k) {
         String s1 = astring[k];
         s1 = s + s1;
         CustomColormap customcolormap = getCustomColors(s1, i, j);
         if(customcolormap != null) {
            return customcolormap;
         }
      }

      return null;
   }

   public static CustomColormap getCustomColors(String s, int i, int j) {
      try {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         if(!Config.hasResource(resourcelocation)) {
            return null;
         } else {
            dbg("Colormap " + s);
            Properties properties = new Properties();
            String s1 = StrUtils.replaceSuffix(s, ".png", ".properties");
            ResourceLocation resourcelocation1 = new ResourceLocation(s1);
            if(Config.hasResource(resourcelocation1)) {
               InputStream inputstream = Config.getResourceStream(resourcelocation1);
               properties.load(inputstream);
               inputstream.close();
               dbg("Colormap properties: " + s1);
            } else {
               properties.put("format", paletteFormatDefault);
               properties.put("source", s);
               s1 = s;
            }

            CustomColormap customcolormap = new CustomColormap(properties, s1, i, j, paletteFormatDefault);
            return !customcolormap.isValid(s1)?null:customcolormap;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public static void updateUseDefaultGrassFoliageColors() {
      useDefaultGrassFoliageColors = foliageBirchColors == null && foliagePineColors == null && swampGrassColors == null && swampFoliageColors == null && Config.isSwampColors() && Config.isSmoothBiomes();
   }

   public static int getColorMultiplier(BakedQuad bakedquad, Block block, IBlockAccess iblockaccess, BlockPos blockpos, RenderEnv renderenv) {
      if(blockColormaps != null) {
         IBlockState iblockstate = renderenv.getBlockState();
         if(!bakedquad.hasTintIndex()) {
            if(block == Blocks.grass) {
               iblockstate = BLOCK_STATE_DIRT;
            }

            if(block == Blocks.redstone_wire) {
               return -1;
            }
         }

         if(block == Blocks.double_plant && renderenv.getMetadata() >= 8) {
            blockpos = blockpos.down();
            iblockstate = iblockaccess.getBlockState(blockpos);
         }

         CustomColormap customcolormap = getBlockColormap(iblockstate);
         if(customcolormap != null) {
            if(Config.isSmoothBiomes() && !customcolormap.isColorConstant()) {
               return getSmoothColorMultiplier(iblockaccess, blockpos, customcolormap, renderenv.getColorizerBlockPosM());
            }

            return customcolormap.getColor(iblockaccess, blockpos);
         }
      }

      if(!bakedquad.hasTintIndex()) {
         return -1;
      } else if(block == Blocks.waterlily) {
         return getLilypadColorMultiplier(iblockaccess, blockpos);
      } else if(block == Blocks.redstone_wire) {
         return getRedstoneColor(renderenv.getBlockState());
      } else if(block instanceof BlockStem) {
         return getStemColorMultiplier(block, iblockaccess, blockpos, renderenv);
      } else if(useDefaultGrassFoliageColors) {
         return -1;
      } else {
         int i = renderenv.getMetadata();
         CustomColors.IColorizer customcolors$icolorizer;
         if(block != Blocks.grass && block != Blocks.tallgrass && block != Blocks.double_plant) {
            if(block == Blocks.double_plant) {
               customcolors$icolorizer = COLORIZER_GRASS;
               if(i >= 8) {
                  blockpos = blockpos.down();
               }
            } else if(block == Blocks.leaves) {
               switch(i & 3) {
               case 0:
                  customcolors$icolorizer = COLORIZER_FOLIAGE;
                  break;
               case 1:
                  customcolors$icolorizer = COLORIZER_FOLIAGE_PINE;
                  break;
               case 2:
                  customcolors$icolorizer = COLORIZER_FOLIAGE_BIRCH;
                  break;
               default:
                  customcolors$icolorizer = COLORIZER_FOLIAGE;
               }
            } else if(block == Blocks.leaves2) {
               customcolors$icolorizer = COLORIZER_FOLIAGE;
            } else {
               if(block != Blocks.vine) {
                  return -1;
               }

               customcolors$icolorizer = COLORIZER_FOLIAGE;
            }
         } else {
            customcolors$icolorizer = COLORIZER_GRASS;
         }

         return Config.isSmoothBiomes() && !customcolors$icolorizer.isColorConstant()?getSmoothColorMultiplier(iblockaccess, blockpos, customcolors$icolorizer, renderenv.getColorizerBlockPosM()):customcolors$icolorizer.getColor(iblockaccess, blockpos);
      }
   }

   protected static BiomeGenBase getColorBiome(IBlockAccess iblockaccess, BlockPos blockpos) {
      BiomeGenBase biomegenbase = iblockaccess.getBiomeGenForCoords(blockpos);
      if(biomegenbase == BiomeGenBase.swampland && !Config.isSwampColors()) {
         biomegenbase = BiomeGenBase.plains;
      }

      return biomegenbase;
   }

   private static CustomColormap getBlockColormap(IBlockState iblockstate) {
      if(blockColormaps == null) {
         return null;
      } else if(!(iblockstate instanceof BlockStateBase)) {
         return null;
      } else {
         BlockStateBase blockstatebase = (BlockStateBase)iblockstate;
         int i = blockstatebase.getBlockId();
         if(i >= 0 && i < blockColormaps.length) {
            CustomColormap[] acustomcolormap = blockColormaps[i];
            if(acustomcolormap == null) {
               return null;
            } else {
               for(int j = 0; j < acustomcolormap.length; ++j) {
                  CustomColormap customcolormap = acustomcolormap[j];
                  if(customcolormap.matchesBlock(blockstatebase)) {
                     return customcolormap;
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      }
   }

   private static int getSmoothColorMultiplier(IBlockAccess iblockaccess, BlockPos blockpos, CustomColors.IColorizer customcolors$icolorizer, BlockPosM blockposm) {
      int i = 0;
      int j = 0;
      int k = 0;
      int l = blockpos.getX();
      int i1 = blockpos.getY();
      int j1 = blockpos.getZ();
      BlockPosM blockposm1 = blockposm;

      for(int k1 = l - 1; k1 <= l + 1; ++k1) {
         for(int l1 = j1 - 1; l1 <= j1 + 1; ++l1) {
            blockposm1.setXyz(k1, i1, l1);
            int i2 = customcolors$icolorizer.getColor(iblockaccess, blockposm1);
            i += i2 >> 16 & 255;
            j += i2 >> 8 & 255;
            k += i2 & 255;
         }
      }

      int j2 = i / 9;
      int k2 = j / 9;
      int l2 = k / 9;
      return j2 << 16 | k2 << 8 | l2;
   }

   public static int getFluidColor(IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, RenderEnv renderenv) {
      Block block = iblockstate.getBlock();
      Object object = getBlockColormap(iblockstate);
      if(object == null && block.getMaterial() == Material.water) {
         object = COLORIZER_WATER;
      }

      return object == null?block.colorMultiplier(iblockaccess, blockpos):(Config.isSmoothBiomes() && !((CustomColors.IColorizer)object).isColorConstant()?getSmoothColorMultiplier(iblockaccess, blockpos, (CustomColors.IColorizer)object, renderenv.getColorizerBlockPosM()):((CustomColors.IColorizer)object).getColor(iblockaccess, blockpos));
   }

   public static void updatePortalFX(EntityFX entityfx) {
      if(particlePortalColor >= 0) {
         int i = particlePortalColor;
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         entityfx.setRBGColorF(f, f1, f2);
      }
   }

   public static void updateMyceliumFX(EntityFX entityfx) {
      if(myceliumParticleColors != null) {
         int i = myceliumParticleColors.getColorRandom();
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         entityfx.setRBGColorF(f, f1, f2);
      }
   }

   private static int getRedstoneColor(IBlockState iblockstate) {
      if(redstoneColors == null) {
         return -1;
      } else {
         int i = getRedstoneLevel(iblockstate, 15);
         int j = redstoneColors.getColor(i);
         return j;
      }
   }

   public static void updateReddustFX(EntityFX entityfx, IBlockAccess iblockaccess, double d0, double d1, double d2) {
      if(redstoneColors != null) {
         IBlockState iblockstate = iblockaccess.getBlockState(new BlockPos(d0, d1, d2));
         int i = getRedstoneLevel(iblockstate, 15);
         int j = redstoneColors.getColor(i);
         int k = j >> 16 & 255;
         int l = j >> 8 & 255;
         int i1 = j & 255;
         float f = (float)k / 255.0F;
         float f1 = (float)l / 255.0F;
         float f2 = (float)i1 / 255.0F;
         entityfx.setRBGColorF(f, f1, f2);
      }
   }

   private static int getRedstoneLevel(IBlockState iblockstate, int i) {
      Block block = iblockstate.getBlock();
      if(!(block instanceof BlockRedstoneWire)) {
         return i;
      } else {
         Comparable comparable = iblockstate.getValue(BlockRedstoneWire.POWER);
         if(!(comparable instanceof Integer)) {
            return i;
         } else {
            Integer integer = (Integer)comparable;
            return integer.intValue();
         }
      }
   }

   public static float getXpOrbTimer(float f) {
      if(xpOrbTime <= 0) {
         return f;
      } else {
         float f1 = 628.0F / (float)xpOrbTime;
         return f * f1;
      }
   }

   public static int getXpOrbColor(float f) {
      if(xpOrbColors == null) {
         return -1;
      } else {
         int i = (int)Math.round((double)((MathHelper.sin(f) + 1.0F) * (float)(xpOrbColors.getLength() - 1)) / 2.0D);
         int j = xpOrbColors.getColor(i);
         return j;
      }
   }

   public static int getDurabilityColor(int i) {
      if(durabilityColors == null) {
         return -1;
      } else {
         int j = i * durabilityColors.getLength() / 255;
         int k = durabilityColors.getColor(j);
         return k;
      }
   }

   public static void updateWaterFX(EntityFX entityfx, IBlockAccess iblockaccess, double d0, double d1, double d2) {
      if(waterColors != null || blockColormaps != null) {
         BlockPos blockpos = new BlockPos(d0, d1, d2);
         RenderEnv renderenv = RenderEnv.getInstance(iblockaccess, BLOCK_STATE_WATER, blockpos);
         int i = getFluidColor(iblockaccess, BLOCK_STATE_WATER, blockpos, renderenv);
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         if(particleWaterColor >= 0) {
            int i1 = particleWaterColor >> 16 & 255;
            int j1 = particleWaterColor >> 8 & 255;
            int k1 = particleWaterColor & 255;
            f *= (float)i1 / 255.0F;
            f1 *= (float)j1 / 255.0F;
            f2 *= (float)k1 / 255.0F;
         }

         entityfx.setRBGColorF(f, f1, f2);
      }
   }

   private static int getLilypadColorMultiplier(IBlockAccess iblockaccess, BlockPos blockpos) {
      return lilyPadColor < 0?Blocks.waterlily.colorMultiplier(iblockaccess, blockpos):lilyPadColor;
   }

   private static Vec3 getFogColorNether(Vec3 vec3) {
      return fogColorNether == null?vec3:fogColorNether;
   }

   private static Vec3 getFogColorEnd(Vec3 vec3) {
      return fogColorEnd == null?vec3:fogColorEnd;
   }

   private static Vec3 getSkyColorEnd(Vec3 vec3) {
      return skyColorEnd == null?vec3:skyColorEnd;
   }

   public static Vec3 getSkyColor(Vec3 vec3, IBlockAccess iblockaccess, double d0, double d1, double d2) {
      if(skyColors == null) {
         return vec3;
      } else {
         int i = skyColors.getColorSmooth(iblockaccess, d0, d1, d2, 3);
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         float f3 = (float)vec3.xCoord / 0.5F;
         float f4 = (float)vec3.yCoord / 0.66275F;
         float f5 = (float)vec3.zCoord;
         f = f * f3;
         f1 = f1 * f4;
         f2 = f2 * f5;
         Vec3 vec31 = skyColorFader.getColor((double)f, (double)f1, (double)f2);
         return vec31;
      }
   }

   private static Vec3 getFogColor(Vec3 vec3, IBlockAccess iblockaccess, double d0, double d1, double d2) {
      if(fogColors == null) {
         return vec3;
      } else {
         int i = fogColors.getColorSmooth(iblockaccess, d0, d1, d2, 3);
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         float f3 = (float)vec3.xCoord / 0.753F;
         float f4 = (float)vec3.yCoord / 0.8471F;
         float f5 = (float)vec3.zCoord;
         f = f * f3;
         f1 = f1 * f4;
         f2 = f2 * f5;
         Vec3 vec31 = fogColorFader.getColor((double)f, (double)f1, (double)f2);
         return vec31;
      }
   }

   public static Vec3 getUnderwaterColor(IBlockAccess iblockaccess, double d0, double d1, double d2) {
      return getUnderFluidColor(iblockaccess, d0, d1, d2, underwaterColors, underwaterColorFader);
   }

   public static Vec3 getUnderlavaColor(IBlockAccess iblockaccess, double d0, double d1, double d2) {
      return getUnderFluidColor(iblockaccess, d0, d1, d2, underlavaColors, underlavaColorFader);
   }

   public static Vec3 getUnderFluidColor(IBlockAccess iblockaccess, double d0, double d1, double d2, CustomColormap customcolormap, CustomColorFader customcolorfader) {
      if(customcolormap == null) {
         return null;
      } else {
         int i = customcolormap.getColorSmooth(iblockaccess, d0, d1, d2, 3);
         int j = i >> 16 & 255;
         int k = i >> 8 & 255;
         int l = i & 255;
         float f = (float)j / 255.0F;
         float f1 = (float)k / 255.0F;
         float f2 = (float)l / 255.0F;
         Vec3 vec3 = customcolorfader.getColor((double)f, (double)f1, (double)f2);
         return vec3;
      }
   }

   private static int getStemColorMultiplier(Block block, IBlockAccess var1, BlockPos var2, RenderEnv renderenv) {
      CustomColormap customcolormap = stemColors;
      if(block == Blocks.pumpkin_stem && stemPumpkinColors != null) {
         customcolormap = stemPumpkinColors;
      }

      if(block == Blocks.melon_stem && stemMelonColors != null) {
         customcolormap = stemMelonColors;
      }

      if(customcolormap == null) {
         return -1;
      } else {
         int i = renderenv.getMetadata();
         return customcolormap.getColor(i);
      }
   }

   public static boolean updateLightmap(World world, float f, int[] aint, boolean flag, float f1) {
      if(world == null) {
         return false;
      } else if(lightMapPacks == null) {
         return false;
      } else {
         int i = world.provider.getDimensionId();
         int j = i - lightmapMinDimensionId;
         if(j >= 0 && j < lightMapPacks.length) {
            LightMapPack lightmappack = lightMapPacks[j];
            return lightmappack == null?false:lightmappack.updateLightmap(world, f, aint, flag, f1);
         } else {
            return false;
         }
      }
   }

   public static Vec3 getWorldFogColor(Vec3 vec3, WorldClient worldclient, Entity entity, float var3) {
      int i = worldclient.provider.getDimensionId();
      switch(i) {
      case -1:
         vec3 = getFogColorNether(vec3);
         break;
      case 0:
         Minecraft minecraft = Minecraft.getMinecraft();
         vec3 = getFogColor(vec3, minecraft.theWorld, entity.posX, entity.posY + 1.0D, entity.posZ);
         break;
      case 1:
         vec3 = getFogColorEnd(vec3);
      }

      return vec3;
   }

   public static Vec3 getWorldSkyColor(Vec3 vec3, World world, Entity entity, float var3) {
      int i = world.provider.getDimensionId();
      switch(i) {
      case 0:
         Minecraft minecraft = Minecraft.getMinecraft();
         vec3 = getSkyColor(vec3, minecraft.theWorld, entity.posX, entity.posY + 1.0D, entity.posZ);
         break;
      case 1:
         vec3 = getSkyColorEnd(vec3);
      }

      return vec3;
   }

   private static int[] readSpawnEggColors(Properties properties, String var1, String s, String s1) {
      ArrayList arraylist = new ArrayList();
      Set set = properties.keySet();
      int i = 0;

      for(String s2 : (Iterable<String>)(Iterable<?>)set) {
         String s3 = properties.getProperty(s2);
         if(s2.startsWith(s)) {
            String s4 = StrUtils.removePrefix(s2, s);
            int j = getEntityId(s4);
            int k = parseColor(s3);
            if(j >= 0 && k >= 0) {
               while(arraylist.size() <= j) {
                  arraylist.add(Integer.valueOf(-1));
               }

               arraylist.set(j, Integer.valueOf(k));
               ++i;
            } else {
               warn("Invalid spawn egg color: " + s2 + " = " + s3);
            }
         }
      }

      if(i <= 0) {
         return null;
      } else {
         dbg(s1 + " colors: " + i);
         int[] aint = new int[arraylist.size()];

         for(int l = 0; l < aint.length; ++l) {
            aint[l] = ((Integer)arraylist.get(l)).intValue();
         }

         return aint;
      }
   }

   private static int getSpawnEggColor(ItemMonsterPlacer var0, ItemStack itemstack, int i, int j) {
      int k = itemstack.getMetadata();
      int[] aint = i == 0?spawnEggPrimaryColors:spawnEggSecondaryColors;
      if(aint == null) {
         return j;
      } else if(k >= 0 && k < aint.length) {
         int l = aint[k];
         return l < 0?j:l;
      } else {
         return j;
      }
   }

   public static int getColorFromItemStack(ItemStack itemstack, int i, int j) {
      if(itemstack == null) {
         return j;
      } else {
         Item item = itemstack.getItem();
         return item == null?j:(item instanceof ItemMonsterPlacer?getSpawnEggColor((ItemMonsterPlacer)item, itemstack, i, j):j);
      }
   }

   private static float[][] readDyeColors(Properties properties, String var1, String s, String s1) {
      EnumDyeColor[] aenumdyecolor = EnumDyeColor.values();
      HashMap hashmap = new HashMap();

      for(int i = 0; i < aenumdyecolor.length; ++i) {
         EnumDyeColor enumdyecolor = aenumdyecolor[i];
         hashmap.put(enumdyecolor.getName(), enumdyecolor);
      }

      float[][] afloat1 = new float[aenumdyecolor.length][];
      int k = 0;

      for(String s2 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s3 = properties.getProperty(s2);
         if(s2.startsWith(s)) {
            String s4 = StrUtils.removePrefix(s2, s);
            if(s4.equals("lightBlue")) {
               s4 = "light_blue";
            }

            EnumDyeColor enumdyecolor1 = (EnumDyeColor)hashmap.get(s4);
            int j = parseColor(s3);
            if(enumdyecolor1 != null && j >= 0) {
               float[] afloat = new float[]{(float)(j >> 16 & 255) / 255.0F, (float)(j >> 8 & 255) / 255.0F, (float)(j & 255) / 255.0F};
               afloat1[enumdyecolor1.ordinal()] = afloat;
               ++k;
            } else {
               warn("Invalid color: " + s2 + " = " + s3);
            }
         }
      }

      if(k <= 0) {
         return (float[][])null;
      } else {
         dbg(s1 + " colors: " + k);
         return afloat1;
      }
   }

   private static float[] getDyeColors(EnumDyeColor enumdyecolor, float[][] afloat, float[] afloat1) {
      if(afloat == null) {
         return afloat1;
      } else if(enumdyecolor == null) {
         return afloat1;
      } else {
         float[] afloat2 = afloat[enumdyecolor.ordinal()];
         return afloat2 == null?afloat1:afloat2;
      }
   }

   public static float[] getWolfCollarColors(EnumDyeColor enumdyecolor, float[] afloat) {
      return getDyeColors(enumdyecolor, wolfCollarColors, afloat);
   }

   public static float[] getSheepColors(EnumDyeColor enumdyecolor, float[] afloat) {
      return getDyeColors(enumdyecolor, sheepColors, afloat);
   }

   private static int[] readTextColors(Properties properties, String var1, String s, String s1) {
      int[] aint = new int[32];
      Arrays.fill((int[])aint, (int)-1);
      int i = 0;

      for(String s2 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s3 = properties.getProperty(s2);
         if(s2.startsWith(s)) {
            String s4 = StrUtils.removePrefix(s2, s);
            int j = Config.parseInt(s4, -1);
            int k = parseColor(s3);
            if(j >= 0 && j < aint.length && k >= 0) {
               aint[j] = k;
               ++i;
            } else {
               warn("Invalid color: " + s2 + " = " + s3);
            }
         }
      }

      if(i <= 0) {
         return null;
      } else {
         dbg(s1 + " colors: " + i);
         return aint;
      }
   }

   public static int getTextColor(int i, int j) {
      if(textColors == null) {
         return j;
      } else if(i >= 0 && i < textColors.length) {
         int k = textColors[i];
         return k < 0?j:k;
      } else {
         return j;
      }
   }

   private static int[] readMapColors(Properties properties, String var1, String s, String s1) {
      int[] aint = new int[MapColor.mapColorArray.length];
      Arrays.fill((int[])aint, (int)-1);
      int i = 0;

      for(String s2 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s3 = properties.getProperty(s2);
         if(s2.startsWith(s)) {
            String s4 = StrUtils.removePrefix(s2, s);
            int j = getMapColorIndex(s4);
            int k = parseColor(s3);
            if(j >= 0 && j < aint.length && k >= 0) {
               aint[j] = k;
               ++i;
            } else {
               warn("Invalid color: " + s2 + " = " + s3);
            }
         }
      }

      if(i <= 0) {
         return null;
      } else {
         dbg(s1 + " colors: " + i);
         return aint;
      }
   }

   private static int[] readPotionColors(Properties properties, String var1, String s, String s1) {
      int[] aint = new int[Potion.potionTypes.length];
      Arrays.fill((int[])aint, (int)-1);
      int i = 0;

      for(String s2 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s3 = properties.getProperty(s2);
         if(s2.startsWith(s)) {
            int j = getPotionId(s2);
            int k = parseColor(s3);
            if(j >= 0 && j < aint.length && k >= 0) {
               aint[j] = k;
               ++i;
            } else {
               warn("Invalid color: " + s2 + " = " + s3);
            }
         }
      }

      if(i <= 0) {
         return null;
      } else {
         dbg(s1 + " colors: " + i);
         return aint;
      }
   }

   private static int getPotionId(String s) {
      if(s.equals("potion.water")) {
         return 0;
      } else {
         Potion[] apotion = Potion.potionTypes;

         for(int i = 0; i < apotion.length; ++i) {
            Potion potion = apotion[i];
            if(potion != null && potion.getName().equals(s)) {
               return potion.getId();
            }
         }

         return -1;
      }
   }

   public static int getPotionColor(int i, int j) {
      if(potionColors == null) {
         return j;
      } else if(i >= 0 && i < potionColors.length) {
         int k = potionColors[i];
         return k < 0?j:k;
      } else {
         return j;
      }
   }

   private static int getMapColorIndex(String s) {
      return s == null?-1:(s.equals("air")?MapColor.airColor.colorIndex:(s.equals("grass")?MapColor.grassColor.colorIndex:(s.equals("sand")?MapColor.sandColor.colorIndex:(s.equals("cloth")?MapColor.clothColor.colorIndex:(s.equals("tnt")?MapColor.tntColor.colorIndex:(s.equals("ice")?MapColor.iceColor.colorIndex:(s.equals("iron")?MapColor.ironColor.colorIndex:(s.equals("foliage")?MapColor.foliageColor.colorIndex:(s.equals("clay")?MapColor.clayColor.colorIndex:(s.equals("dirt")?MapColor.dirtColor.colorIndex:(s.equals("stone")?MapColor.stoneColor.colorIndex:(s.equals("water")?MapColor.waterColor.colorIndex:(s.equals("wood")?MapColor.woodColor.colorIndex:(s.equals("quartz")?MapColor.quartzColor.colorIndex:(s.equals("gold")?MapColor.goldColor.colorIndex:(s.equals("diamond")?MapColor.diamondColor.colorIndex:(s.equals("lapis")?MapColor.lapisColor.colorIndex:(s.equals("emerald")?MapColor.emeraldColor.colorIndex:(s.equals("podzol")?MapColor.obsidianColor.colorIndex:(s.equals("netherrack")?MapColor.netherrackColor.colorIndex:(!s.equals("snow") && !s.equals("white")?(!s.equals("adobe") && !s.equals("orange")?(s.equals("magenta")?MapColor.magentaColor.colorIndex:(!s.equals("light_blue") && !s.equals("lightBlue")?(s.equals("yellow")?MapColor.yellowColor.colorIndex:(s.equals("lime")?MapColor.limeColor.colorIndex:(s.equals("pink")?MapColor.pinkColor.colorIndex:(s.equals("gray")?MapColor.grayColor.colorIndex:(s.equals("silver")?MapColor.silverColor.colorIndex:(s.equals("cyan")?MapColor.cyanColor.colorIndex:(s.equals("purple")?MapColor.purpleColor.colorIndex:(s.equals("blue")?MapColor.blueColor.colorIndex:(s.equals("brown")?MapColor.brownColor.colorIndex:(s.equals("green")?MapColor.greenColor.colorIndex:(s.equals("red")?MapColor.redColor.colorIndex:(s.equals("black")?MapColor.blackColor.colorIndex:-1)))))))))))):MapColor.lightBlueColor.colorIndex)):MapColor.adobeColor.colorIndex):MapColor.snowColor.colorIndex)))))))))))))))))))));
   }

   private static int[] getMapColors() {
      MapColor[] amapcolor = MapColor.mapColorArray;
      int[] aint = new int[amapcolor.length];
      Arrays.fill((int[])aint, (int)-1);

      for(int i = 0; i < amapcolor.length && i < aint.length; ++i) {
         MapColor mapcolor = amapcolor[i];
         if(mapcolor != null) {
            aint[i] = mapcolor.colorValue;
         }
      }

      return aint;
   }

   private static void setMapColors(int[] aint) {
      if(aint != null) {
         MapColor[] amapcolor = MapColor.mapColorArray;
         boolean flag = false;

         for(int i = 0; i < amapcolor.length && i < aint.length; ++i) {
            MapColor mapcolor = amapcolor[i];
            if(mapcolor != null) {
               int j = aint[i];
               if(j >= 0 && mapcolor.colorValue != j) {
                  mapcolor.colorValue = j;
                  flag = true;
               }
            }
         }

         if(flag) {
            Minecraft.getMinecraft().getTextureManager().reloadBannerTextures();
         }

      }
   }

   private static int getEntityId(String s) {
      if(s == null) {
         return -1;
      } else {
         int i = EntityList.getIDFromString(s);
         if(i < 0) {
            return -1;
         } else {
            String s1 = EntityList.getStringFromID(i);
            return !Config.equals(s, s1)?-1:i;
         }
      }
   }

   private static void dbg(String s) {
      Config.dbg("CustomColors: " + s);
   }

   private static void warn(String s) {
      Config.warn("CustomColors: " + s);
   }

   public static int getExpBarTextColor(int i) {
      return expBarTextColor < 0?i:expBarTextColor;
   }

   public static int getBossTextColor(int i) {
      return bossTextColor < 0?i:bossTextColor;
   }

   public static int getSignTextColor(int i) {
      return signTextColor < 0?i:signTextColor;
   }

   public interface IColorizer {
      int getColor(IBlockAccess var1, BlockPos var2);

      boolean isColorConstant();
   }
}
