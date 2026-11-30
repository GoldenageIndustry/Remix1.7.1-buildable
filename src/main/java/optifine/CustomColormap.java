package optifine;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.BlockPosM;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.CustomColors;
import optifine.MatchBlock;
import optifine.Matches;
import optifine.TextureUtils;

public class CustomColormap implements CustomColors.IColorizer {
   public String name = null;
   public String basePath = null;
   private int format = -1;
   private MatchBlock[] matchBlocks = null;
   private String source = null;
   private int color = -1;
   private int yVariance = 0;
   private int yOffset = 0;
   private int width = 0;
   private int height = 0;
   private int[] colors = null;
   private float[][] colorsRgb = (float[][])null;
   private static final int FORMAT_UNKNOWN = -1;
   private static final int FORMAT_VANILLA = 0;
   private static final int FORMAT_GRID = 1;
   private static final int FORMAT_FIXED = 2;
   public static final String FORMAT_VANILLA_STRING = "vanilla";
   public static final String FORMAT_GRID_STRING = "grid";
   public static final String FORMAT_FIXED_STRING = "fixed";
   public static final String[] FORMAT_STRINGS = new String[]{"vanilla", "grid", "fixed"};
   public static final String KEY_FORMAT = "format";
   public static final String KEY_BLOCKS = "blocks";
   public static final String KEY_SOURCE = "source";
   public static final String KEY_COLOR = "color";
   public static final String KEY_Y_VARIANCE = "yVariance";
   public static final String KEY_Y_OFFSET = "yOffset";

   public CustomColormap(Properties properties, String s, int i, int j, String s1) {
      ConnectedParser connectedparser = new ConnectedParser("Colormap");
      this.name = connectedparser.parseName(s);
      this.basePath = connectedparser.parseBasePath(s);
      this.format = this.parseFormat(properties.getProperty("format", s1));
      this.matchBlocks = connectedparser.parseMatchBlocks(properties.getProperty("blocks"));
      this.source = parseTexture(properties.getProperty("source"), s, this.basePath);
      this.color = ConnectedParser.parseColor(properties.getProperty("color"), -1);
      this.yVariance = connectedparser.parseInt(properties.getProperty("yVariance"), 0);
      this.yOffset = connectedparser.parseInt(properties.getProperty("yOffset"), 0);
      this.width = i;
      this.height = j;
   }

   private int parseFormat(String s) {
      if(s == null) {
         return 0;
      } else {
         s = s.trim();
         if(s.equals("vanilla")) {
            return 0;
         } else if(s.equals("grid")) {
            return 1;
         } else if(s.equals("fixed")) {
            return 2;
         } else {
            warn("Unknown format: " + s);
            return -1;
         }
      }
   }

   public boolean isValid(String s) {
      if(this.format != 0 && this.format != 1) {
         if(this.format != 2) {
            return false;
         }

         if(this.color < 0) {
            this.color = 16777215;
         }
      } else {
         if(this.source == null) {
            warn("Source not defined: " + s);
            return false;
         }

         this.readColors();
         if(this.colors == null) {
            return false;
         }

         if(this.color < 0) {
            if(this.format == 0) {
               this.color = this.getColor(127, 127);
            }

            if(this.format == 1) {
               this.color = this.getColorGrid(BiomeGenBase.plains, new BlockPos(0, 64, 0));
            }
         }
      }

      return true;
   }

   public boolean isValidMatchBlocks(String s) {
      if(this.matchBlocks == null) {
         this.matchBlocks = this.detectMatchBlocks();
         if(this.matchBlocks == null) {
            warn("Match blocks not defined: " + s);
            return false;
         }
      }

      return true;
   }

   private MatchBlock[] detectMatchBlocks() {
      Block block = Block.getBlockFromName(this.name);
      if(block != null) {
         return new MatchBlock[]{new MatchBlock(Block.getIdFromBlock(block))};
      } else {
         Pattern pattern = Pattern.compile("^block([0-9]+).*$");
         Matcher matcher = pattern.matcher(this.name);
         if(matcher.matches()) {
            String s = matcher.group(1);
            int i = Config.parseInt(s, -1);
            if(i >= 0) {
               return new MatchBlock[]{new MatchBlock(i)};
            }
         }

         ConnectedParser connectedparser = new ConnectedParser("Colormap");
         MatchBlock[] amatchblock = connectedparser.parseMatchBlock(this.name);
         return amatchblock != null?amatchblock:null;
      }
   }

