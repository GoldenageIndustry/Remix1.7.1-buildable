package optifine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Properties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.MatchBlock;
import optifine.Matches;
import optifine.MathUtils;
import optifine.RangeInt;
import optifine.RangeListInt;
import optifine.TextureUtils;

public class ConnectedProperties {
   public String name = null;
   public String basePath = null;
   public MatchBlock[] matchBlocks = null;
   public int[] metadatas = null;
   public String[] matchTiles = null;
   public int method = 0;
   public String[] tiles = null;
   public int connect = 0;
   public int faces = 63;
   public BiomeGenBase[] biomes = null;
   public RangeListInt heights = null;
   public int renderPass = 0;
   public boolean innerSeams = false;
   public int width = 0;
   public int height = 0;
   public int[] weights = null;
   public int symmetry = 1;
   public boolean linked = false;
   public int[] sumWeights = null;
   public int sumAllWeights = 1;
   public TextureAtlasSprite[] matchTileIcons = null;
   public TextureAtlasSprite[] tileIcons = null;
   public static final int METHOD_NONE = 0;
   public static final int METHOD_CTM = 1;
   public static final int METHOD_HORIZONTAL = 2;
   public static final int METHOD_TOP = 3;
   public static final int METHOD_RANDOM = 4;
   public static final int METHOD_REPEAT = 5;
   public static final int METHOD_VERTICAL = 6;
   public static final int METHOD_FIXED = 7;
   public static final int METHOD_HORIZONTAL_VERTICAL = 8;
   public static final int METHOD_VERTICAL_HORIZONTAL = 9;
   public static final int CONNECT_NONE = 0;
   public static final int CONNECT_BLOCK = 1;
   public static final int CONNECT_TILE = 2;
   public static final int CONNECT_MATERIAL = 3;
   public static final int CONNECT_UNKNOWN = 128;
   public static final int FACE_BOTTOM = 1;
   public static final int FACE_TOP = 2;
   public static final int FACE_NORTH = 4;
   public static final int FACE_SOUTH = 8;
   public static final int FACE_WEST = 16;
   public static final int FACE_EAST = 32;
   public static final int FACE_SIDES = 60;
   public static final int FACE_ALL = 63;
   public static final int FACE_UNKNOWN = 128;
   public static final int SYMMETRY_NONE = 1;
   public static final int SYMMETRY_OPPOSITE = 2;
   public static final int SYMMETRY_ALL = 6;
   public static final int SYMMETRY_UNKNOWN = 128;

   public ConnectedProperties(Properties properties, String s) {
      ConnectedParser connectedparser = new ConnectedParser("ConnectedTextures");
      this.name = connectedparser.parseName(s);
      this.basePath = connectedparser.parseBasePath(s);
      this.matchBlocks = connectedparser.parseMatchBlocks(properties.getProperty("matchBlocks"));
      this.metadatas = connectedparser.parseIntList(properties.getProperty("metadata"));
      this.matchTiles = this.parseMatchTiles(properties.getProperty("matchTiles"));
      this.method = parseMethod(properties.getProperty("method"));
      this.tiles = this.parseTileNames(properties.getProperty("tiles"));
      this.connect = parseConnect(properties.getProperty("connect"));
      this.faces = parseFaces(properties.getProperty("faces"));
      this.biomes = connectedparser.parseBiomes(properties.getProperty("biomes"));
      this.heights = connectedparser.parseRangeListInt(properties.getProperty("heights"));
      if(this.heights == null) {
         int i = connectedparser.parseInt(properties.getProperty("minHeight"), -1);
         int j = connectedparser.parseInt(properties.getProperty("maxHeight"), 1024);
         if(i != -1 || j != 1024) {
            this.heights = new RangeListInt(new RangeInt(i, j));
         }
      }

      this.renderPass = connectedparser.parseInt(properties.getProperty("renderPass"));
      this.innerSeams = connectedparser.parseBoolean(properties.getProperty("innerSeams"));
      this.width = connectedparser.parseInt(properties.getProperty("width"));
      this.height = connectedparser.parseInt(properties.getProperty("height"));
      this.weights = connectedparser.parseIntList(properties.getProperty("weights"));
      this.symmetry = parseSymmetry(properties.getProperty("symmetry"));
      this.linked = connectedparser.parseBoolean(properties.getProperty("linked"));
   }

