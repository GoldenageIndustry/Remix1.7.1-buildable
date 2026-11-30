package optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.BetterGrass;
import optifine.Config;
import optifine.ConnectedProperties;
import optifine.Reflector;
import optifine.RenderEnv;
import optifine.ResUtils;

public class ConnectedTextures {
   private static Map[] spriteQuadMaps = null;
   private static ConnectedProperties[][] blockProperties = (ConnectedProperties[][])null;
   private static ConnectedProperties[][] tileProperties = (ConnectedProperties[][])null;
   private static boolean multipass = false;
   private static final int Y_NEG_DOWN = 0;
   private static final int Y_POS_UP = 1;
   private static final int Z_NEG_NORTH = 2;
   private static final int Z_POS_SOUTH = 3;
   private static final int X_NEG_WEST = 4;
   private static final int X_POS_EAST = 5;
   private static final int Y_AXIS = 0;
   private static final int Z_AXIS = 1;
   private static final int X_AXIS = 2;
   private static final String[] propSuffixes = new String[]{"", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
   private static final int[] ctmIndexes = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 0, 0, 0, 0, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 0, 0, 0, 0, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 0, 0, 0, 0, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 0, 0, 0, 0, 0};
   public static final IBlockState AIR_DEFAULT_STATE = Blocks.air.getDefaultState();
   private static TextureAtlasSprite emptySprite = null;

   public static synchronized BakedQuad getConnectedTexture(IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, BakedQuad bakedquad, RenderEnv renderenv) {
      TextureAtlasSprite textureatlassprite = bakedquad.getSprite();
      if(textureatlassprite == null) {
         return bakedquad;
      } else {
         Block block = iblockstate.getBlock();
         EnumFacing enumfacing = bakedquad.getFace();
         if(block instanceof BlockPane && textureatlassprite.getIconName().startsWith("minecraft:blocks/glass_pane_top")) {
            IBlockState iblockstate1 = iblockaccess.getBlockState(blockpos.offset(bakedquad.getFace()));
            if(iblockstate1 == iblockstate) {
               return getQuad(emptySprite, block, iblockstate, bakedquad);
            }
         }

         TextureAtlasSprite textureatlassprite1 = getConnectedTextureMultiPass(iblockaccess, iblockstate, blockpos, enumfacing, textureatlassprite, renderenv);
         return textureatlassprite1 == textureatlassprite?bakedquad:getQuad(textureatlassprite1, block, iblockstate, bakedquad);
      }
   }

   private static BakedQuad getQuad(TextureAtlasSprite textureatlassprite, Block var1, IBlockState var2, BakedQuad bakedquad) {
      if(spriteQuadMaps == null) {
         return bakedquad;
      } else {
         int i = textureatlassprite.getIndexInMap();
         if(i >= 0 && i < spriteQuadMaps.length) {
            Object object = spriteQuadMaps[i];
            if(object == null) {
               object = new IdentityHashMap(1);
               spriteQuadMaps[i] = (Map)object;
            }

            BakedQuad bakedquad1 = (BakedQuad)((Map)object).get(bakedquad);
            if(bakedquad1 == null) {
               bakedquad1 = makeSpriteQuad(bakedquad, textureatlassprite);
               ((Map)object).put(bakedquad, bakedquad1);
            }

            return bakedquad1;
         } else {
            return bakedquad;
         }
      }
   }

   private static BakedQuad makeSpriteQuad(BakedQuad bakedquad, TextureAtlasSprite textureatlassprite) {
      int[] aint = (int[])bakedquad.getVertexData().clone();
      TextureAtlasSprite textureatlassprite1 = bakedquad.getSprite();

      for(int i = 0; i < 4; ++i) {
         fixVertex(aint, i, textureatlassprite1, textureatlassprite);
      }

      BakedQuad bakedquad1 = new BakedQuad(aint, bakedquad.getTintIndex(), bakedquad.getFace(), textureatlassprite);
      return bakedquad1;
   }

   private static void fixVertex(int[] aint, int i, TextureAtlasSprite textureatlassprite, TextureAtlasSprite textureatlassprite1) {
      int j = aint.length / 4;
      int k = j * i;
      float f = Float.intBitsToFloat(aint[k + 4]);
      float f1 = Float.intBitsToFloat(aint[k + 4 + 1]);
      double d0 = textureatlassprite.getSpriteU16(f);
      double d1 = textureatlassprite.getSpriteV16(f1);
      aint[k + 4] = Float.floatToRawIntBits(textureatlassprite1.getInterpolatedU(d0));
      aint[k + 4 + 1] = Float.floatToRawIntBits(textureatlassprite1.getInterpolatedV(d1));
   }

   private static TextureAtlasSprite getConnectedTextureMultiPass(IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, EnumFacing enumfacing, TextureAtlasSprite textureatlassprite, RenderEnv renderenv) {
      TextureAtlasSprite textureatlassprite1 = getConnectedTextureSingle(iblockaccess, iblockstate, blockpos, enumfacing, textureatlassprite, true, renderenv);
      if(!multipass) {
         return textureatlassprite1;
      } else if(textureatlassprite1 == textureatlassprite) {
         return textureatlassprite1;
      } else {
         TextureAtlasSprite textureatlassprite2 = textureatlassprite1;

         for(int i = 0; i < 3; ++i) {
            TextureAtlasSprite textureatlassprite3 = getConnectedTextureSingle(iblockaccess, iblockstate, blockpos, enumfacing, textureatlassprite2, false, renderenv);
            if(textureatlassprite3 == textureatlassprite2) {
               break;
            }

            textureatlassprite2 = textureatlassprite3;
         }

         return textureatlassprite2;
      }
   }

