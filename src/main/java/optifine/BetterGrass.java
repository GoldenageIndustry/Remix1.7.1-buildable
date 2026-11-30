package optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockMycelium;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import optifine.BlockModelUtils;
import optifine.Config;

public class BetterGrass {
   private static boolean betterGrass = true;
   private static boolean betterMycelium = true;
   private static boolean betterPodzol = true;
   private static boolean betterGrassSnow = true;
   private static boolean betterMyceliumSnow = true;
   private static boolean betterPodzolSnow = true;
   private static boolean grassMultilayer = false;
   private static TextureAtlasSprite spriteGrass = null;
   private static TextureAtlasSprite spriteGrassSide = null;
   private static TextureAtlasSprite spriteMycelium = null;
   private static TextureAtlasSprite spritePodzol = null;
   private static TextureAtlasSprite spriteSnow = null;
   private static boolean spritesLoaded = false;
   private static IBakedModel modelCubeGrass = null;
   private static IBakedModel modelCubeMycelium = null;
   private static IBakedModel modelCubePodzol = null;
   private static IBakedModel modelCubeSnow = null;
   private static boolean modelsLoaded = false;
   private static final String TEXTURE_GRASS_DEFAULT = "blocks/grass_top";
   private static final String TEXTURE_GRASS_SIDE_DEFAULT = "blocks/grass_side";
   private static final String TEXTURE_MYCELIUM_DEFAULT = "blocks/mycelium_top";
   private static final String TEXTURE_PODZOL_DEFAULT = "blocks/dirt_podzol_top";
   private static final String TEXTURE_SNOW_DEFAULT = "blocks/snow";

   public static void updateIcons(TextureMap texturemap) {
      spritesLoaded = false;
      modelsLoaded = false;
      loadProperties(texturemap);
   }

   public static void update() {
      if(spritesLoaded) {
         modelCubeGrass = BlockModelUtils.makeModelCube((TextureAtlasSprite)spriteGrass, 0);
         if(grassMultilayer) {
            IBakedModel ibakedmodel = BlockModelUtils.makeModelCube((TextureAtlasSprite)spriteGrassSide, -1);
            modelCubeGrass = BlockModelUtils.joinModelsCube(ibakedmodel, modelCubeGrass);
         }

         modelCubeMycelium = BlockModelUtils.makeModelCube((TextureAtlasSprite)spriteMycelium, -1);
         modelCubePodzol = BlockModelUtils.makeModelCube((TextureAtlasSprite)spritePodzol, 0);
         modelCubeSnow = BlockModelUtils.makeModelCube((TextureAtlasSprite)spriteSnow, -1);
         modelsLoaded = true;
      }
   }