   private String[] parseMatchTiles(String s) {
      if(s == null) {
         return null;
      } else {
         String[] astring = Config.tokenize(s, " ");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s1.endsWith(".png")) {
               s1 = s1.substring(0, s1.length() - 4);
            }

            s1 = TextureUtils.fixResourcePath(s1, this.basePath);
            astring[i] = s1;
         }

         return astring;
      }
   }

   private static String parseName(String s) {
      String s1 = s;
      int i = s.lastIndexOf(47);
      if(i >= 0) {
         s1 = s.substring(i + 1);
      }

      int j = s1.lastIndexOf(46);
      if(j >= 0) {
         s1 = s1.substring(0, j);
      }

      return s1;
   }

   private static String parseBasePath(String s) {
      int i = s.lastIndexOf(47);
      return i < 0?"":s.substring(0, i);
   }

   private String[] parseTileNames(String s) {
      if(s == null) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();
         String[] astring = Config.tokenize(s, " ,");

         label32:
         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s1.contains("-")) {
               String[] astring1 = Config.tokenize(s1, "-");
               if(astring1.length == 2) {
                  int j = Config.parseInt(astring1[0], -1);
                  int k = Config.parseInt(astring1[1], -1);
                  if(j >= 0 && k >= 0) {
                     if(j > k) {
                        Config.warn("Invalid interval: " + s1 + ", when parsing: " + s);
                        continue;
                     }

                     int l = j;

                     while(true) {
                        if(l > k) {
                           continue label32;
                        }

                        arraylist.add(String.valueOf(l));
                        ++l;
                     }
                  }
               }
            }

            arraylist.add(s1);
         }

         String[] astring2 = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));

         for(int i1 = 0; i1 < astring2.length; ++i1) {
            String s2 = astring2[i1];
            s2 = TextureUtils.fixResourcePath(s2, this.basePath);
            if(!s2.startsWith(this.basePath) && !s2.startsWith("textures/") && !s2.startsWith("mcpatcher/")) {
               s2 = this.basePath + "/" + s2;
            }

            if(s2.endsWith(".png")) {
               s2 = s2.substring(0, s2.length() - 4);
            }

            String s3 = "textures/blocks/";
            if(s2.startsWith(s3)) {
               s2 = s2.substring(s3.length());
            }

            if(s2.startsWith("/")) {
               s2 = s2.substring(1);
            }

            astring2[i1] = s2;
         }

         return astring2;
      }
   }

   private static int parseSymmetry(String s) {
      if(s == null) {
         return 1;
      } else {
         s = s.trim();
         if(s.equals("opposite")) {
            return 2;
         } else if(s.equals("all")) {
            return 6;
         } else {
            Config.warn("Unknown symmetry: " + s);
            return 1;
         }
      }
   }

   private static int parseFaces(String s) {
      if(s == null) {
         return 63;
      } else {
         String[] astring = Config.tokenize(s, " ,");
         int i = 0;

         for(int j = 0; j < astring.length; ++j) {
            String s1 = astring[j];
            int k = parseFace(s1);
            i |= k;
         }

         return i;
      }
   }

   private static int parseFace(String s) {
      s = s.toLowerCase();
      if(!s.equals("bottom") && !s.equals("down")) {
         if(!s.equals("top") && !s.equals("up")) {
            if(s.equals("north")) {
               return 4;
            } else if(s.equals("south")) {
               return 8;
            } else if(s.equals("east")) {
               return 32;
            } else if(s.equals("west")) {
               return 16;
            } else if(s.equals("sides")) {
               return 60;
            } else if(s.equals("all")) {
               return 63;
            } else {
               Config.warn("Unknown face: " + s);
               return 128;
            }
         } else {
            return 2;
         }
      } else {
         return 1;
      }
   }

   private static int parseConnect(String s) {
      if(s == null) {
         return 0;
      } else {
         s = s.trim();
         if(s.equals("block")) {
            return 1;
         } else if(s.equals("tile")) {
            return 2;
         } else if(s.equals("material")) {
            return 3;
         } else {
            Config.warn("Unknown connect: " + s);
            return 128;
         }
      }
   }

   public static IProperty getProperty(String s, Collection collection) {
      for(IProperty iproperty : (Iterable<IProperty>)(Iterable<?>)collection) {
         if(s.equals(iproperty.getName())) {
            return iproperty;
         }
      }

      return null;
   }

   private static int parseMethod(String s) {
      if(s == null) {
         return 1;
      } else {
         s = s.trim();
         if(!s.equals("ctm") && !s.equals("glass")) {
            if(!s.equals("horizontal") && !s.equals("bookshelf")) {
               if(s.equals("vertical")) {
                  return 6;
               } else if(s.equals("top")) {
                  return 3;
               } else if(s.equals("random")) {
                  return 4;
               } else if(s.equals("repeat")) {
                  return 5;
               } else if(s.equals("fixed")) {
                  return 7;
               } else if(!s.equals("horizontal+vertical") && !s.equals("h+v")) {
                  if(!s.equals("vertical+horizontal") && !s.equals("v+h")) {
                     Config.warn("Unknown method: " + s);
                     return 0;
                  } else {
                     return 9;
                  }
               } else {
                  return 8;
               }
            } else {
               return 2;
            }
         } else {
            return 1;
         }
      }
   }

   public boolean isValid(String s) {
      if(this.name != null && this.name.length() > 0) {
         if(this.basePath == null) {
            Config.warn("No base path found: " + s);
            return false;
         } else {
            if(this.matchBlocks == null) {
               this.matchBlocks = this.detectMatchBlocks();
            }

            if(this.matchTiles == null && this.matchBlocks == null) {
               this.matchTiles = this.detectMatchTiles();
            }

            if(this.matchBlocks == null && this.matchTiles == null) {
               Config.warn("No matchBlocks or matchTiles specified: " + s);
               return false;
            } else if(this.method == 0) {
               Config.warn("No method: " + s);
               return false;
            } else if(this.tiles != null && this.tiles.length > 0) {
               if(this.connect == 0) {
                  this.connect = this.detectConnect();
               }

               if(this.connect == 128) {
                  Config.warn("Invalid connect in: " + s);
                  return false;
               } else if(this.renderPass > 0) {
                  Config.warn("Render pass not supported: " + this.renderPass);
                  return false;
               } else if((this.faces & 128) != 0) {
                  Config.warn("Invalid faces in: " + s);
                  return false;
               } else if((this.symmetry & 128) != 0) {
                  Config.warn("Invalid symmetry in: " + s);
                  return false;
               } else {
                  switch(this.method) {
                  case 1:
                     return this.isValidCtm(s);
                  case 2:
                     return this.isValidHorizontal(s);
                  case 3:
                     return this.isValidTop(s);
                  case 4:
                     return this.isValidRandom(s);
                  case 5:
                     return this.isValidRepeat(s);
                  case 6:
                     return this.isValidVertical(s);
                  case 7:
                     return this.isValidFixed(s);
                  case 8:
                     return this.isValidHorizontalVertical(s);
                  case 9:
                     return this.isValidVerticalHorizontal(s);
                  default:
                     Config.warn("Unknown method: " + s);
                     return false;
                  }
               }
            } else {
               Config.warn("No tiles specified: " + s);
               return false;
            }
         }
      } else {
         Config.warn("No name found: " + s);
         return false;
      }
   }

   private int detectConnect() {
      return this.matchBlocks != null?1:(this.matchTiles != null?2:128);
   }

   private MatchBlock[] detectMatchBlocks() {
      int[] aint = this.detectMatchBlockIds();
      if(aint == null) {
         return null;
      } else {
         MatchBlock[] amatchblock = new MatchBlock[aint.length];

         for(int i = 0; i < amatchblock.length; ++i) {
            amatchblock[i] = new MatchBlock(aint[i]);
         }

         return amatchblock;
      }
   }

   private int[] detectMatchBlockIds() {
      if(!this.name.startsWith("block")) {
         return null;
      } else {
         int i = "block".length();

         int j;
         for(j = i; j < this.name.length(); ++j) {
            char c0 = this.name.charAt(j);
            if(c0 < 48 || c0 > 57) {
               break;
            }
         }

         if(j == i) {
            return null;
         } else {
            String s = this.name.substring(i, j);
            int k = Config.parseInt(s, -1);
            return k < 0?null:new int[]{k};
         }
      }
   }

   private String[] detectMatchTiles() {
      TextureAtlasSprite textureatlassprite = getIcon(this.name);
      return textureatlassprite == null?null:new String[]{this.name};
   }

   private static TextureAtlasSprite getIcon(String s) {
      TextureMap texturemap = Minecraft.getMinecraft().getTextureMapBlocks();
      TextureAtlasSprite textureatlassprite = texturemap.getSpriteSafe(s);
      if(textureatlassprite != null) {
         return textureatlassprite;
      } else {
         textureatlassprite = texturemap.getSpriteSafe("blocks/" + s);
         return textureatlassprite;
      }
   }

   private boolean isValidCtm(String s) {
      if(this.tiles == null) {
         this.tiles = this.parseTileNames("0-11 16-27 32-43 48-58");
      }

      if(this.tiles.length < 47) {
         Config.warn("Invalid tiles, must be at least 47: " + s);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidHorizontal(String s) {
      if(this.tiles == null) {
         this.tiles = this.parseTileNames("12-15");
      }

      if(this.tiles.length != 4) {
         Config.warn("Invalid tiles, must be exactly 4: " + s);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidVertical(String s) {
      if(this.tiles == null) {
         Config.warn("No tiles defined for vertical: " + s);
         return false;
      } else if(this.tiles.length != 4) {
         Config.warn("Invalid tiles, must be exactly 4: " + s);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidHorizontalVertical(String s) {
      if(this.tiles == null) {
         Config.warn("No tiles defined for horizontal+vertical: " + s);
         return false;
      } else if(this.tiles.length != 7) {
         Config.warn("Invalid tiles, must be exactly 7: " + s);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidVerticalHorizontal(String s) {
      if(this.tiles == null) {
         Config.warn("No tiles defined for vertical+horizontal: " + s);
         return false;
      } else if(this.tiles.length != 7) {
         Config.warn("Invalid tiles, must be exactly 7: " + s);
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidRandom(String s) {
      if(this.tiles != null && this.tiles.length > 0) {
         if(this.weights != null) {
            if(this.weights.length > this.tiles.length) {
               Config.warn("More weights defined than tiles, trimming weights: " + s);
               int[] aint = new int[this.tiles.length];
               System.arraycopy(this.weights, 0, aint, 0, aint.length);
               this.weights = aint;
            }

            if(this.weights.length < this.tiles.length) {
               Config.warn("Less weights defined than tiles, expanding weights: " + s);
               int[] aint1 = new int[this.tiles.length];
               System.arraycopy(this.weights, 0, aint1, 0, this.weights.length);
               int i = MathUtils.getAverage(this.weights);

               for(int j = this.weights.length; j < aint1.length; ++j) {
                  aint1[j] = i;
               }

               this.weights = aint1;
            }

            this.sumWeights = new int[this.weights.length];
            int k = 0;

            for(int l = 0; l < this.weights.length; ++l) {
               k += this.weights[l];
               this.sumWeights[l] = k;
            }

            this.sumAllWeights = k;
            if(this.sumAllWeights <= 0) {
               Config.warn("Invalid sum of all weights: " + k);
               this.sumAllWeights = 1;
            }
         }

         return true;
      } else {
         Config.warn("Tiles not defined: " + s);
         return false;
      }
   }

   private boolean isValidRepeat(String s) {
      if(this.tiles == null) {
         Config.warn("Tiles not defined: " + s);
         return false;
      } else if(this.width > 0 && this.width <= 16) {
         if(this.height > 0 && this.height <= 16) {
            if(this.tiles.length != this.width * this.height) {
               Config.warn("Number of tiles does not equal width x height: " + s);
               return false;
            } else {
               return true;
            }
         } else {
            Config.warn("Invalid height: " + s);
            return false;
         }
      } else {
         Config.warn("Invalid width: " + s);
         return false;
      }
   }

   private boolean isValidFixed(String s) {
      if(this.tiles == null) {
         Config.warn("Tiles not defined: " + s);
         return false;
      } else if(this.tiles.length != 1) {
         Config.warn("Number of tiles should be 1 for method: fixed.");
         return false;
      } else {
         return true;
      }
   }

   private boolean isValidTop(String s) {
      if(this.tiles == null) {
         this.tiles = this.parseTileNames("66");
      }

      if(this.tiles.length != 1) {
         Config.warn("Invalid tiles, must be exactly 1: " + s);
         return false;
      } else {
         return true;
      }
   }

   public void updateIcons(TextureMap texturemap) {
      if(this.matchTiles != null) {
         this.matchTileIcons = registerIcons(this.matchTiles, texturemap);
      }

      if(this.tiles != null) {
         this.tileIcons = registerIcons(this.tiles, texturemap);
      }

   }

   private static TextureAtlasSprite[] registerIcons(String[] astring, TextureMap texturemap) {
      if(astring == null) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < astring.length; ++i) {
            String s = astring[i];
            ResourceLocation resourcelocation = new ResourceLocation(s);
            String s1 = resourcelocation.getResourceDomain();
            String s2 = resourcelocation.getResourcePath();
            if(!s2.contains("/")) {
               s2 = "textures/blocks/" + s2;
            }

            String s3 = s2 + ".png";
            ResourceLocation resourcelocation1 = new ResourceLocation(s1, s3);
            boolean flag = Config.hasResource(resourcelocation1);
            if(!flag) {
               Config.warn("File not found: " + s3);
            }

            String s4 = "textures/";
            String s5 = s2;
            if(s2.startsWith(s4)) {
               s5 = s2.substring(s4.length());
            }

            ResourceLocation resourcelocation2 = new ResourceLocation(s1, s5);
            TextureAtlasSprite textureatlassprite = texturemap.registerSprite(resourcelocation2);
            arraylist.add(textureatlassprite);
         }

         TextureAtlasSprite[] atextureatlassprite = (TextureAtlasSprite[])((TextureAtlasSprite[])arraylist.toArray(new TextureAtlasSprite[arraylist.size()]));
         return atextureatlassprite;
      }
   }

   public boolean matchesBlockId(int i) {
      return Matches.blockId(i, this.matchBlocks);
   }

   public boolean matchesBlock(int i, int j) {
      return !Matches.block(i, j, this.matchBlocks)?false:Matches.metadata(j, this.metadatas);
   }

   public boolean matchesIcon(TextureAtlasSprite textureatlassprite) {
      return Matches.sprite(textureatlassprite, this.matchTileIcons);
   }

   public String toString() {
      return "CTM name: " + this.name + ", basePath: " + this.basePath + ", matchBlocks: " + Config.arrayToString((Object[])this.matchBlocks) + ", matchTiles: " + Config.arrayToString((Object[])this.matchTiles);
   }

   public boolean matchesBiome(BiomeGenBase biomegenbase) {
      return Matches.biome(biomegenbase, this.biomes);
   }

   public int getMetadataMax() {
      int i = -1;
      i = this.getMax(this.metadatas, i);
      if(this.matchBlocks != null) {
         for(int j = 0; j < this.matchBlocks.length; ++j) {
            MatchBlock matchblock = this.matchBlocks[j];
            i = this.getMax(matchblock.getMetadatas(), i);
         }
      }

      return i;
   }

   private int getMax(int[] aint, int i) {
      if(aint == null) {
         return i;
      } else {
         for(int j = 0; j < aint.length; ++j) {
            int k = aint[j];
            if(k > i) {
               i = k;
            }
         }

         return i;
      }
   }
}
