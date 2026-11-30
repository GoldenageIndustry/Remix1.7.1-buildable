package optifine;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.Config;
import optifine.ConnectedProperties;
import optifine.MatchBlock;
import optifine.NbtTagValue;
import optifine.RangeInt;
import optifine.RangeListInt;
import optifine.VillagerProfession;

public class ConnectedParser {
   private String context = null;
   public static final VillagerProfession[] PROFESSIONS_INVALID = new VillagerProfession[0];

   public ConnectedParser(String s) {
      this.context = s;
   }

   public String parseName(String s) {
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

   public String parseBasePath(String s) {
      int i = s.lastIndexOf(47);
      return i < 0?"":s.substring(0, i);
   }

   public MatchBlock[] parseMatchBlocks(String s) {
      if(s == null) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();
         String[] astring = Config.tokenize(s, " ");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            MatchBlock[] amatchblock = this.parseMatchBlock(s1);
            if(amatchblock != null) {
               arraylist.addAll(Arrays.asList(amatchblock));
            }
         }

         MatchBlock[] amatchblock1 = (MatchBlock[])((MatchBlock[])arraylist.toArray(new MatchBlock[arraylist.size()]));
         return amatchblock1;
      }
   }

   public IBlockState parseBlockState(String s, IBlockState iblockstate) {
      MatchBlock[] amatchblock = this.parseMatchBlock(s);
      if(amatchblock == null) {
         return iblockstate;
      } else if(amatchblock.length != 1) {
         return iblockstate;
      } else {
         MatchBlock matchblock = amatchblock[0];
         int i = matchblock.getBlockId();
         Block block = Block.getBlockById(i);
         return block.getDefaultState();
      }
   }

   public MatchBlock[] parseMatchBlock(String s) {
      if(s == null) {
         return null;
      } else {
         s = s.trim();
         if(s.length() <= 0) {
            return null;
         } else {
            String[] astring = Config.tokenize(s, ":");
            String s1 = "minecraft";
            byte b0 = 0;
            if(astring.length > 1 && this.isFullBlockName(astring)) {
               s1 = astring[0];
               b0 = 1;
            } else {
               s1 = "minecraft";
               b0 = 0;
            }

            String s2 = astring[b0];
            String[] astring1 = (String[])Arrays.copyOfRange(astring, b0 + 1, astring.length);
            Block[] ablock = this.parseBlockPart(s1, s2);
            if(ablock == null) {
               return null;
            } else {
               MatchBlock[] amatchblock = new MatchBlock[ablock.length];

               for(int i = 0; i < ablock.length; ++i) {
                  Block block = ablock[i];
                  int j = Block.getIdFromBlock(block);
                  int[] aint = null;
                  if(astring1.length > 0) {
                     aint = this.parseBlockMetadatas(block, astring1);
                     if(aint == null) {
                        return null;
                     }
                  }

                  MatchBlock matchblock = new MatchBlock(j, aint);
                  amatchblock[i] = matchblock;
               }

               return amatchblock;
            }
         }
      }
   }

   public boolean isFullBlockName(String[] astring) {
      if(astring.length < 2) {
         return false;
      } else {
         String s = astring[1];
         return s.length() < 1?false:(this.startsWithDigit(s)?false:!s.contains("="));
      }
   }

   public boolean startsWithDigit(String s) {
      if(s == null) {
         return false;
      } else if(s.length() < 1) {
         return false;
      } else {
         char c0 = s.charAt(0);
         return Character.isDigit(c0);
      }
   }

   public Block[] parseBlockPart(String s, String s1) {
      if(this.startsWithDigit(s1)) {
         int[] aint = this.parseIntList(s1);
         if(aint == null) {
            return null;
         } else {
            Block[] ablock1 = new Block[aint.length];

            for(int j = 0; j < aint.length; ++j) {
               int i = aint[j];
               Block block1 = Block.getBlockById(i);
               if(block1 == null) {
                  this.warn("Block not found for id: " + i);
                  return null;
               }

               ablock1[j] = block1;
            }

            return ablock1;
         }
      } else {
         String s2 = s + ":" + s1;
         Block block = Block.getBlockFromName(s2);
         if(block == null) {
            this.warn("Block not found for name: " + s2);
            return null;
         } else {
            Block[] ablock = new Block[]{block};
            return ablock;
         }
      }
   }

   public int[] parseBlockMetadatas(Block block, String[] astring) {
      if(astring.length <= 0) {
         return null;
      } else {
         String s = astring[0];
         if(this.startsWithDigit(s)) {
            int[] aint = this.parseIntList(s);
            return aint;
         } else {
            IBlockState iblockstate = block.getDefaultState();
            Collection collection = iblockstate.getPropertyNames();
            HashMap hashmap = new HashMap();

            for(int i = 0; i < astring.length; ++i) {
               String s1 = astring[i];
               if(s1.length() > 0) {
                  String[] astring1 = Config.tokenize(s1, "=");
                  if(astring1.length != 2) {
                     this.warn("Invalid block property: " + s1);
                     return null;
                  }

                  String s2 = astring1[0];
                  String s3 = astring1[1];
                  IProperty iproperty = ConnectedProperties.getProperty(s2, collection);
                  if(iproperty == null) {
                     this.warn("Property not found: " + s2 + ", block: " + block);
                     return null;
                  }

                  Object object = (List)hashmap.get(s2);
                  if(object == null) {
                     object = new ArrayList();
                     hashmap.put(iproperty, object);
                  }

                  String[] astring2 = Config.tokenize(s3, ",");

                  for(int j = 0; j < astring2.length; ++j) {
                     String s4 = astring2[j];
                     Comparable comparable = parsePropertyValue(iproperty, s4);
                     if(comparable == null) {
                        this.warn("Property value not found: " + s4 + ", property: " + s2 + ", block: " + block);
                        return null;
                     }

                     ((List)object).add(comparable);
                  }
               }
            }

            if(hashmap.isEmpty()) {
               return null;
            } else {
               ArrayList arraylist = new ArrayList();

               for(int k = 0; k < 16; ++k) {
                  int l = k;

                  try {
                     IBlockState iblockstate1 = this.getStateFromMeta(block, l);
                     if(this.matchState(iblockstate1, hashmap)) {
                        arraylist.add(Integer.valueOf(l));
                     }
                  } catch (IllegalArgumentException var18) {
                     ;
                  }
               }

               if(arraylist.size() == 16) {
                  return null;
               } else {
                  int[] aint1 = new int[arraylist.size()];

                  for(int i1 = 0; i1 < aint1.length; ++i1) {
                     aint1[i1] = ((Integer)arraylist.get(i1)).intValue();
                  }

                  return aint1;
               }
            }
         }
      }
   }

   private IBlockState getStateFromMeta(Block block, int i) {
      try {
         IBlockState iblockstate = block.getStateFromMeta(i);
         if(block == Blocks.double_plant && i > 7) {
            IBlockState iblockstate1 = block.getStateFromMeta(i & 7);
            iblockstate = iblockstate.withProperty(BlockDoublePlant.VARIANT, iblockstate1.getValue(BlockDoublePlant.VARIANT));
         }

         return iblockstate;
      } catch (IllegalArgumentException var5) {
         return block.getDefaultState();
      }
   }

   public static Comparable parsePropertyValue(IProperty iproperty, String s) {
      Class oclass = iproperty.getValueClass();
      Comparable comparable = parseValue(s, oclass);
      if(comparable == null) {
         Collection collection = iproperty.getAllowedValues();
         comparable = getPropertyValue(s, collection);
      }

      return comparable;
   }

   public static Comparable getPropertyValue(String s, Collection collection) {
      for(Comparable comparable : (Iterable<Comparable>)(Iterable<?>)collection) {
         if(getValueName(comparable).equals(s)) {
            return comparable;
         }
      }

      return null;
   }

   private static Object getValueName(Comparable comparable) {
      if(comparable instanceof IStringSerializable) {
         IStringSerializable istringserializable = (IStringSerializable)comparable;
         return istringserializable.getName();
      } else {
         return comparable.toString();
      }
   }

   public static Comparable parseValue(String s, Class oclass) {
      return (Comparable)(oclass == String.class?s:(oclass == Boolean.class?Boolean.valueOf(s):(oclass == Float.class?Float.valueOf(s):(oclass == Double.class?Double.valueOf(s):(oclass == Integer.class?Integer.valueOf(s):(oclass == Long.class?Long.valueOf(s):null))))));
   }

   public boolean matchState(IBlockState iblockstate, Map<IProperty, List<Comparable>> map) {
      for(IProperty iproperty : map.keySet()) {
         List list = (List)map.get(iproperty);
         Comparable comparable = iblockstate.getValue(iproperty);
         if(comparable == null) {
            return false;
         }

         if(!list.contains(comparable)) {
            return false;
         }
      }

      return true;
   }

   public BiomeGenBase[] parseBiomes(String s) {
      if(s == null) {
         return null;
      } else {
         s = s.trim();
         boolean flag = false;
         if(s.startsWith("!")) {
            flag = true;
            s = s.substring(1);
         }

         String[] astring = Config.tokenize(s, " ");
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            BiomeGenBase biomegenbase = this.findBiome(s1);
            if(biomegenbase == null) {
               this.warn("Biome not found: " + s1);
            } else {
               arraylist.add(biomegenbase);
            }
         }

         if(flag) {
            ArrayList arraylist1 = new ArrayList(Arrays.asList(BiomeGenBase.getBiomeGenArray()));
            arraylist1.removeAll(arraylist);
            arraylist = arraylist1;
         }

         BiomeGenBase[] abiomegenbase = (BiomeGenBase[])((BiomeGenBase[])arraylist.toArray(new BiomeGenBase[arraylist.size()]));
         return abiomegenbase;
      }
   }

   public BiomeGenBase findBiome(String s) {
      s = s.toLowerCase();
      if(s.equals("nether")) {
         return BiomeGenBase.hell;
      } else {
         BiomeGenBase[] abiomegenbase = BiomeGenBase.getBiomeGenArray();

         for(int i = 0; i < abiomegenbase.length; ++i) {
            BiomeGenBase biomegenbase = abiomegenbase[i];
            if(biomegenbase != null) {
               String s1 = biomegenbase.biomeName.replace(" ", "").toLowerCase();
               if(s1.equals(s)) {
                  return biomegenbase;
               }
            }
         }

         return null;
      }
   }

   public int parseInt(String s) {
      if(s == null) {
         return -1;
      } else {
         s = s.trim();
         int i = Config.parseInt(s, -1);
         if(i < 0) {
            this.warn("Invalid number: " + s);
         }

         return i;
      }
   }

   public int parseInt(String s, int i) {
      if(s == null) {
         return i;
      } else {
         s = s.trim();
         int j = Config.parseInt(s, -1);
         if(j < 0) {
            this.warn("Invalid number: " + s);
            return i;
         } else {
            return j;
         }
      }
   }

   public int[] parseIntList(String s) {
      if(s == null) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();
         String[] astring = Config.tokenize(s, " ,");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s1.contains("-")) {
               String[] astring1 = Config.tokenize(s1, "-");
               if(astring1.length != 2) {
                  this.warn("Invalid interval: " + s1 + ", when parsing: " + s);
               } else {
                  int k = Config.parseInt(astring1[0], -1);
                  int l = Config.parseInt(astring1[1], -1);
                  if(k >= 0 && l >= 0 && k <= l) {
                     for(int i1 = k; i1 <= l; ++i1) {
                        arraylist.add(Integer.valueOf(i1));
                     }
                  } else {
                     this.warn("Invalid interval: " + s1 + ", when parsing: " + s);
                  }
               }
            } else {
               int j = Config.parseInt(s1, -1);
               if(j < 0) {
                  this.warn("Invalid number: " + s1 + ", when parsing: " + s);
               } else {
                  arraylist.add(Integer.valueOf(j));
               }
            }
         }

         int[] aint = new int[arraylist.size()];

         for(int j1 = 0; j1 < aint.length; ++j1) {
            aint[j1] = ((Integer)arraylist.get(j1)).intValue();
         }

         return aint;
      }
   }

   public boolean[] parseFaces(String s, boolean[] aboolean) {
      if(s == null) {
         return aboolean;
      } else {
         EnumSet enumset = EnumSet.allOf(EnumFacing.class);
         String[] astring = Config.tokenize(s, " ,");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s1.equals("sides")) {
               enumset.add(EnumFacing.NORTH);
               enumset.add(EnumFacing.SOUTH);
               enumset.add(EnumFacing.WEST);
               enumset.add(EnumFacing.EAST);
            } else if(s1.equals("all")) {
               enumset.addAll(Arrays.asList(EnumFacing.VALUES));
            } else {
               EnumFacing enumfacing = this.parseFace(s1);
               if(enumfacing != null) {
                  enumset.add(enumfacing);
               }
            }
         }

         boolean[] aboolean1 = new boolean[EnumFacing.VALUES.length];

         for(int j = 0; j < aboolean1.length; ++j) {
            aboolean1[j] = enumset.contains(EnumFacing.VALUES[j]);
         }

         return aboolean1;
      }
   }

   public EnumFacing parseFace(String s) {
      s = s.toLowerCase();
      if(!s.equals("bottom") && !s.equals("down")) {
         if(!s.equals("top") && !s.equals("up")) {
            if(s.equals("north")) {
               return EnumFacing.NORTH;
            } else if(s.equals("south")) {
               return EnumFacing.SOUTH;
            } else if(s.equals("east")) {
               return EnumFacing.EAST;
            } else if(s.equals("west")) {
               return EnumFacing.WEST;
            } else {
               Config.warn("Unknown face: " + s);
               return null;
            }
         } else {
            return EnumFacing.UP;
         }
      } else {
         return EnumFacing.DOWN;
      }
   }

   public void dbg(String s) {
      Config.dbg("" + this.context + ": " + s);
   }

   public void warn(String s) {
      Config.warn("" + this.context + ": " + s);
   }

   public RangeListInt parseRangeListInt(String s) {
      if(s == null) {
         return null;
      } else {
         RangeListInt rangelistint = new RangeListInt();
         String[] astring = Config.tokenize(s, " ,");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            RangeInt rangeint = this.parseRangeInt(s1);
            if(rangeint == null) {
               return null;
            }

            rangelistint.addRange(rangeint);
         }

         return rangelistint;
      }
   }

   private RangeInt parseRangeInt(String s) {
      if(s == null) {
         return null;
      } else if(s.indexOf(45) >= 0) {
         String[] astring = Config.tokenize(s, "-");
         if(astring.length != 2) {
            this.warn("Invalid range: " + s);
            return null;
         } else {
            int j = Config.parseInt(astring[0], -1);
            int k = Config.parseInt(astring[1], -1);
            if(j >= 0 && k >= 0) {
               return new RangeInt(j, k);
            } else {
               this.warn("Invalid range: " + s);
               return null;
            }
         }
      } else {
         int i = Config.parseInt(s, -1);
         if(i < 0) {
            this.warn("Invalid integer: " + s);
            return null;
         } else {
            return new RangeInt(i, i);
         }
      }
   }

   public boolean parseBoolean(String s) {
      if(s == null) {
         return false;
      } else {
         String s1 = s.toLowerCase().trim();
         return s1.equals("true");
      }
   }

   public Boolean parseBooleanObject(String s) {
      if(s == null) {
         return null;
      } else {
         String s1 = s.toLowerCase().trim();
         if(s1.equals("true")) {
            return Boolean.TRUE;
         } else if(s1.equals("false")) {
            return Boolean.FALSE;
         } else {
            this.warn("Invalid boolean: " + s);
            return null;
         }
      }
   }

   public static int parseColor(String s, int i) {
      if(s == null) {
         return i;
      } else {
         s = s.trim();

         try {
            int j = Integer.parseInt(s, 16) & 16777215;
            return j;
         } catch (NumberFormatException var3) {
            return i;
         }
      }
   }

   public static int parseColor4(String s, int i) {
      if(s == null) {
         return i;
      } else {
         s = s.trim();

         try {
            int j = (int)(Long.parseLong(s, 16) & -1L);
            return j;
         } catch (NumberFormatException var3) {
            return i;
         }
      }
   }

   public EnumWorldBlockLayer parseBlockRenderLayer(String s, EnumWorldBlockLayer enumworldblocklayer) {
      if(s == null) {
         return enumworldblocklayer;
      } else {
         s = s.toLowerCase().trim();
         EnumWorldBlockLayer[] aenumworldblocklayer = EnumWorldBlockLayer.values();

         for(int i = 0; i < aenumworldblocklayer.length; ++i) {
            EnumWorldBlockLayer enumworldblocklayer1 = aenumworldblocklayer[i];
            if(s.equals(enumworldblocklayer1.name().toLowerCase())) {
               return enumworldblocklayer1;
            }
         }

         return enumworldblocklayer;
      }
   }

   public Enum parseEnum(String s, Enum[] aenum, String s1) {
      if(s == null) {
         return null;
      } else {
         String s2 = s.toLowerCase().trim();

         for(int i = 0; i < aenum.length; ++i) {
            Enum oenum = aenum[i];
            if(oenum.name().toLowerCase().equals(s2)) {
               return oenum;
            }
         }

         this.warn("Invalid " + s1 + ": " + s);
         return null;
      }
   }

   public Enum[] parseEnums(String s, Enum[] aenum, String s1, Enum[] aenum1) {
      if(s == null) {
         return null;
      } else {
         s = s.toLowerCase().trim();
         String[] astring = Config.tokenize(s, " ");
         Enum[] aenum2 = (Enum[])((Enum[])Array.newInstance(aenum.getClass().getComponentType(), astring.length));

         for(int i = 0; i < astring.length; ++i) {
            String s2 = astring[i];
            Enum oenum = this.parseEnum(s2, aenum, s1);
            if(oenum == null) {
               return aenum1;
            }

            aenum2[i] = oenum;
         }

         return aenum2;
      }
   }

   public NbtTagValue parseNbtTagValue(String s, String s1) {
      return s != null && s1 != null?new NbtTagValue(s, s1):null;
   }

   public VillagerProfession[] parseProfessions(String s) {
      if(s == null) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();
         String[] astring = Config.tokenize(s, " ");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            VillagerProfession villagerprofession = this.parseProfession(s1);
            if(villagerprofession == null) {
               this.warn("Invalid profession: " + s1);
               return PROFESSIONS_INVALID;
            }

            arraylist.add(villagerprofession);
         }

         if(arraylist.isEmpty()) {
            return null;
         } else {
            VillagerProfession[] avillagerprofession = (VillagerProfession[])((VillagerProfession[])arraylist.toArray(new VillagerProfession[arraylist.size()]));
            return avillagerprofession;
         }
      }
   }

   private VillagerProfession parseProfession(String s) {
      s = s.toLowerCase();
      String[] astring = Config.tokenize(s, ":");
      if(astring.length > 2) {
         return null;
      } else {
         String s1 = astring[0];
         String s2 = null;
         if(astring.length > 1) {
            s2 = astring[1];
         }

         int i = parseProfessionId(s1);
         if(i < 0) {
            return null;
         } else {
            int[] aint = null;
            if(s2 != null) {
               aint = parseCareerIds(i, s2);
               if(aint == null) {
                  return null;
               }
            }

            return new VillagerProfession(i, aint);
         }
      }
   }

   private static int parseProfessionId(String s) {
      int i = Config.parseInt(s, -1);
      return i >= 0?i:(s.equals("farmer")?0:(s.equals("librarian")?1:(s.equals("priest")?2:(s.equals("blacksmith")?3:(s.equals("butcher")?4:(s.equals("nitwit")?5:-1))))));
   }

   private static int[] parseCareerIds(int i, String s) {
      HashSet hashset = new HashSet();
      String[] astring = Config.tokenize(s, ",");

      for(int j = 0; j < astring.length; ++j) {
         String s1 = astring[j];
         int k = parseCareerId(i, s1);
         if(k < 0) {
            return null;
         }

         hashset.add(Integer.valueOf(k));
      }

      Integer[] ainteger = (Integer[])((Integer[])hashset.toArray(new Integer[hashset.size()]));
      int[] aint = new int[ainteger.length];

      for(int l = 0; l < aint.length; ++l) {
         aint[l] = ainteger[l].intValue();
      }

      return aint;
   }

   private static int parseCareerId(int i, String s) {
      int j = Config.parseInt(s, -1);
      if(j >= 0) {
         return j;
      } else {
         if(i == 0) {
            if(s.equals("farmer")) {
               return 1;
            }

            if(s.equals("fisherman")) {
               return 2;
            }

            if(s.equals("shepherd")) {
               return 3;
            }

            if(s.equals("fletcher")) {
               return 4;
            }
         }

         if(i == 1) {
            if(s.equals("librarian")) {
               return 1;
            }

            if(s.equals("cartographer")) {
               return 2;
            }
         }

         if(i == 2 && s.equals("cleric")) {
            return 1;
         } else {
            if(i == 3) {
               if(s.equals("armor")) {
                  return 1;
               }

               if(s.equals("weapon")) {
                  return 2;
               }

               if(s.equals("tool")) {
                  return 3;
               }
            }

            if(i == 4) {
               if(s.equals("butcher")) {
                  return 1;
               }

               if(s.equals("leather")) {
                  return 2;
               }
            }

            return i == 5 && s.equals("nitwit")?1:-1;
         }
      }
   }
}