   public static TextureAtlasSprite getConnectedTextureSingle(IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, EnumFacing enumfacing, TextureAtlasSprite textureatlassprite, boolean flag, RenderEnv renderenv) {
      Block block = iblockstate.getBlock();
      if(!(iblockstate instanceof BlockStateBase)) {
         return textureatlassprite;
      } else {
         BlockStateBase blockstatebase = (BlockStateBase)iblockstate;
         if(tileProperties != null) {
            int i = textureatlassprite.getIndexInMap();
            if(i >= 0 && i < tileProperties.length) {
               ConnectedProperties[] aconnectedproperties = tileProperties[i];
               if(aconnectedproperties != null) {
                  int j = getSide(enumfacing);

                  for(int k = 0; k < aconnectedproperties.length; ++k) {
                     ConnectedProperties connectedproperties = aconnectedproperties[k];
                     if(connectedproperties != null && connectedproperties.matchesBlockId(blockstatebase.getBlockId())) {
                        TextureAtlasSprite textureatlassprite1 = getConnectedTexture(connectedproperties, iblockaccess, blockstatebase, blockpos, j, textureatlassprite, renderenv);
                        if(textureatlassprite1 != null) {
                           return textureatlassprite1;
                        }
                     }
                  }
               }
            }
         }

         if(blockProperties != null && flag) {
            int l = renderenv.getBlockId();
            if(l >= 0 && l < blockProperties.length) {
               ConnectedProperties[] aconnectedproperties1 = blockProperties[l];
               if(aconnectedproperties1 != null) {
                  int i1 = getSide(enumfacing);

                  for(int j1 = 0; j1 < aconnectedproperties1.length; ++j1) {
                     ConnectedProperties connectedproperties1 = aconnectedproperties1[j1];
                     if(connectedproperties1 != null && connectedproperties1.matchesIcon(textureatlassprite)) {
                        TextureAtlasSprite textureatlassprite2 = getConnectedTexture(connectedproperties1, iblockaccess, blockstatebase, blockpos, i1, textureatlassprite, renderenv);
                        if(textureatlassprite2 != null) {
                           return textureatlassprite2;
                        }
                     }
                  }
               }
            }
         }

         return textureatlassprite;
      }
   }

   public static int getSide(EnumFacing enumfacing) {
      if(enumfacing == null) {
         return -1;
      } else {
         switch(enumfacing) {
         case DOWN:
            return 0;
         case UP:
            return 1;
         case EAST:
            return 5;
         case WEST:
            return 4;
         case NORTH:
            return 2;
         case SOUTH:
            return 3;
         default:
            return -1;
         }
      }
   }

   private static EnumFacing getFacing(int i) {
      switch(i) {
      case 0:
         return EnumFacing.DOWN;
      case 1:
         return EnumFacing.UP;
      case 2:
         return EnumFacing.NORTH;
      case 3:
         return EnumFacing.SOUTH;
      case 4:
         return EnumFacing.WEST;
      case 5:
         return EnumFacing.EAST;
      default:
         return EnumFacing.UP;
      }
   }

   private static TextureAtlasSprite getConnectedTexture(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, BlockStateBase blockstatebase, BlockPos blockpos, int i, TextureAtlasSprite textureatlassprite, RenderEnv renderenv) {
      int j = 0;
      int k = blockstatebase.getMetadata();
      int l = k;
      Block block = blockstatebase.getBlock();
      if(block instanceof BlockRotatedPillar) {
         j = getWoodAxis(i, k);
         if(connectedproperties.getMetadataMax() <= 3) {
            l = k & 3;
         }
      }

      if(block instanceof BlockQuartz) {
         j = getQuartzAxis(i, k);
         if(connectedproperties.getMetadataMax() <= 2 && l > 2) {
            l = 2;
         }
      }

      if(!connectedproperties.matchesBlock(blockstatebase.getBlockId(), l)) {
         return null;
      } else {
         if(i >= 0 && connectedproperties.faces != 63) {
            int i1 = i;
            if(j != 0) {
               i1 = fixSideByAxis(i, j);
            }

            if((1 << i1 & connectedproperties.faces) == 0) {
               return null;
            }
         }

         int j1 = blockpos.getY();
         if(connectedproperties.heights != null && !connectedproperties.heights.isInRange(j1)) {
            return null;
         } else {
            if(connectedproperties.biomes != null) {
               BiomeGenBase biomegenbase = iblockaccess.getBiomeGenForCoords(blockpos);
               if(!connectedproperties.matchesBiome(biomegenbase)) {
                  return null;
               }
            }

            switch(connectedproperties.method) {
            case 1:
               return getConnectedTextureCtm(connectedproperties, iblockaccess, blockstatebase, blockpos, j, i, textureatlassprite, k, renderenv);
            case 2:
               return getConnectedTextureHorizontal(connectedproperties, iblockaccess, blockstatebase, blockpos, j, i, textureatlassprite, k);
            case 3:
               return getConnectedTextureTop(connectedproperties, iblockaccess, blockstatebase, blockpos, j, i, textureatlassprite, k);
            case 4:
               return getConnectedTextureRandom(connectedproperties, iblockaccess, blockstatebase, blockpos, i);
            case 5:
               return getConnectedTextureRepeat(connectedproperties, blockpos, i);
            case 6:
               return getConnectedTextureVertical(connectedproperties, iblockaccess, blockstatebase, blockpos, j, i, textureatlassprite, k);
            case 7:
               return getConnectedTextureFixed(connectedproperties);
            case 8:
               return getConnectedTextureHorizontalVertical(connectedproperties, iblockaccess, blockstatebase, blockpos, j, i, textureatlassprite, k);
            case 9:
               return getConnectedTextureVerticalHorizontal(connectedproperties, iblockaccess, blockstatebase, blockpos, j, i, textureatlassprite, k);
            default:
               return null;
            }
         }
      }
   }

