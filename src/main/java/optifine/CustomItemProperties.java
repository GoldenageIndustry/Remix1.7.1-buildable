package optifine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import optifine.Blender;
import optifine.Config;
import optifine.NbtTagValue;
import optifine.RangeInt;
import optifine.RangeListInt;
import optifine.StrUtils;
import optifine.TextureUtils;
import org.lwjgl.opengl.GL11;

public class CustomItemProperties {
   public String name = null;
   public String basePath = null;
   public int type = 1;
   public int[] items = null;
   public String texture = null;
   public Map<String, String> mapTextures = null;
   public RangeListInt damage = null;
   public boolean damagePercent = false;
   public int damageMask = 0;
   public RangeListInt stackSize = null;
   public RangeListInt enchantmentIds = null;
   public RangeListInt enchantmentLevels = null;
   public NbtTagValue[] nbtTagValues = null;
   public int blend = 1;
   public float speed = 0.0F;
   public float rotation = 0.0F;
   public int layer = 0;
   public float duration = 1.0F;
   public int weight = 0;
   public ResourceLocation textureLocation = null;
   public Map mapTextureLocations = null;
   public TextureAtlasSprite sprite = null;
   public Map mapSprites = null;
   public IBakedModel model = null;
   public Map<String, IBakedModel> mapModels = null;
   private int textureWidth = 0;
   private int textureHeight = 0;
   public static final int TYPE_UNKNOWN = 0;
   public static final int TYPE_ITEM = 1;
   public static final int TYPE_ENCHANTMENT = 2;
   public static final int TYPE_ARMOR = 3;