   private void readColors() {
      try {
         this.colors = null;
         if(this.source == null) {
            return;
         }

         String s = this.source + ".png";
         ResourceLocation resourcelocation = new ResourceLocation(s);
         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            return;
         }

         BufferedImage bufferedimage = TextureUtil.readBufferedImage(inputstream);
         if(bufferedimage == null) {
            return;
         }

         int i = bufferedimage.getWidth();
         int j = bufferedimage.getHeight();
         boolean flag = this.width < 0 || this.width == i;
         boolean flag1 = this.height < 0 || this.height == j;
         if(!flag || !flag1) {
            dbg("Non-standard palette size: " + i + "x" + j + ", should be: " + this.width + "x" + this.height + ", path: " + s);
         }

         this.width = i;
         this.height = j;
         if(this.width <= 0 || this.height <= 0) {
            warn("Invalid palette size: " + i + "x" + j + ", path: " + s);
            return;
         }

         this.colors = new int[i * j];
         bufferedimage.getRGB(0, 0, i, j, this.colors, 0, i);
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }

   }

   private static void dbg(String s) {
      Config.dbg("CustomColors: " + s);
   }

   private static void warn(String s) {
      Config.warn("CustomColors: " + s);
   }

   private static String parseTexture(String s, String s1, String s2) {
      if(s != null) {
         s = s.trim();
         String s4 = ".png";
         if(s.endsWith(s4)) {
            s = s.substring(0, s.length() - s4.length());
         }

         s = fixTextureName(s, s2);
         return s;
      } else {
         String s3 = s1;
         int i = s1.lastIndexOf(47);
         if(i >= 0) {
            s3 = s1.substring(i + 1);
         }

         int j = s3.lastIndexOf(46);
         if(j >= 0) {
            s3 = s3.substring(0, j);
         }

         s3 = fixTextureName(s3, s2);
         return s3;
      }
   }

   private static String fixTextureName(String s, String s1) {
      s = TextureUtils.fixResourcePath(s, s1);
      if(!s.startsWith(s1) && !s.startsWith("textures/") && !s.startsWith("mcpatcher/")) {
         s = s1 + "/" + s;
      }

      if(s.endsWith(".png")) {
         s = s.substring(0, s.length() - 4);
      }

      String s2 = "textures/blocks/";
      if(s.startsWith(s2)) {
         s = s.substring(s2.length());
      }

      if(s.startsWith("/")) {
         s = s.substring(1);
      }

      return s;
   }

   public boolean matchesBlock(BlockStateBase blockstatebase) {
      return Matches.block(blockstatebase, this.matchBlocks);
   }

   public int getColorRandom() {
      if(this.format == 2) {
         return this.color;
      } else {
         int i = CustomColors.random.nextInt(this.colors.length);
         return this.colors[i];
      }
   }

   public int getColor(int i) {
      i = Config.limit(i, 0, this.colors.length - 1);
      return this.colors[i] & 16777215;
   }

   public int getColor(int i, int j) {
      i = Config.limit(i, 0, this.width - 1);
      j = Config.limit(j, 0, this.height - 1);
      return this.colors[j * this.width + i] & 16777215;
   }

   public float[][] getColorsRgb() {
      if(this.colorsRgb == null) {
         this.colorsRgb = toRgb(this.colors);
      }

      return this.colorsRgb;
   }

   public int getColor(IBlockAccess iblockaccess, BlockPos blockpos) {
      BiomeGenBase biomegenbase = CustomColors.getColorBiome(iblockaccess, blockpos);
      return this.getColor(biomegenbase, blockpos);
   }

   public boolean isColorConstant() {
      return this.format == 2;
   }

   public int getColor(BiomeGenBase biomegenbase, BlockPos blockpos) {
      return this.format == 0?this.getColorVanilla(biomegenbase, blockpos):(this.format == 1?this.getColorGrid(biomegenbase, blockpos):this.color);
   }

   public int getColorSmooth(IBlockAccess iblockaccess, double d0, double d1, double d2, int i) {
      if(this.format == 2) {
         return this.color;
      } else {
         int j = MathHelper.floor_double(d0);
         int k = MathHelper.floor_double(d1);
         int l = MathHelper.floor_double(d2);
         int i1 = 0;
         int j1 = 0;
         int k1 = 0;
         int l1 = 0;
         BlockPosM blockposm = new BlockPosM(0, 0, 0);

         for(int i2 = j - i; i2 <= j + i; ++i2) {
            for(int j2 = l - i; j2 <= l + i; ++j2) {
               blockposm.setXyz(i2, k, j2);
               int k2 = this.getColor((IBlockAccess)iblockaccess, blockposm);
               i1 += k2 >> 16 & 255;
               j1 += k2 >> 8 & 255;
               k1 += k2 & 255;
               ++l1;
            }
         }

         int l2 = i1 / l1;
         int i3 = j1 / l1;
         int j3 = k1 / l1;
         return l2 << 16 | i3 << 8 | j3;
      }
   }

   private int getColorVanilla(BiomeGenBase biomegenbase, BlockPos blockpos) {
      double d0 = (double)MathHelper.clamp_float(biomegenbase.getFloatTemperature(blockpos), 0.0F, 1.0F);
      double d1 = (double)MathHelper.clamp_float(biomegenbase.getFloatRainfall(), 0.0F, 1.0F);
      d1 = d1 * d0;
      int i = (int)((1.0D - d0) * (double)(this.width - 1));
      int j = (int)((1.0D - d1) * (double)(this.height - 1));
      return this.getColor(i, j);
   }

   private int getColorGrid(BiomeGenBase biomegenbase, BlockPos blockpos) {
      int i = biomegenbase.biomeID;
      int j = blockpos.getY() - this.yOffset;
      if(this.yVariance > 0) {
         int k = blockpos.getX() << 16 + blockpos.getZ();
         int l = Config.intHash(k);
         int i1 = this.yVariance * 2 + 1;
         int j1 = (l & 255) % i1 - this.yVariance;
         j += j1;
      }

      return this.getColor(i, j);
   }

   public int getLength() {
      return this.format == 2?1:this.colors.length;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   private static float[][] toRgb(int[] aint) {
      float[][] afloat = new float[aint.length][3];

      for(int i = 0; i < aint.length; ++i) {
         int j = aint[i];
         float f = (float)(j >> 16 & 255) / 255.0F;
         float f1 = (float)(j >> 8 & 255) / 255.0F;
         float f2 = (float)(j & 255) / 255.0F;
         float[] afloat1 = afloat[i];
         afloat1[0] = f;
         afloat1[1] = f1;
         afloat1[2] = f2;
      }

      return afloat;
   }

   public void addMatchBlock(MatchBlock matchblock) {
      if(this.matchBlocks == null) {
         this.matchBlocks = new MatchBlock[0];
      }

      this.matchBlocks = (MatchBlock[])((MatchBlock[])Config.addObjectToArray(this.matchBlocks, matchblock));
   }

   public void addMatchBlock(int i, int j) {
      MatchBlock matchblock = this.getMatchBlock(i);
      if(matchblock != null) {
         if(j >= 0) {
            matchblock.addMetadata(j);
         }

      } else {
         this.addMatchBlock(new MatchBlock(i, j));
      }
   }

   private MatchBlock getMatchBlock(int i) {
      if(this.matchBlocks == null) {
         return null;
      } else {
         for(int j = 0; j < this.matchBlocks.length; ++j) {
            MatchBlock matchblock = this.matchBlocks[j];
            if(matchblock.getBlockId() == i) {
               return matchblock;
            }
         }

         return null;
      }
   }

   public int[] getMatchBlockIds() {
      if(this.matchBlocks == null) {
         return null;
      } else {
         HashSet hashset = new HashSet();

         for(int i = 0; i < this.matchBlocks.length; ++i) {
            MatchBlock matchblock = this.matchBlocks[i];
            if(matchblock.getBlockId() >= 0) {
               hashset.add(Integer.valueOf(matchblock.getBlockId()));
            }
         }

         Integer[] ainteger = (Integer[])((Integer[])hashset.toArray(new Integer[hashset.size()]));
         int[] aint = new int[ainteger.length];

         for(int j = 0; j < ainteger.length; ++j) {
            aint[j] = ainteger[j].intValue();
         }

         return aint;
      }
   }

   public String toString() {
      return "" + this.basePath + "/" + this.name + ", blocks: " + Config.arrayToString((Object[])this.matchBlocks) + ", source: " + this.source;
   }
}