   private static int fixSideByAxis(int i, int j) {
      switch(j) {
      case 0:
         return i;
      case 1:
         switch(i) {
         case 0:
            return 2;
         case 1:
            return 3;
         case 2:
            return 1;
         case 3:
            return 0;
         default:
            return i;
         }
      case 2:
         switch(i) {
         case 0:
            return 4;
         case 1:
            return 5;
         case 2:
         case 3:
         default:
            return i;
         case 4:
            return 1;
         case 5:
            return 0;
         }
      default:
         return i;
      }
   }

   private static int getWoodAxis(int var0, int i) {
      int j = (i & 12) >> 2;
      switch(j) {
      case 1:
         return 2;
      case 2:
         return 1;
      default:
         return 0;
      }
   }

   private static int getQuartzAxis(int var0, int i) {
      switch(i) {
      case 3:
         return 2;
      case 4:
         return 1;
      default:
         return 0;
      }
   }

   private static TextureAtlasSprite getConnectedTextureRandom(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, BlockStateBase blockstatebase, BlockPos blockpos, int i) {
      if(connectedproperties.tileIcons.length == 1) {
         return connectedproperties.tileIcons[0];
      } else {
         int j = i / connectedproperties.symmetry * connectedproperties.symmetry;
         if(connectedproperties.linked) {
            BlockPos blockpos1 = blockpos.down();

            for(IBlockState iblockstate = iblockaccess.getBlockState(blockpos1); iblockstate.getBlock() == blockstatebase.getBlock(); iblockstate = iblockaccess.getBlockState(blockpos1)) {
               blockpos = blockpos1;
               blockpos1 = blockpos1.down();
               if(blockpos1.getY() < 0) {
                  break;
               }
            }
         }

         int i1 = Config.getRandom(blockpos, j) & Integer.MAX_VALUE;
         int j1 = 0;
         if(connectedproperties.weights == null) {
            j1 = i1 % connectedproperties.tileIcons.length;
         } else {
            int k = i1 % connectedproperties.sumAllWeights;
            int[] aint = connectedproperties.sumWeights;

            for(int l = 0; l < aint.length; ++l) {
               if(k < aint[l]) {
                  j1 = l;
                  break;
               }
            }
         }

         return connectedproperties.tileIcons[j1];
      }
   }

   private static TextureAtlasSprite getConnectedTextureFixed(ConnectedProperties connectedproperties) {
      return connectedproperties.tileIcons[0];
   }

   private static TextureAtlasSprite getConnectedTextureRepeat(ConnectedProperties connectedproperties, BlockPos blockpos, int i) {
      if(connectedproperties.tileIcons.length == 1) {
         return connectedproperties.tileIcons[0];
      } else {
         int j = blockpos.getX();
         int k = blockpos.getY();
         int l = blockpos.getZ();
         int i1 = 0;
         int j1 = 0;
         switch(i) {
         case 0:
            i1 = j;
            j1 = l;
            break;
         case 1:
            i1 = j;
            j1 = l;
            break;
         case 2:
            i1 = -j - 1;
            j1 = -k;
            break;
         case 3:
            i1 = j;
            j1 = -k;
            break;
         case 4:
            i1 = l;
            j1 = -k;
            break;
         case 5:
            i1 = -l - 1;
            j1 = -k;
         }

         i1 = i1 % connectedproperties.width;
         j1 = j1 % connectedproperties.height;
         if(i1 < 0) {
            i1 += connectedproperties.width;
         }

         if(j1 < 0) {
            j1 += connectedproperties.height;
         }

         int k1 = j1 * connectedproperties.width + i1;
         return connectedproperties.tileIcons[k1];
      }
   }