   public CustomItemProperties(Properties properties, String s) {
      this.name = parseName(s);
      this.basePath = parseBasePath(s);
      this.type = this.parseType(properties.getProperty("type"));
      this.items = this.parseItems(properties.getProperty("items"), properties.getProperty("matchItems"));
      this.mapTextures = parseTextures(properties, this.basePath);
      this.texture = parseTexture(properties.getProperty("texture"), properties.getProperty("tile"), properties.getProperty("source"), s, this.basePath, this.type, this.mapTextures);
      String s1 = properties.getProperty("damage");
      if(s1 != null) {
         this.damagePercent = s1.contains("%");
         s1 = s1.replace("%", "");
         this.damage = this.parseRangeListInt(s1);
         this.damageMask = this.parseInt(properties.getProperty("damageMask"), 0);
      }

      this.stackSize = this.parseRangeListInt(properties.getProperty("stackSize"));
      this.enchantmentIds = this.parseRangeListInt(properties.getProperty("enchantmentIDs"));
      this.enchantmentLevels = this.parseRangeListInt(properties.getProperty("enchantmentLevels"));
      this.nbtTagValues = this.parseNbtTagValues(properties);
      this.blend = Blender.parseBlend(properties.getProperty("blend"));
      this.speed = this.parseFloat(properties.getProperty("speed"), 0.0F);
      this.rotation = this.parseFloat(properties.getProperty("rotation"), 0.0F);
      this.layer = this.parseInt(properties.getProperty("layer"), 0);
      this.weight = this.parseInt(properties.getProperty("weight"), 0);
      this.duration = this.parseFloat(properties.getProperty("duration"), 1.0F);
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

   private int parseType(String s) {
      if(s == null) {
         return 1;
      } else if(s.equals("item")) {
         return 1;
      } else if(s.equals("enchantment")) {
         return 2;
      } else if(s.equals("armor")) {
         return 3;
      } else {
         Config.warn("Unknown method: " + s);
         return 0;
      }
   }

   private int[] parseItems(String s, String s1) {
      if(s == null) {
         s = s1;
      }

      if(s == null) {
         return null;
      } else {
         s = s.trim();
         TreeSet treeset = new TreeSet();
         String[] astring = Config.tokenize(s, " ");

         label44:
         for(int i = 0; i < astring.length; ++i) {
            String s2 = astring[i];
            int j = Config.parseInt(s2, -1);
            if(j >= 0) {
               treeset.add(new Integer(j));
            } else {
               if(s2.contains("-")) {
                  String[] astring1 = Config.tokenize(s2, "-");
                  if(astring1.length == 2) {
                     int k = Config.parseInt(astring1[0], -1);
                     int l = Config.parseInt(astring1[1], -1);
                     if(k >= 0 && l >= 0) {
                        int i1 = Math.min(k, l);
                        int j1 = Math.max(k, l);
                        int k1 = i1;

                        while(true) {
                           if(k1 > j1) {
                              continue label44;
                           }

                           treeset.add(new Integer(k1));
                           ++k1;
                        }
                     }
                  }
               }

               Item item = Item.getByNameOrId(s2);
               if(item == null) {
                  Config.warn("Item not found: " + s2);
               } else {
                  int i2 = Item.getIdFromItem(item);
                  if(i2 <= 0) {
                     Config.warn("Item not found: " + s2);
                  } else {
                     treeset.add(new Integer(i2));
                  }
               }
            }
         }

         Integer[] ainteger = (Integer[])((Integer[])treeset.toArray(new Integer[treeset.size()]));
         int[] aint = new int[ainteger.length];

         for(int l1 = 0; l1 < aint.length; ++l1) {
            aint[l1] = ainteger[l1].intValue();
         }

         return aint;
      }
   }

   private static String parseTexture(String s, String s1, String s2, String s3, String s4, int i, Map<String, String> map) {
      if(s == null) {
         s = s1;
      }

      if(s == null) {
         s = s2;
      }

      if(s != null) {
         String s7 = ".png";
         if(s.endsWith(s7)) {
            s = s.substring(0, s.length() - s7.length());
         }

         s = fixTextureName(s, s4);
         return s;
      } else if(i == 3) {
         return null;
      } else {
         if(map != null) {
            String s5 = (String)map.get("texture.bow_standby");
            if(s5 != null) {
               return s5;
            }
         }

         String s6 = s3;
         int j = s3.lastIndexOf(47);
         if(j >= 0) {
            s6 = s3.substring(j + 1);
         }

         int k = s6.lastIndexOf(46);
         if(k >= 0) {
            s6 = s6.substring(0, k);
         }

         s6 = fixTextureName(s6, s4);
         return s6;
      }
   }

   private static Map parseTextures(Properties properties, String s) {
      String s1 = "texture.";
      Map map = getMatchingProperties(properties, s1);
      if(map.size() <= 0) {
         return null;
      } else {
         Set set = map.keySet();
         LinkedHashMap linkedhashmap = new LinkedHashMap();

         for(String s2 : (Iterable<String>)(Iterable<?>)set) {
            String s3 = (String)map.get(s2);
            s3 = fixTextureName(s3, s);
            linkedhashmap.put(s2, s3);
         }

         return linkedhashmap;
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

      if(s.startsWith("/")) {
         s = s.substring(1);
      }

      return s;
   }

   private int parseInt(String s, int i) {
      if(s == null) {
         return i;
      } else {
         s = s.trim();
         int j = Config.parseInt(s, Integer.MIN_VALUE);
         if(j == Integer.MIN_VALUE) {
            Config.warn("Invalid integer: " + s);
            return i;
         } else {
            return j;
         }
      }
   }

   private float parseFloat(String s, float f) {
      if(s == null) {
         return f;
      } else {
         s = s.trim();
         float f1 = Config.parseFloat(s, Float.MIN_VALUE);
         if(f1 == Float.MIN_VALUE) {
            Config.warn("Invalid float: " + s);
            return f;
         } else {
            return f1;
         }
      }
   }

   private RangeListInt parseRangeListInt(String s) {
      if(s == null) {
         return null;
      } else {
         String[] astring = Config.tokenize(s, " ");
         RangeListInt rangelistint = new RangeListInt();

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            RangeInt rangeint = this.parseRangeInt(s1);
            if(rangeint == null) {
               Config.warn("Invalid range list: " + s);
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
      } else {
         s = s.trim();
         int i = s.length() - s.replace("-", "").length();
         if(i > 1) {
            Config.warn("Invalid range: " + s);
            return null;
         } else {
            String[] astring = Config.tokenize(s, "- ");
            int[] aint = new int[astring.length];

            for(int j = 0; j < astring.length; ++j) {
               String s1 = astring[j];
               int k = Config.parseInt(s1, -1);
               if(k < 0) {
                  Config.warn("Invalid range: " + s);
                  return null;
               }

               aint[j] = k;
            }

            if(aint.length == 1) {
               int i1 = aint[0];
               if(s.startsWith("-")) {
                  return new RangeInt(0, i1);
               } else if(s.endsWith("-")) {
                  return new RangeInt(i1, '\uffff');
               } else {
                  return new RangeInt(i1, i1);
               }
            } else if(aint.length == 2) {
               int l = Math.min(aint[0], aint[1]);
               int j1 = Math.max(aint[0], aint[1]);
               return new RangeInt(l, j1);
            } else {
               Config.warn("Invalid range: " + s);
               return null;
            }
         }
      }
   }

   private NbtTagValue[] parseNbtTagValues(Properties properties) {
      String s = "nbt.";
      Map map = getMatchingProperties(properties, s);
      if(map.size() <= 0) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();

         for(String s1 : (Iterable<String>)(Iterable<?>)map.keySet()) {
            String s2 = (String)map.get(s1);
            String s3 = s1.substring(s.length());
            NbtTagValue nbttagvalue = new NbtTagValue(s3, s2);
            arraylist.add(nbttagvalue);
         }

         NbtTagValue[] anbttagvalue = (NbtTagValue[])((NbtTagValue[])arraylist.toArray(new NbtTagValue[arraylist.size()]));
         return anbttagvalue;
      }
   }

   private static Map getMatchingProperties(Properties properties, String s) {
      LinkedHashMap linkedhashmap = new LinkedHashMap();

      for(String s1 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s2 = properties.getProperty(s1);
         if(s1.startsWith(s)) {
            linkedhashmap.put(s1, s2);
         }
      }

      return linkedhashmap;
   }

   public boolean isValid(String s) {
      if(this.name != null && this.name.length() > 0) {
         if(this.basePath == null) {
            Config.warn("No base path found: " + s);
            return false;
         } else if(this.type == 0) {
            Config.warn("No type defined: " + s);
            return false;
         } else {
            if(this.type == 1 || this.type == 3) {
               if(this.items == null) {
                  this.items = this.detectItems();
               }

               if(this.items == null) {
                  Config.warn("No items defined: " + s);
                  return false;
               }
            }

            if(this.texture == null && this.mapTextures == null) {
               Config.warn("No texture specified: " + s);
               return false;
            } else if(this.type == 2 && this.enchantmentIds == null) {
               Config.warn("No enchantmentIDs specified: " + s);
               return false;
            } else {
               return true;
            }
         }
      } else {
         Config.warn("No name found: " + s);
         return false;
      }
   }

   private int[] detectItems() {
      Item item = Item.getByNameOrId(this.name);
      if(item == null) {
         return null;
      } else {
         int i = Item.getIdFromItem(item);
         return i <= 0?null:new int[]{i};
      }
   }

   public void updateIcons(TextureMap texturemap) {
      if(this.texture != null) {
         this.textureLocation = this.getTextureLocation(this.texture);
         if(this.type == 1) {
            ResourceLocation resourcelocation = this.getSpriteLocation(this.textureLocation);
            this.sprite = texturemap.registerSprite(resourcelocation);
         }
      }

      if(this.mapTextures != null) {
         this.mapTextureLocations = new HashMap();
         this.mapSprites = new HashMap();

         for(String s : this.mapTextures.keySet()) {
            String s1 = (String)this.mapTextures.get(s);
            ResourceLocation resourcelocation1 = this.getTextureLocation(s1);
            this.mapTextureLocations.put(s, resourcelocation1);
            if(this.type == 1) {
               ResourceLocation resourcelocation2 = this.getSpriteLocation(resourcelocation1);
               TextureAtlasSprite textureatlassprite = texturemap.registerSprite(resourcelocation2);
               this.mapSprites.put(s, textureatlassprite);
            }
         }
      }

   }

   private ResourceLocation getTextureLocation(String s) {
      if(s == null) {
         return null;
      } else {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         String s1 = resourcelocation.getResourceDomain();
         String s2 = resourcelocation.getResourcePath();
         if(!s2.contains("/")) {
            s2 = "textures/items/" + s2;
         }

         String s3 = s2 + ".png";
         ResourceLocation resourcelocation1 = new ResourceLocation(s1, s3);
         boolean flag = Config.hasResource(resourcelocation1);
         if(!flag) {
            Config.warn("File not found: " + s3);
         }

         return resourcelocation1;
      }
   }

   private ResourceLocation getSpriteLocation(ResourceLocation resourcelocation) {
      String s = resourcelocation.getResourcePath();
      s = StrUtils.removePrefix(s, "textures/");
      s = StrUtils.removeSuffix(s, ".png");
      ResourceLocation resourcelocation1 = new ResourceLocation(resourcelocation.getResourceDomain(), s);
      return resourcelocation1;
   }

   public void updateModel(TextureMap texturemap, ItemModelGenerator itemmodelgenerator) {
      String[] astring = this.getModelTextures();
      boolean flag = this.isUseTint();
      this.model = makeBakedModel(texturemap, itemmodelgenerator, astring, flag);
      if(this.type == 1 && this.mapTextures != null) {
         for(String s : this.mapTextures.keySet()) {
            String s1 = (String)this.mapTextures.get(s);
            String s2 = StrUtils.removePrefix(s, "texture.");
            if(s2.startsWith("bow") || s2.startsWith("fishing_rod")) {
               String[] astring1 = new String[]{s1};
               IBakedModel ibakedmodel = makeBakedModel(texturemap, itemmodelgenerator, astring1, flag);
               if(this.mapModels == null) {
                  this.mapModels = new HashMap();
               }

               this.mapModels.put(s2, ibakedmodel);
            }
         }
      }

   }

   private boolean isUseTint() {
      return true;
   }

   private static IBakedModel makeBakedModel(TextureMap texturemap, ItemModelGenerator itemmodelgenerator, String[] astring, boolean flag) {
      ModelBlock modelblock = makeModelBlock(astring);
      ModelBlock modelblock1 = itemmodelgenerator.makeItemModel(texturemap, modelblock);
      IBakedModel ibakedmodel = bakeModel(texturemap, modelblock1, flag);
      return ibakedmodel;
   }

   private String[] getModelTextures() {
      if(this.type == 1 && this.items.length == 1) {
         Item item = Item.getItemById(this.items[0]);
         if(item == Items.potionitem && this.damage != null && this.damage.getCountRanges() > 0) {
            RangeInt rangeint = this.damage.getRange(0);
            int i = rangeint.getMin();
            boolean flag = (i & 16384) != 0;
            String s5 = this.getMapTexture(this.mapTextures, "texture.potion_overlay", "items/potion_overlay");
            String s6 = null;
            if(flag) {
               s6 = this.getMapTexture(this.mapTextures, "texture.potion_bottle_splash", "items/potion_bottle_splash");
            } else {
               s6 = this.getMapTexture(this.mapTextures, "texture.potion_bottle_drinkable", "items/potion_bottle_drinkable");
            }

            return new String[]{s5, s6};
         }

         if(item instanceof ItemArmor) {
            ItemArmor itemarmor = (ItemArmor)item;
            if(itemarmor.getArmorMaterial() == ItemArmor.ArmorMaterial.LEATHER) {
               String s = "leather";
               String s1 = "helmet";
               if(itemarmor.armorType == 0) {
                  s1 = "helmet";
               }

               if(itemarmor.armorType == 1) {
                  s1 = "chestplate";
               }

               if(itemarmor.armorType == 2) {
                  s1 = "leggings";
               }

               if(itemarmor.armorType == 3) {
                  s1 = "boots";
               }

               String s2 = s + "_" + s1;
               String s3 = this.getMapTexture(this.mapTextures, "texture." + s2, "items/" + s2);
               String s4 = this.getMapTexture(this.mapTextures, "texture." + s2 + "_overlay", "items/" + s2 + "_overlay");
               return new String[]{s3, s4};
            }
         }
      }

      return new String[]{this.texture};
   }

   private String getMapTexture(Map<String, String> map, String s, String s1) {
      if(map == null) {
         return s1;
      } else {
         String s2 = (String)map.get(s);
         return s2 == null?s1:s2;
      }
   }

   private static ModelBlock makeModelBlock(String[] astring) {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append("{\"parent\": \"builtin/generated\",\"textures\": {");

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         if(i > 0) {
            stringbuffer.append(", ");
         }

         stringbuffer.append("\"layer" + i + "\": \"" + s + "\"");
      }

      stringbuffer.append("}}");
      String s1 = stringbuffer.toString();
      ModelBlock modelblock = ModelBlock.deserialize(s1);
      return modelblock;
   }

   private static IBakedModel bakeModel(TextureMap texturemap, ModelBlock modelblock, boolean flag) {
      ModelRotation modelrotation = ModelRotation.X0_Y0;
      boolean flag1 = false;
      TextureAtlasSprite textureatlassprite = texturemap.getSpriteSafe(modelblock.resolveTextureName("particle"));
      SimpleBakedModel.Builder simplebakedmodel$builder = (new SimpleBakedModel.Builder(modelblock)).setTexture(textureatlassprite);

      for(BlockPart blockpart : modelblock.getElements()) {
         for(EnumFacing enumfacing : blockpart.mapFaces.keySet()) {
            BlockPartFace blockpartface = (BlockPartFace)blockpart.mapFaces.get(enumfacing);
            if(!flag) {
               blockpartface = new BlockPartFace(blockpartface.cullFace, -1, blockpartface.texture, blockpartface.blockFaceUV);
            }

            TextureAtlasSprite textureatlassprite1 = texturemap.getSpriteSafe(modelblock.resolveTextureName(blockpartface.texture));
            BakedQuad bakedquad = makeBakedQuad(blockpart, blockpartface, textureatlassprite1, enumfacing, modelrotation, flag1);
            if(blockpartface.cullFace == null) {
               simplebakedmodel$builder.addGeneralQuad(bakedquad);
            } else {
               simplebakedmodel$builder.addFaceQuad(modelrotation.rotateFace(blockpartface.cullFace), bakedquad);
            }
         }
      }

      return simplebakedmodel$builder.makeBakedModel();
   }

   private static BakedQuad makeBakedQuad(BlockPart blockpart, BlockPartFace blockpartface, TextureAtlasSprite textureatlassprite, EnumFacing enumfacing, ModelRotation modelrotation, boolean flag) {
      FaceBakery facebakery = new FaceBakery();
      return facebakery.makeBakedQuad(blockpart.positionFrom, blockpart.positionTo, blockpartface, textureatlassprite, enumfacing, modelrotation, blockpart.partRotation, flag, blockpart.shade);
   }

   public String toString() {
      return "" + this.basePath + "/" + this.name + ", type: " + this.type + ", items: [" + Config.arrayToString(this.items) + "], textture: " + this.texture;
   }

   public float getTextureWidth(TextureManager texturemanager) {
      if(this.textureWidth <= 0) {
         if(this.textureLocation != null) {
            ITextureObject itextureobject = texturemanager.getTexture(this.textureLocation);
            int i = itextureobject.getGlTextureId();
            int j = GlStateManager.getBoundTexture();
            GlStateManager.bindTexture(i);
            this.textureWidth = GL11.glGetTexLevelParameteri(3553, 0, 4096);
            GlStateManager.bindTexture(j);
         }

         if(this.textureWidth <= 0) {
            this.textureWidth = 16;
         }
      }

      return (float)this.textureWidth;
   }

   public float getTextureHeight(TextureManager texturemanager) {
      if(this.textureHeight <= 0) {
         if(this.textureLocation != null) {
            ITextureObject itextureobject = texturemanager.getTexture(this.textureLocation);
            int i = itextureobject.getGlTextureId();
            int j = GlStateManager.getBoundTexture();
            GlStateManager.bindTexture(i);
            this.textureHeight = GL11.glGetTexLevelParameteri(3553, 0, 4097);
            GlStateManager.bindTexture(j);
         }

         if(this.textureHeight <= 0) {
            this.textureHeight = 16;
         }
      }

      return (float)this.textureHeight;
   }

   public IBakedModel getModel(ModelResourceLocation modelresourcelocation) {
      if(modelresourcelocation != null && this.mapTextures != null) {
         String s = modelresourcelocation.getResourcePath();
         if(this.mapModels != null) {
            IBakedModel ibakedmodel = (IBakedModel)this.mapModels.get(s);
            if(ibakedmodel != null) {
               return ibakedmodel;
            }
         }
      }

      return this.model;
   }
}