   private static void loadProperties(TextureMap texturemap) {
      betterGrass = true;
      betterMycelium = true;
      betterPodzol = true;
      betterGrassSnow = true;
      betterMyceliumSnow = true;
      betterPodzolSnow = true;
      spriteGrass = texturemap.registerSprite(new ResourceLocation("blocks/grass_top"));
      spriteGrassSide = texturemap.registerSprite(new ResourceLocation("blocks/grass_side"));
      spriteMycelium = texturemap.registerSprite(new ResourceLocation("blocks/mycelium_top"));
      spritePodzol = texturemap.registerSprite(new ResourceLocation("blocks/dirt_podzol_top"));
      spriteSnow = texturemap.registerSprite(new ResourceLocation("blocks/snow"));
      spritesLoaded = true;
      String s = "optifine/bettergrass.properties";

      try {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         if(!Config.hasResource(resourcelocation)) {
            return;
         }

         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            return;
         }

         boolean flag = Config.isFromDefaultResourcePack(resourcelocation);
         if(flag) {
            Config.dbg("BetterGrass: Parsing default configuration " + s);
         } else {
            Config.dbg("BetterGrass: Parsing configuration " + s);
         }

         Properties properties = new Properties();
         properties.load(inputstream);
         betterGrass = getBoolean(properties, "grass", true);
         betterMycelium = getBoolean(properties, "mycelium", true);
         betterPodzol = getBoolean(properties, "podzol", true);
         betterGrassSnow = getBoolean(properties, "grass.snow", true);
         betterMyceliumSnow = getBoolean(properties, "mycelium.snow", true);
         betterPodzolSnow = getBoolean(properties, "podzol.snow", true);
         grassMultilayer = getBoolean(properties, "grass.multilayer", false);
         spriteGrass = registerSprite(properties, "texture.grass", "blocks/grass_top", texturemap);
         spriteGrassSide = registerSprite(properties, "texture.grass_side", "blocks/grass_side", texturemap);
         spriteMycelium = registerSprite(properties, "texture.mycelium", "blocks/mycelium_top", texturemap);
         spritePodzol = registerSprite(properties, "texture.podzol", "blocks/dirt_podzol_top", texturemap);
         spriteSnow = registerSprite(properties, "texture.snow", "blocks/snow", texturemap);
      } catch (IOException ioexception) {
         Config.warn("Error reading: " + s + ", " + ioexception.getClass().getName() + ": " + ioexception.getMessage());
      }

   }

   private static TextureAtlasSprite registerSprite(Properties properties, String s, String s1, TextureMap texturemap) {
      String s2 = properties.getProperty(s);
      if(s2 == null) {
         s2 = s1;
      }

      ResourceLocation resourcelocation = new ResourceLocation("textures/" + s2 + ".png");
      if(!Config.hasResource(resourcelocation)) {
         Config.warn("BetterGrass texture not found: " + resourcelocation);
         s2 = s1;
      }

      ResourceLocation resourcelocation1 = new ResourceLocation(s2);
      TextureAtlasSprite textureatlassprite = texturemap.registerSprite(resourcelocation1);
      return textureatlassprite;
   }

   public static List getFaceQuads(IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, EnumFacing enumfacing, List list) {
      if(enumfacing != EnumFacing.UP && enumfacing != EnumFacing.DOWN) {
         if(!modelsLoaded) {
            return list;
         } else {
            Block block = iblockstate.getBlock();
            return block instanceof BlockMycelium?getFaceQuadsMycelium(iblockaccess, iblockstate, blockpos, enumfacing, list):(block instanceof BlockDirt?getFaceQuadsDirt(iblockaccess, iblockstate, blockpos, enumfacing, list):(block instanceof BlockGrass?getFaceQuadsGrass(iblockaccess, iblockstate, blockpos, enumfacing, list):list));
         }
      } else {
         return list;
      }
   }

   private static List getFaceQuadsMycelium(IBlockAccess iblockaccess, IBlockState var1, BlockPos blockpos, EnumFacing enumfacing, List list) {
      Block block = iblockaccess.getBlockState(blockpos.up()).getBlock();
      boolean flag = block == Blocks.snow || block == Blocks.snow_layer;
      if(Config.isBetterGrassFancy()) {
         if(flag) {
            if(betterMyceliumSnow && getBlockAt(blockpos, enumfacing, iblockaccess) == Blocks.snow_layer) {
               return getQuads(modelCubeSnow, enumfacing);
            }
         } else if(betterMycelium && getBlockAt(blockpos.down(), enumfacing, iblockaccess) == Blocks.mycelium) {
            return getQuads(modelCubeMycelium, enumfacing);
         }
      } else if(flag) {
         if(betterMyceliumSnow) {
            return getQuads(modelCubeSnow, enumfacing);
         }
      } else if(betterMycelium) {
         return getQuads(modelCubeMycelium, enumfacing);
      }

      return list;
   }

   private static List getFaceQuadsDirt(IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, EnumFacing enumfacing, List list) {
      Block block = getBlockAt(blockpos, EnumFacing.UP, iblockaccess);
      if(iblockstate.getValue(BlockDirt.VARIANT) != BlockDirt.DirtType.PODZOL) {
         return list;
      } else {
         boolean flag = block == Blocks.snow || block == Blocks.snow_layer;
         if(Config.isBetterGrassFancy()) {
            if(flag) {
               if(betterPodzolSnow && getBlockAt(blockpos, enumfacing, iblockaccess) == Blocks.snow_layer) {
                  return getQuads(modelCubeSnow, enumfacing);
               }
            } else if(betterPodzol) {
               BlockPos blockpos1 = blockpos.down().offset(enumfacing);
               IBlockState iblockstate1 = iblockaccess.getBlockState(blockpos1);
               if(iblockstate1.getBlock() == Blocks.dirt && iblockstate1.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.PODZOL) {
                  return getQuads(modelCubePodzol, enumfacing);
               }
            }
         } else if(flag) {
            if(betterPodzolSnow) {
               return getQuads(modelCubeSnow, enumfacing);
            }
         } else if(betterPodzol) {
            return getQuads(modelCubePodzol, enumfacing);
         }

         return list;
      }
   }

   private static List getFaceQuadsGrass(IBlockAccess iblockaccess, IBlockState var1, BlockPos blockpos, EnumFacing enumfacing, List list) {
      Block block = iblockaccess.getBlockState(blockpos.up()).getBlock();
      boolean flag = block == Blocks.snow || block == Blocks.snow_layer;
      if(Config.isBetterGrassFancy()) {
         if(flag) {
            if(betterGrassSnow && getBlockAt(blockpos, enumfacing, iblockaccess) == Blocks.snow_layer) {
               return getQuads(modelCubeSnow, enumfacing);
            }
         } else if(betterGrass && getBlockAt(blockpos.down(), enumfacing, iblockaccess) == Blocks.grass) {
            return getQuads(modelCubeGrass, enumfacing);
         }
      } else if(flag) {
         if(betterGrassSnow) {
            return getQuads(modelCubeSnow, enumfacing);
         }
      } else if(betterGrass) {
         return getQuads(modelCubeGrass, enumfacing);
      }

      return list;
   }

   private static List getQuads(IBakedModel ibakedmodel, EnumFacing enumfacing) {
      return enumfacing == null?ibakedmodel.getGeneralQuads():ibakedmodel.getFaceQuads(enumfacing);
   }

   private static Block getBlockAt(BlockPos blockpos, EnumFacing enumfacing, IBlockAccess iblockaccess) {
      BlockPos blockpos1 = blockpos.offset(enumfacing);
      Block block = iblockaccess.getBlockState(blockpos1).getBlock();
      return block;
   }

   private static boolean getBoolean(Properties properties, String s, boolean flag) {
      String s1 = properties.getProperty(s);
      return s1 == null?flag:Boolean.parseBoolean(s1);
   }
}