   private static TextureAtlasSprite getConnectedTextureCtm(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int var4, int i, TextureAtlasSprite textureatlassprite, int j, RenderEnv renderenv) {
      boolean[] aboolean = renderenv.getBorderFlags();
      switch(i) {
      case 0:
         aboolean[0] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), i, textureatlassprite, j);
         aboolean[1] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), i, textureatlassprite, j);
         aboolean[2] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), i, textureatlassprite, j);
         aboolean[3] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), i, textureatlassprite, j);
         break;
      case 1:
         aboolean[0] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), i, textureatlassprite, j);
         aboolean[1] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), i, textureatlassprite, j);
         aboolean[2] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), i, textureatlassprite, j);
         aboolean[3] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), i, textureatlassprite, j);
         break;
      case 2:
         aboolean[0] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), i, textureatlassprite, j);
         aboolean[1] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), i, textureatlassprite, j);
         aboolean[2] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), i, textureatlassprite, j);
         aboolean[3] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), i, textureatlassprite, j);
         break;
      case 3:
         aboolean[0] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), i, textureatlassprite, j);
         aboolean[1] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), i, textureatlassprite, j);
         aboolean[2] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), i, textureatlassprite, j);
         aboolean[3] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), i, textureatlassprite, j);
         break;
      case 4:
         aboolean[0] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), i, textureatlassprite, j);
         aboolean[1] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), i, textureatlassprite, j);
         aboolean[2] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), i, textureatlassprite, j);
         aboolean[3] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), i, textureatlassprite, j);
         break;
      case 5:
         aboolean[0] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), i, textureatlassprite, j);
         aboolean[1] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), i, textureatlassprite, j);
         aboolean[2] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), i, textureatlassprite, j);
         aboolean[3] = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), i, textureatlassprite, j);
      }

      byte b0 = 0;
      if(aboolean[0] & !aboolean[1] & !aboolean[2] & !aboolean[3]) {
         b0 = 3;
      } else if(!aboolean[0] & aboolean[1] & !aboolean[2] & !aboolean[3]) {
         b0 = 1;
      } else if(!aboolean[0] & !aboolean[1] & aboolean[2] & !aboolean[3]) {
         b0 = 12;
      } else if(!aboolean[0] & !aboolean[1] & !aboolean[2] & aboolean[3]) {
         b0 = 36;
      } else if(aboolean[0] & aboolean[1] & !aboolean[2] & !aboolean[3]) {
         b0 = 2;
      } else if(!aboolean[0] & !aboolean[1] & aboolean[2] & aboolean[3]) {
         b0 = 24;
      } else if(aboolean[0] & !aboolean[1] & aboolean[2] & !aboolean[3]) {
         b0 = 15;
      } else if(aboolean[0] & !aboolean[1] & !aboolean[2] & aboolean[3]) {
         b0 = 39;
      } else if(!aboolean[0] & aboolean[1] & aboolean[2] & !aboolean[3]) {
         b0 = 13;
      } else if(!aboolean[0] & aboolean[1] & !aboolean[2] & aboolean[3]) {
         b0 = 37;
      } else if(!aboolean[0] & aboolean[1] & aboolean[2] & aboolean[3]) {
         b0 = 25;
      } else if(aboolean[0] & !aboolean[1] & aboolean[2] & aboolean[3]) {
         b0 = 27;
      } else if(aboolean[0] & aboolean[1] & !aboolean[2] & aboolean[3]) {
         b0 = 38;
      } else if(aboolean[0] & aboolean[1] & aboolean[2] & !aboolean[3]) {
         b0 = 14;
      } else if(aboolean[0] & aboolean[1] & aboolean[2] & aboolean[3]) {
         b0 = 26;
      }

      if(b0 == 0) {
         return connectedproperties.tileIcons[b0];
      } else if(!Config.isConnectedTexturesFancy()) {
         return connectedproperties.tileIcons[b0];
      } else {
         switch(i) {
         case 0:
            aboolean[0] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().north(), i, textureatlassprite, j);
            aboolean[1] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().north(), i, textureatlassprite, j);
            aboolean[2] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().south(), i, textureatlassprite, j);
            aboolean[3] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().south(), i, textureatlassprite, j);
            break;
         case 1:
            aboolean[0] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().south(), i, textureatlassprite, j);
            aboolean[1] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().south(), i, textureatlassprite, j);
            aboolean[2] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().north(), i, textureatlassprite, j);
            aboolean[3] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().north(), i, textureatlassprite, j);
            break;
         case 2:
            aboolean[0] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().down(), i, textureatlassprite, j);
            aboolean[1] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().down(), i, textureatlassprite, j);
            aboolean[2] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().up(), i, textureatlassprite, j);
            aboolean[3] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().up(), i, textureatlassprite, j);
            break;
         case 3:
            aboolean[0] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().down(), i, textureatlassprite, j);
            aboolean[1] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().down(), i, textureatlassprite, j);
            aboolean[2] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east().up(), i, textureatlassprite, j);
            aboolean[3] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west().up(), i, textureatlassprite, j);
            break;
         case 4:
            aboolean[0] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down().south(), i, textureatlassprite, j);
            aboolean[1] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down().north(), i, textureatlassprite, j);
            aboolean[2] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up().south(), i, textureatlassprite, j);
            aboolean[3] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up().north(), i, textureatlassprite, j);
            break;
         case 5:
            aboolean[0] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down().north(), i, textureatlassprite, j);
            aboolean[1] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down().south(), i, textureatlassprite, j);
            aboolean[2] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up().north(), i, textureatlassprite, j);
            aboolean[3] = !isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up().south(), i, textureatlassprite, j);
         }

         if(b0 == 13 && aboolean[0]) {
            b0 = 4;
         } else if(b0 == 15 && aboolean[1]) {
            b0 = 5;
         } else if(b0 == 37 && aboolean[2]) {
            b0 = 16;
         } else if(b0 == 39 && aboolean[3]) {
            b0 = 17;
         } else if(b0 == 14 && aboolean[0] && aboolean[1]) {
            b0 = 7;
         } else if(b0 == 25 && aboolean[0] && aboolean[2]) {
            b0 = 6;
         } else if(b0 == 27 && aboolean[3] && aboolean[1]) {
            b0 = 19;
         } else if(b0 == 38 && aboolean[3] && aboolean[2]) {
            b0 = 18;
         } else if(b0 == 14 && !aboolean[0] && aboolean[1]) {
            b0 = 31;
         } else if(b0 == 25 && aboolean[0] && !aboolean[2]) {
            b0 = 30;
         } else if(b0 == 27 && !aboolean[3] && aboolean[1]) {
            b0 = 41;
         } else if(b0 == 38 && aboolean[3] && !aboolean[2]) {
            b0 = 40;
         } else if(b0 == 14 && aboolean[0] && !aboolean[1]) {
            b0 = 29;
         } else if(b0 == 25 && !aboolean[0] && aboolean[2]) {
            b0 = 28;
         } else if(b0 == 27 && aboolean[3] && !aboolean[1]) {
            b0 = 43;
         } else if(b0 == 38 && !aboolean[3] && aboolean[2]) {
            b0 = 42;
         } else if(b0 == 26 && aboolean[0] && aboolean[1] && aboolean[2] && aboolean[3]) {
            b0 = 46;
         } else if(b0 == 26 && !aboolean[0] && aboolean[1] && aboolean[2] && aboolean[3]) {
            b0 = 9;
         } else if(b0 == 26 && aboolean[0] && !aboolean[1] && aboolean[2] && aboolean[3]) {
            b0 = 21;
         } else if(b0 == 26 && aboolean[0] && aboolean[1] && !aboolean[2] && aboolean[3]) {
            b0 = 8;
         } else if(b0 == 26 && aboolean[0] && aboolean[1] && aboolean[2] && !aboolean[3]) {
            b0 = 20;
         } else if(b0 == 26 && aboolean[0] && aboolean[1] && !aboolean[2] && !aboolean[3]) {
            b0 = 11;
         } else if(b0 == 26 && !aboolean[0] && !aboolean[1] && aboolean[2] && aboolean[3]) {
            b0 = 22;
         } else if(b0 == 26 && !aboolean[0] && aboolean[1] && !aboolean[2] && aboolean[3]) {
            b0 = 23;
         } else if(b0 == 26 && aboolean[0] && !aboolean[1] && aboolean[2] && !aboolean[3]) {
            b0 = 10;
         } else if(b0 == 26 && aboolean[0] && !aboolean[1] && !aboolean[2] && aboolean[3]) {
            b0 = 34;
         } else if(b0 == 26 && !aboolean[0] && aboolean[1] && aboolean[2] && !aboolean[3]) {
            b0 = 35;
         } else if(b0 == 26 && aboolean[0] && !aboolean[1] && !aboolean[2] && !aboolean[3]) {
            b0 = 32;
         } else if(b0 == 26 && !aboolean[0] && aboolean[1] && !aboolean[2] && !aboolean[3]) {
            b0 = 33;
         } else if(b0 == 26 && !aboolean[0] && !aboolean[1] && aboolean[2] && !aboolean[3]) {
            b0 = 44;
         } else if(b0 == 26 && !aboolean[0] && !aboolean[1] && !aboolean[2] && aboolean[3]) {
            b0 = 45;
         }

         return connectedproperties.tileIcons[b0];
      }
   }

   private static boolean isNeighbour(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int i, TextureAtlasSprite textureatlassprite, int var6) {
      IBlockState iblockstate1 = iblockaccess.getBlockState(blockpos);
      if(iblockstate == iblockstate1) {
         return true;
      } else if(connectedproperties.connect == 2) {
         if(iblockstate1 == null) {
            return false;
         } else if(iblockstate1 == AIR_DEFAULT_STATE) {
            return false;
         } else {
            TextureAtlasSprite textureatlassprite1 = getNeighbourIcon(iblockaccess, blockpos, iblockstate1, i);
            return textureatlassprite1 == textureatlassprite;
         }
      } else {
         return connectedproperties.connect == 3?(iblockstate1 == null?false:(iblockstate1 == AIR_DEFAULT_STATE?false:iblockstate1.getBlock().getMaterial() == iblockstate.getBlock().getMaterial())):false;
      }
   }

   private static TextureAtlasSprite getNeighbourIcon(IBlockAccess iblockaccess, BlockPos blockpos, IBlockState iblockstate, int i) {
      iblockstate = iblockstate.getBlock().getActualState(iblockstate, iblockaccess, blockpos);
      IBakedModel ibakedmodel = Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getModelForState(iblockstate);
      if(ibakedmodel == null) {
         return null;
      } else {
         if(Reflector.ForgeBlock_getExtendedState.exists()) {
            iblockstate = (IBlockState)Reflector.call(iblockstate.getBlock(), Reflector.ForgeBlock_getExtendedState, new Object[]{iblockstate, iblockaccess, blockpos});
         }

         EnumFacing enumfacing = getFacing(i);
         List list = ibakedmodel.getFaceQuads(enumfacing);
         if(list == null) {
            return null;
         } else {
            if(Config.isBetterGrass()) {
               list = BetterGrass.getFaceQuads(iblockaccess, iblockstate, blockpos, enumfacing, list);
            }

            if(list.size() > 0) {
               BakedQuad bakedquad1 = (BakedQuad)list.get(0);
               return bakedquad1.getSprite();
            } else {
               List list1 = ibakedmodel.getGeneralQuads();
               if(list1 == null) {
                  return null;
               } else {
                  for(int j = 0; j < list1.size(); ++j) {
                     BakedQuad bakedquad = (BakedQuad)list1.get(j);
                     if(bakedquad.getFace() == enumfacing) {
                        return bakedquad.getSprite();
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private static TextureAtlasSprite getConnectedTextureHorizontal(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int i, int j, TextureAtlasSprite textureatlassprite, int k) {
      boolean flag;
      boolean flag1;
      flag = false;
      flag1 = false;
      label0:
      switch(i) {
      case 0:
         switch(j) {
         case 0:
         case 1:
            return null;
         case 2:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), j, textureatlassprite, k);
            break label0;
         case 3:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), j, textureatlassprite, k);
            break label0;
         case 4:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), j, textureatlassprite, k);
            break label0;
         case 5:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), j, textureatlassprite, k);
         default:
            break label0;
         }
      case 1:
         switch(j) {
         case 0:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), j, textureatlassprite, k);
            break label0;
         case 1:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), j, textureatlassprite, k);
            break label0;
         case 2:
         case 3:
            return null;
         case 4:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), j, textureatlassprite, k);
            break label0;
         case 5:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), j, textureatlassprite, k);
         default:
            break label0;
         }
      case 2:
         switch(j) {
         case 0:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), j, textureatlassprite, k);
            break;
         case 1:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), j, textureatlassprite, k);
            break;
         case 2:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), j, textureatlassprite, k);
            break;
         case 3:
            flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), j, textureatlassprite, k);
            flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), j, textureatlassprite, k);
            break;
         case 4:
         case 5:
            return null;
         }
      }

      byte b0 = 3;
      if(flag) {
         if(flag1) {
            b0 = 1;
         } else {
            b0 = 2;
         }
      } else if(flag1) {
         b0 = 0;
      } else {
         b0 = 3;
      }

      return connectedproperties.tileIcons[b0];
   }

   private static TextureAtlasSprite getConnectedTextureVertical(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int i, int j, TextureAtlasSprite textureatlassprite, int k) {
      boolean flag = false;
      boolean flag1 = false;
      switch(i) {
      case 0:
         if(j == 1 || j == 0) {
            return null;
         }

         flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.down(), j, textureatlassprite, k);
         flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), j, textureatlassprite, k);
         break;
      case 1:
         if(j == 3 || j == 2) {
            return null;
         }

         flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), j, textureatlassprite, k);
         flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.north(), j, textureatlassprite, k);
         break;
      case 2:
         if(j == 5 || j == 4) {
            return null;
         }

         flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.west(), j, textureatlassprite, k);
         flag1 = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), j, textureatlassprite, k);
      }

      byte b0 = 3;
      if(flag) {
         if(flag1) {
            b0 = 1;
         } else {
            b0 = 2;
         }
      } else if(flag1) {
         b0 = 0;
      } else {
         b0 = 3;
      }

      return connectedproperties.tileIcons[b0];
   }

   private static TextureAtlasSprite getConnectedTextureHorizontalVertical(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int i, int j, TextureAtlasSprite textureatlassprite, int k) {
      TextureAtlasSprite[] atextureatlassprite = connectedproperties.tileIcons;
      TextureAtlasSprite textureatlassprite1 = getConnectedTextureHorizontal(connectedproperties, iblockaccess, iblockstate, blockpos, i, j, textureatlassprite, k);
      if(textureatlassprite1 != null && textureatlassprite1 != textureatlassprite && textureatlassprite1 != atextureatlassprite[3]) {
         return textureatlassprite1;
      } else {
         TextureAtlasSprite textureatlassprite2 = getConnectedTextureVertical(connectedproperties, iblockaccess, iblockstate, blockpos, i, j, textureatlassprite, k);
         return textureatlassprite2 == atextureatlassprite[0]?atextureatlassprite[4]:(textureatlassprite2 == atextureatlassprite[1]?atextureatlassprite[5]:(textureatlassprite2 == atextureatlassprite[2]?atextureatlassprite[6]:textureatlassprite2));
      }
   }

   private static TextureAtlasSprite getConnectedTextureVerticalHorizontal(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int i, int j, TextureAtlasSprite textureatlassprite, int k) {
      TextureAtlasSprite[] atextureatlassprite = connectedproperties.tileIcons;
      TextureAtlasSprite textureatlassprite1 = getConnectedTextureVertical(connectedproperties, iblockaccess, iblockstate, blockpos, i, j, textureatlassprite, k);
      if(textureatlassprite1 != null && textureatlassprite1 != textureatlassprite && textureatlassprite1 != atextureatlassprite[3]) {
         return textureatlassprite1;
      } else {
         TextureAtlasSprite textureatlassprite2 = getConnectedTextureHorizontal(connectedproperties, iblockaccess, iblockstate, blockpos, i, j, textureatlassprite, k);
         return textureatlassprite2 == atextureatlassprite[0]?atextureatlassprite[4]:(textureatlassprite2 == atextureatlassprite[1]?atextureatlassprite[5]:(textureatlassprite2 == atextureatlassprite[2]?atextureatlassprite[6]:textureatlassprite2));
      }
   }

   private static TextureAtlasSprite getConnectedTextureTop(ConnectedProperties connectedproperties, IBlockAccess iblockaccess, IBlockState iblockstate, BlockPos blockpos, int i, int j, TextureAtlasSprite textureatlassprite, int k) {
      boolean flag = false;
      switch(i) {
      case 0:
         if(j == 1 || j == 0) {
            return null;
         }

         flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.up(), j, textureatlassprite, k);
         break;
      case 1:
         if(j == 3 || j == 2) {
            return null;
         }

         flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.south(), j, textureatlassprite, k);
         break;
      case 2:
         if(j == 5 || j == 4) {
            return null;
         }

         flag = isNeighbour(connectedproperties, iblockaccess, iblockstate, blockpos.east(), j, textureatlassprite, k);
      }

      if(flag) {
         return connectedproperties.tileIcons[0];
      } else {
         return null;
      }
   }

   public static void updateIcons(TextureMap texturemap) {
      blockProperties = (ConnectedProperties[][])null;
      tileProperties = (ConnectedProperties[][])null;
      spriteQuadMaps = null;
      if(Config.isConnectedTextures()) {
         IResourcePack[] airesourcepack = Config.getResourcePacks();

         for(int i = airesourcepack.length - 1; i >= 0; --i) {
            IResourcePack iresourcepack = airesourcepack[i];
            updateIcons(texturemap, iresourcepack);
         }

         updateIcons(texturemap, Config.getDefaultResourcePack());
         ResourceLocation resourcelocation = new ResourceLocation("mcpatcher/ctm/default/empty");
         emptySprite = texturemap.registerSprite(resourcelocation);
         spriteQuadMaps = new Map[texturemap.getCountRegisteredSprites() + 1];
         if(blockProperties.length <= 0) {
            blockProperties = (ConnectedProperties[][])null;
         }

         if(tileProperties.length <= 0) {
            tileProperties = (ConnectedProperties[][])null;
         }

      }
   }

   private static void updateIconEmpty(TextureMap var0) {
   }

   public static void updateIcons(TextureMap texturemap, IResourcePack iresourcepack) {
      String[] astring = ResUtils.collectFiles(iresourcepack, "mcpatcher/ctm/", ".properties", getDefaultCtmPaths());
      Arrays.sort((Object[])astring);
      List list = makePropertyList(tileProperties);
      List list1 = makePropertyList(blockProperties);

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         Config.dbg("ConnectedTextures: " + s);

         try {
            ResourceLocation resourcelocation = new ResourceLocation(s);
            InputStream inputstream = iresourcepack.getInputStream(resourcelocation);
            if(inputstream == null) {
               Config.warn("ConnectedTextures file not found: " + s);
            } else {
               Properties properties = new Properties();
               properties.load(inputstream);
               ConnectedProperties connectedproperties = new ConnectedProperties(properties, s);
               if(connectedproperties.isValid(s)) {
                  connectedproperties.updateIcons(texturemap);
                  addToTileList(connectedproperties, list);
                  addToBlockList(connectedproperties, list1);
               }
            }
         } catch (FileNotFoundException var11) {
            Config.warn("ConnectedTextures file not found: " + s);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      blockProperties = propertyListToArray(list1);
      tileProperties = propertyListToArray(list);
      multipass = detectMultipass();
      Config.dbg("Multipass connected textures: " + multipass);
   }

   private static List makePropertyList(ConnectedProperties[][] aconnectedproperties) {
      ArrayList arraylist = new ArrayList();
      if(aconnectedproperties != null) {
         for(int i = 0; i < aconnectedproperties.length; ++i) {
            ConnectedProperties[] aconnectedproperties1 = aconnectedproperties[i];
            ArrayList arraylist1 = null;
            if(aconnectedproperties1 != null) {
               arraylist1 = new ArrayList(Arrays.asList(aconnectedproperties1));
            }

            arraylist.add(arraylist1);
         }
      }

      return arraylist;
   }

   private static boolean detectMultipass() {
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < tileProperties.length; ++i) {
         ConnectedProperties[] aconnectedproperties = tileProperties[i];
         if(aconnectedproperties != null) {
            arraylist.addAll(Arrays.asList(aconnectedproperties));
         }
      }

      for(int k = 0; k < blockProperties.length; ++k) {
         ConnectedProperties[] aconnectedproperties2 = blockProperties[k];
         if(aconnectedproperties2 != null) {
            arraylist.addAll(Arrays.asList(aconnectedproperties2));
         }
      }

      ConnectedProperties[] aconnectedproperties1 = (ConnectedProperties[])((ConnectedProperties[])arraylist.toArray(new ConnectedProperties[arraylist.size()]));
      HashSet hashset1 = new HashSet();
      HashSet hashset = new HashSet();

      for(int j = 0; j < aconnectedproperties1.length; ++j) {
         ConnectedProperties connectedproperties = aconnectedproperties1[j];
         if(connectedproperties.matchTileIcons != null) {
            hashset1.addAll(Arrays.asList(connectedproperties.matchTileIcons));
         }

         if(connectedproperties.tileIcons != null) {
            hashset.addAll(Arrays.asList(connectedproperties.tileIcons));
         }
      }

      hashset1.retainAll(hashset);
      return !hashset1.isEmpty();
   }

   private static ConnectedProperties[][] propertyListToArray(List list) {
      ConnectedProperties[][] aconnectedproperties = new ConnectedProperties[list.size()][];

      for(int i = 0; i < list.size(); ++i) {
         List list1 = (List)list.get(i);
         if(list1 != null) {
            ConnectedProperties[] aconnectedproperties1 = (ConnectedProperties[])((ConnectedProperties[])list1.toArray(new ConnectedProperties[list1.size()]));
            aconnectedproperties[i] = aconnectedproperties1;
         }
      }

      return aconnectedproperties;
   }

   private static void addToTileList(ConnectedProperties connectedproperties, List list) {
      if(connectedproperties.matchTileIcons != null) {
         for(int i = 0; i < connectedproperties.matchTileIcons.length; ++i) {
            TextureAtlasSprite textureatlassprite = connectedproperties.matchTileIcons[i];
            if(!(textureatlassprite instanceof TextureAtlasSprite)) {
               Config.warn("TextureAtlasSprite is not TextureAtlasSprite: " + textureatlassprite + ", name: " + textureatlassprite.getIconName());
            } else {
               int j = textureatlassprite.getIndexInMap();
               if(j < 0) {
                  Config.warn("Invalid tile ID: " + j + ", icon: " + textureatlassprite.getIconName());
               } else {
                  addToList(connectedproperties, list, j);
               }
            }
         }

      }
   }

   private static void addToBlockList(ConnectedProperties connectedproperties, List list) {
      if(connectedproperties.matchBlocks != null) {
         for(int i = 0; i < connectedproperties.matchBlocks.length; ++i) {
            int j = connectedproperties.matchBlocks[i].getBlockId();
            if(j < 0) {
               Config.warn("Invalid block ID: " + j);
            } else {
               addToList(connectedproperties, list, j);
            }
         }

      }
   }

   private static void addToList(ConnectedProperties connectedproperties, List list, int i) {
      while(i >= list.size()) {
         list.add(null);
      }

      Object object = (List)list.get(i);
      if(object == null) {
         object = new ArrayList();
         list.set(i, object);
      }

      ((List)object).add(connectedproperties);
   }

   private static String[] getDefaultCtmPaths() {
      ArrayList arraylist = new ArrayList();
      String s = "mcpatcher/ctm/default/";
      if(Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/glass.png"))) {
         arraylist.add(s + "glass.properties");
         arraylist.add(s + "glasspane.properties");
      }

      if(Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/bookshelf.png"))) {
         arraylist.add(s + "bookshelf.properties");
      }

      if(Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/sandstone_normal.png"))) {
         arraylist.add(s + "sandstone.properties");
      }

      String[] astring = new String[]{"white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "silver", "cyan", "purple", "blue", "brown", "green", "red", "black"};

      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         if(Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/glass_" + s1 + ".png"))) {
            arraylist.add(s + i + "_glass_" + s1 + "/glass_" + s1 + ".properties");
            arraylist.add(s + i + "_glass_" + s1 + "/glass_pane_" + s1 + ".properties");
         }
      }

      String[] astring1 = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      return astring1;
   }

   public static int getPaneTextureIndex(boolean flag, boolean flag1, boolean flag2, boolean flag3) {
      return flag1 && flag?(flag2?(flag3?34:50):(flag3?18:2)):(flag1 && !flag?(flag2?(flag3?35:51):(flag3?19:3)):(!flag1 && flag?(flag2?(flag3?33:49):(flag3?17:1)):(flag2?(flag3?32:48):(flag3?16:0))));
   }

   public static int getReversePaneTextureIndex(int i) {
      int j = i % 16;
      return j == 1?i + 2:(j == 3?i - 2:i);
   }

   public static TextureAtlasSprite getCtmTexture(ConnectedProperties connectedproperties, int i, TextureAtlasSprite textureatlassprite) {
      if(connectedproperties.method != 1) {
         return textureatlassprite;
      } else if(i >= 0 && i < ctmIndexes.length) {
         int j = ctmIndexes[i];
         TextureAtlasSprite[] atextureatlassprite = connectedproperties.tileIcons;
         return j >= 0 && j < atextureatlassprite.length?atextureatlassprite[j]:textureatlassprite;
      } else {
         return textureatlassprite;
      }
   }
}
