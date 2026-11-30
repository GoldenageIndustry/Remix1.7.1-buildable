package optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import optifine.Blender;
import optifine.Config;
import optifine.CustomItemProperties;
import optifine.CustomItemsComparator;
import optifine.NbtTagValue;
import optifine.ResUtils;
import optifine.StrUtils;
import shadersmod.client.Shaders;
import shadersmod.client.ShadersRender;

public class CustomItems {
   private static CustomItemProperties[][] itemProperties = (CustomItemProperties[][])null;
   private static CustomItemProperties[][] enchantmentProperties = (CustomItemProperties[][])null;
   private static Map mapPotionIds = null;
   private static ItemModelGenerator itemModelGenerator = new ItemModelGenerator();
   private static boolean useGlint = true;
   public static final int MASK_POTION_SPLASH = 16384;
   public static final int MASK_POTION_NAME = 63;
   public static final String KEY_TEXTURE_OVERLAY = "texture.potion_overlay";
   public static final String KEY_TEXTURE_SPLASH = "texture.potion_bottle_splash";
   public static final String KEY_TEXTURE_DRINKABLE = "texture.potion_bottle_drinkable";
   public static final String DEFAULT_TEXTURE_OVERLAY = "items/potion_overlay";
   public static final String DEFAULT_TEXTURE_SPLASH = "items/potion_bottle_splash";
   public static final String DEFAULT_TEXTURE_DRINKABLE = "items/potion_bottle_drinkable";
   private static final int[] EMPTY_INT_ARRAY = new int[0];
   private static final int[][] EMPTY_INT2_ARRAY = new int[0][];

   public static void updateIcons(TextureMap texturemap) {
      itemProperties = (CustomItemProperties[][])null;
      enchantmentProperties = (CustomItemProperties[][])null;
      useGlint = true;
      if(Config.isCustomItems()) {
         readCitProperties("mcpatcher/cit.properties");
         IResourcePack[] airesourcepack = Config.getResourcePacks();

         for(int i = airesourcepack.length - 1; i >= 0; --i) {
            IResourcePack iresourcepack = airesourcepack[i];
            updateIcons(texturemap, iresourcepack);
         }

         updateIcons(texturemap, Config.getDefaultResourcePack());
         if(itemProperties.length <= 0) {
            itemProperties = (CustomItemProperties[][])null;
         }

         if(enchantmentProperties.length <= 0) {
            enchantmentProperties = (CustomItemProperties[][])null;
         }

      }
   }

   private static void readCitProperties(String s) {
      try {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            return;
         }

         Config.dbg("CustomItems: Loading " + s);
         Properties properties = new Properties();
         properties.load(inputstream);
         inputstream.close();
         useGlint = Config.parseBoolean(properties.getProperty("useGlint"), true);
      } catch (FileNotFoundException var4) {
         return;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }

   }

   private static void updateIcons(TextureMap texturemap, IResourcePack iresourcepack) {
      String[] astring = ResUtils.collectFiles(iresourcepack, (String)"mcpatcher/cit/", (String)".properties", (String[])null);
      Map map = makeAutoImageProperties(iresourcepack);
      if(map.size() > 0) {
         Set set = map.keySet();
         String[] astring1 = (String[])((String[])set.toArray(new String[set.size()]));
         astring = (String[])((String[])Config.addObjectsToArray(astring, astring1));
      }

      Arrays.sort((Object[])astring);
      List list = makePropertyList(itemProperties);
      List list1 = makePropertyList(enchantmentProperties);

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         Config.dbg("CustomItems: " + s);

         try {
            CustomItemProperties customitemproperties = null;
            if(map.containsKey(s)) {
               customitemproperties = (CustomItemProperties)map.get(s);
            }

            if(customitemproperties == null) {
               ResourceLocation resourcelocation = new ResourceLocation(s);
               InputStream inputstream = iresourcepack.getInputStream(resourcelocation);
               if(inputstream == null) {
                  Config.warn("CustomItems file not found: " + s);
                  continue;
               }

               Properties properties = new Properties();
               properties.load(inputstream);
               customitemproperties = new CustomItemProperties(properties, s);
            }

            if(customitemproperties.isValid(s)) {
               customitemproperties.updateIcons(texturemap);
               addToItemList(customitemproperties, list);
               addToEnchantmentList(customitemproperties, list1);
            }
         } catch (FileNotFoundException var12) {
            Config.warn("CustomItems file not found: " + s);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      itemProperties = propertyListToArray(list);
      enchantmentProperties = propertyListToArray(list1);
      Comparator comparator = getPropertiesComparator();

      for(int j = 0; j < itemProperties.length; ++j) {
         CustomItemProperties[] acustomitemproperties = itemProperties[j];
         if(acustomitemproperties != null) {
            Arrays.sort(acustomitemproperties, comparator);
         }
      }

      for(int k = 0; k < enchantmentProperties.length; ++k) {
         CustomItemProperties[] acustomitemproperties1 = enchantmentProperties[k];
         if(acustomitemproperties1 != null) {
            Arrays.sort(acustomitemproperties1, comparator);
         }
      }

   }

   private static Comparator getPropertiesComparator() {
      Comparator comparator = new Comparator() {
         public int compare(Object object, Object object1) {
            CustomItemProperties customitemproperties = (CustomItemProperties)object;
            CustomItemProperties customitemproperties1 = (CustomItemProperties)object1;
            return customitemproperties.layer != customitemproperties1.layer?customitemproperties.layer - customitemproperties1.layer:(customitemproperties.weight != customitemproperties1.weight?customitemproperties1.weight - customitemproperties.weight:(!customitemproperties.basePath.equals(customitemproperties1.basePath)?customitemproperties.basePath.compareTo(customitemproperties1.basePath):customitemproperties.name.compareTo(customitemproperties1.name)));
         }
      };
      return comparator;
   }

   public static void updateModels() {
      if(itemProperties != null) {
         for(int i = 0; i < itemProperties.length; ++i) {
            CustomItemProperties[] acustomitemproperties = itemProperties[i];
            if(acustomitemproperties != null) {
               for(int j = 0; j < acustomitemproperties.length; ++j) {
                  CustomItemProperties customitemproperties = acustomitemproperties[j];
                  if(customitemproperties != null && customitemproperties.type == 1) {
                     TextureMap texturemap = Minecraft.getMinecraft().getTextureMapBlocks();
                     customitemproperties.updateModel(texturemap, itemModelGenerator);
                  }
               }
            }
         }

      }
   }

   private static Map makeAutoImageProperties(IResourcePack iresourcepack) {
      HashMap hashmap = new HashMap();
      hashmap.putAll(makePotionImageProperties(iresourcepack, false));
      hashmap.putAll(makePotionImageProperties(iresourcepack, true));
      return hashmap;
   }

   private static Map makePotionImageProperties(IResourcePack iresourcepack, boolean flag) {
      HashMap hashmap = new HashMap();
      String s = flag?"splash/":"normal/";
      String[] astring = new String[]{"mcpatcher/cit/potion/" + s, "mcpatcher/cit/Potion/" + s};
      String[] astring1 = new String[]{".png"};
      String[] astring2 = ResUtils.collectFiles(iresourcepack, astring, astring1);

      for(int i = 0; i < astring2.length; ++i) {
         String s1 = astring2[i];
         String s2 = StrUtils.removePrefixSuffix(s1, astring, astring1);
         Properties properties = makePotionProperties(s2, flag, s1);
         if(properties != null) {
            String s3 = StrUtils.removeSuffix(s1, astring1) + ".properties";
            CustomItemProperties customitemproperties = new CustomItemProperties(properties, s3);
            hashmap.put(s3, customitemproperties);
         }
      }

      return hashmap;
   }

   private static Properties makePotionProperties(String s, boolean flag, String s1) {
      if(StrUtils.endsWith(s, new String[]{"_n", "_s"})) {
         return null;
      } else if(s.equals("empty") && !flag) {
         int l = Item.getIdFromItem(Items.glass_bottle);
         Properties properties = new Properties();
         properties.put("type", "item");
         properties.put("items", "" + l);
         return properties;
      } else {
         int i = Item.getIdFromItem(Items.potionitem);
         int[] aint = (int[])((int[])getMapPotionIds().get(s));
         if(aint == null) {
            Config.warn("Potion not found for image: " + s1);
            return null;
         } else {
            StringBuffer stringbuffer = new StringBuffer();

            for(int j = 0; j < aint.length; ++j) {
               int k = aint[j];
               if(flag) {
                  k |= 16384;
               }

               if(j > 0) {
                  stringbuffer.append(" ");
               }

               stringbuffer.append(k);
            }

            short short1 = 16447;
            Properties properties1 = new Properties();
            properties1.put("type", "item");
            properties1.put("items", "" + i);
            properties1.put("damage", "" + stringbuffer.toString());
            properties1.put("damageMask", "" + short1);
            if(flag) {
               properties1.put("texture.potion_bottle_splash", s);
            } else {
               properties1.put("texture.potion_bottle_drinkable", s);
            }

            return properties1;
         }
      }
   }

   private static Map getMapPotionIds() {
      if(mapPotionIds == null) {
         mapPotionIds = new LinkedHashMap();
         mapPotionIds.put("water", new int[]{0});
         mapPotionIds.put("awkward", new int[]{16});
         mapPotionIds.put("thick", new int[]{32});
         mapPotionIds.put("potent", new int[]{48});
         mapPotionIds.put("regeneration", getPotionIds(1));
         mapPotionIds.put("moveSpeed", getPotionIds(2));
         mapPotionIds.put("fireResistance", getPotionIds(3));
         mapPotionIds.put("poison", getPotionIds(4));
         mapPotionIds.put("heal", getPotionIds(5));
         mapPotionIds.put("nightVision", getPotionIds(6));
         mapPotionIds.put("clear", getPotionIds(7));
         mapPotionIds.put("bungling", getPotionIds(23));
         mapPotionIds.put("charming", getPotionIds(39));
         mapPotionIds.put("rank", getPotionIds(55));
         mapPotionIds.put("weakness", getPotionIds(8));
         mapPotionIds.put("damageBoost", getPotionIds(9));
         mapPotionIds.put("moveSlowdown", getPotionIds(10));
         mapPotionIds.put("diffuse", getPotionIds(11));
         mapPotionIds.put("smooth", getPotionIds(27));
         mapPotionIds.put("refined", getPotionIds(43));
         mapPotionIds.put("acrid", getPotionIds(59));
         mapPotionIds.put("harm", getPotionIds(12));
         mapPotionIds.put("waterBreathing", getPotionIds(13));
         mapPotionIds.put("invisibility", getPotionIds(14));
         mapPotionIds.put("thin", getPotionIds(15));
         mapPotionIds.put("debonair", getPotionIds(31));
         mapPotionIds.put("sparkling", getPotionIds(47));
         mapPotionIds.put("stinky", getPotionIds(63));
      }

      return mapPotionIds;
   }

   private static int[] getPotionIds(int i) {
      return new int[]{i, i + 16, i + 32, i + 48};
   }

   private static int getPotionNameDamage(String s) {
      String s1 = "potion." + s;
      Potion[] apotion = Potion.potionTypes;

      for(int i = 0; i < apotion.length; ++i) {
         Potion potion = apotion[i];
         if(potion != null) {
            String s2 = potion.getName();
            if(s1.equals(s2)) {
               return potion.getId();
            }
         }
      }

      return -1;
   }

   private static List makePropertyList(CustomItemProperties[][] acustomitemproperties) {
      ArrayList arraylist = new ArrayList();
      if(acustomitemproperties != null) {
         for(int i = 0; i < acustomitemproperties.length; ++i) {
            CustomItemProperties[] acustomitemproperties1 = acustomitemproperties[i];
            ArrayList arraylist1 = null;
            if(acustomitemproperties1 != null) {
               arraylist1 = new ArrayList(Arrays.asList(acustomitemproperties1));
            }

            arraylist.add(arraylist1);
         }
      }

      return arraylist;
   }

   private static CustomItemProperties[][] propertyListToArray(List list) {
      CustomItemProperties[][] acustomitemproperties = new CustomItemProperties[list.size()][];

      for(int i = 0; i < list.size(); ++i) {
         List list1 = (List)list.get(i);
         if(list1 != null) {
            CustomItemProperties[] acustomitemproperties1 = (CustomItemProperties[])((CustomItemProperties[])list1.toArray(new CustomItemProperties[list1.size()]));
            Arrays.sort(acustomitemproperties1, new CustomItemsComparator());
            acustomitemproperties[i] = acustomitemproperties1;
         }
      }

      return acustomitemproperties;
   }

   private static void addToItemList(CustomItemProperties customitemproperties, List list) {
      if(customitemproperties.items != null) {
         for(int i = 0; i < customitemproperties.items.length; ++i) {
            int j = customitemproperties.items[i];
            if(j <= 0) {
               Config.warn("Invalid item ID: " + j);
            } else {
               addToList(customitemproperties, list, j);
            }
         }

      }
   }

   private static void addToEnchantmentList(CustomItemProperties customitemproperties, List list) {
      if(customitemproperties.type == 2) {
         if(customitemproperties.enchantmentIds != null) {
            for(int i = 0; i < 256; ++i) {
               if(customitemproperties.enchantmentIds.isInRange(i)) {
                  addToList(customitemproperties, list, i);
               }
            }

         }
      }
   }

   private static void addToList(CustomItemProperties customitemproperties, List list, int i) {
      while(i >= list.size()) {
         list.add(null);
      }

      Object object = (List)list.get(i);
      if(object == null) {
         object = new ArrayList();
         list.set(i, object);
      }

      ((List)object).add(customitemproperties);
   }

   public static IBakedModel getCustomItemModel(ItemStack itemstack, IBakedModel ibakedmodel, ModelResourceLocation modelresourcelocation) {
      if(ibakedmodel.isGui3d()) {
         return ibakedmodel;
      } else if(itemProperties == null) {
         return ibakedmodel;
      } else {
         CustomItemProperties customitemproperties = getCustomItemProperties(itemstack, 1);
         return customitemproperties == null?ibakedmodel:customitemproperties.getModel(modelresourcelocation);
      }
   }

   public static boolean bindCustomArmorTexture(ItemStack itemstack, int i, String s) {
      if(itemProperties == null) {
         return false;
      } else {
         ResourceLocation resourcelocation = getCustomArmorLocation(itemstack, i, s);
         if(resourcelocation == null) {
            return false;
         } else {
            Config.getTextureManager().bindTexture(resourcelocation);
            return true;
         }
      }
   }

   private static ResourceLocation getCustomArmorLocation(ItemStack itemstack, int i, String s) {
      CustomItemProperties customitemproperties = getCustomItemProperties(itemstack, 3);
      if(customitemproperties == null) {
         return null;
      } else if(customitemproperties.mapTextureLocations == null) {
         return null;
      } else {
         Item item = itemstack.getItem();
         if(!(item instanceof ItemArmor)) {
            return null;
         } else {
            ItemArmor itemarmor = (ItemArmor)item;
            String s1 = itemarmor.getArmorMaterial().getName();
            StringBuffer stringbuffer = new StringBuffer();
            stringbuffer.append("texture.");
            stringbuffer.append(s1);
            stringbuffer.append("_layer_");
            stringbuffer.append(i);
            if(s != null) {
               stringbuffer.append("_");
               stringbuffer.append(s);
            }

            String s2 = stringbuffer.toString();
            ResourceLocation resourcelocation = (ResourceLocation)customitemproperties.mapTextureLocations.get(s2);
            return resourcelocation;
         }
      }
   }

   private static CustomItemProperties getCustomItemProperties(ItemStack itemstack, int i) {
      if(itemProperties == null) {
         return null;
      } else if(itemstack == null) {
         return null;
      } else {
         Item item = itemstack.getItem();
         int j = Item.getIdFromItem(item);
         if(j >= 0 && j < itemProperties.length) {
            CustomItemProperties[] acustomitemproperties = itemProperties[j];
            if(acustomitemproperties != null) {
               for(int k = 0; k < acustomitemproperties.length; ++k) {
                  CustomItemProperties customitemproperties = acustomitemproperties[k];
                  if(customitemproperties.type == i && matchesProperties(customitemproperties, itemstack, (int[][])null)) {
                     return customitemproperties;
                  }
               }
            }
         }

         return null;
      }
   }

   private static boolean matchesProperties(CustomItemProperties customitemproperties, ItemStack itemstack, int[][] aint) {
      Item item = itemstack.getItem();
      if(customitemproperties.damage != null) {
         int i = itemstack.getItemDamage();
         if(customitemproperties.damageMask != 0) {
            i &= customitemproperties.damageMask;
         }

         if(customitemproperties.damagePercent) {
            int j = item.getMaxDamage();
            i = (int)((double)(i * 100) / (double)j);
         }

         if(!customitemproperties.damage.isInRange(i)) {
            return false;
         }
      }

      if(customitemproperties.stackSize != null && !customitemproperties.stackSize.isInRange(itemstack.stackSize)) {
         return false;
      } else {
         int[][] aint1 = aint;
         if(customitemproperties.enchantmentIds != null) {
            if(aint == null) {
               aint1 = getEnchantmentIdLevels(itemstack);
            }

            boolean flag = false;

            for(int k = 0; k < aint1.length; ++k) {
               int l = aint1[k][0];
               if(customitemproperties.enchantmentIds.isInRange(l)) {
                  flag = true;
                  break;
               }
            }

            if(!flag) {
               return false;
            }
         }

         if(customitemproperties.enchantmentLevels != null) {
            if(aint1 == null) {
               aint1 = getEnchantmentIdLevels(itemstack);
            }

            boolean flag1 = false;

            for(int i1 = 0; i1 < aint1.length; ++i1) {
               int k1 = aint1[i1][1];
               if(customitemproperties.enchantmentLevels.isInRange(k1)) {
                  flag1 = true;
                  break;
               }
            }

            if(!flag1) {
               return false;
            }
         }

         if(customitemproperties.nbtTagValues != null) {
            NBTTagCompound nbttagcompound = itemstack.getTagCompound();

            for(int j1 = 0; j1 < customitemproperties.nbtTagValues.length; ++j1) {
               NbtTagValue nbttagvalue = customitemproperties.nbtTagValues[j1];
               if(!nbttagvalue.matches(nbttagcompound)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private static int[][] getEnchantmentIdLevels(ItemStack itemstack) {
      Item item = itemstack.getItem();
      NBTTagList nbttaglist = item == Items.enchanted_book?Items.enchanted_book.getEnchantments(itemstack):itemstack.getEnchantmentTagList();
      if(nbttaglist != null && nbttaglist.tagCount() > 0) {
         int[][] aint = new int[nbttaglist.tagCount()][2];

         for(int i = 0; i < nbttaglist.tagCount(); ++i) {
            NBTTagCompound nbttagcompound = nbttaglist.getCompoundTagAt(i);
            short short1 = nbttagcompound.getShort("id");
            short short2 = nbttagcompound.getShort("lvl");
            aint[i][0] = short1;
            aint[i][1] = short2;
         }

         return aint;
      } else {
         return EMPTY_INT2_ARRAY;
      }
   }

   public static boolean renderCustomEffect(RenderItem renderitem, ItemStack itemstack, IBakedModel ibakedmodel) {
      if(enchantmentProperties == null) {
         return false;
      } else if(itemstack == null) {
         return false;
      } else {
         int[][] aint = getEnchantmentIdLevels(itemstack);
         if(aint.length <= 0) {
            return false;
         } else {
            HashSet hashset = null;
            boolean flag = false;
            TextureManager texturemanager = Config.getTextureManager();

            for(int i = 0; i < aint.length; ++i) {
               int j = aint[i][0];
               if(j >= 0 && j < enchantmentProperties.length) {
                  CustomItemProperties[] acustomitemproperties = enchantmentProperties[j];
                  if(acustomitemproperties != null) {
                     for(int k = 0; k < acustomitemproperties.length; ++k) {
                        CustomItemProperties customitemproperties = acustomitemproperties[k];
                        if(hashset == null) {
                           hashset = new HashSet();
                        }

                        if(hashset.add(Integer.valueOf(j)) && matchesProperties(customitemproperties, itemstack, aint) && customitemproperties.textureLocation != null) {
                           texturemanager.bindTexture(customitemproperties.textureLocation);
                           float f = customitemproperties.getTextureWidth(texturemanager);
                           if(!flag) {
                              flag = true;
                              GlStateManager.depthMask(false);
                              GlStateManager.depthFunc(514);
                              GlStateManager.disableLighting();
                              GlStateManager.matrixMode(5890);
                           }

                           Blender.setupBlend(customitemproperties.blend, 1.0F);
                           GlStateManager.pushMatrix();
                           GlStateManager.scale(f / 2.0F, f / 2.0F, f / 2.0F);
                           float f1 = customitemproperties.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                           GlStateManager.translate(f1, 0.0F, 0.0F);
                           GlStateManager.rotate(customitemproperties.rotation, 0.0F, 0.0F, 1.0F);
                           renderitem.renderModel(ibakedmodel, -1);
                           GlStateManager.popMatrix();
                        }
                     }
                  }
               }
            }

            if(flag) {
               GlStateManager.enableAlpha();
               GlStateManager.enableBlend();
               GlStateManager.blendFunc(770, 771);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.matrixMode(5888);
               GlStateManager.enableLighting();
               GlStateManager.depthFunc(515);
               GlStateManager.depthMask(true);
               texturemanager.bindTexture(TextureMap.locationBlocksTexture);
            }

            return flag;
         }
      }
   }

   public static boolean renderCustomArmorEffect(EntityLivingBase entitylivingbase, ItemStack itemstack, ModelBase modelbase, float f, float f1, float var5, float f2, float f3, float f4, float f5) {
      if(enchantmentProperties == null) {
         return false;
      } else if(Config.isShaders() && Shaders.isShadowPass) {
         return false;
      } else if(itemstack == null) {
         return false;
      } else {
         int[][] aint = getEnchantmentIdLevels(itemstack);
         if(aint.length <= 0) {
            return false;
         } else {
            HashSet hashset = null;
            boolean flag = false;
            TextureManager texturemanager = Config.getTextureManager();

            for(int i = 0; i < aint.length; ++i) {
               int j = aint[i][0];
               if(j >= 0 && j < enchantmentProperties.length) {
                  CustomItemProperties[] acustomitemproperties = enchantmentProperties[j];
                  if(acustomitemproperties != null) {
                     for(int k = 0; k < acustomitemproperties.length; ++k) {
                        CustomItemProperties customitemproperties = acustomitemproperties[k];
                        if(hashset == null) {
                           hashset = new HashSet();
                        }

                        if(hashset.add(Integer.valueOf(j)) && matchesProperties(customitemproperties, itemstack, aint) && customitemproperties.textureLocation != null) {
                           texturemanager.bindTexture(customitemproperties.textureLocation);
                           float f6 = customitemproperties.getTextureWidth(texturemanager);
                           if(!flag) {
                              flag = true;
                              if(Config.isShaders()) {
                                 ShadersRender.renderEnchantedGlintBegin();
                              }

                              GlStateManager.enableBlend();
                              GlStateManager.depthFunc(514);
                              GlStateManager.depthMask(false);
                           }

                           Blender.setupBlend(customitemproperties.blend, 1.0F);
                           GlStateManager.disableLighting();
                           GlStateManager.matrixMode(5890);
                           GlStateManager.loadIdentity();
                           GlStateManager.rotate(customitemproperties.rotation, 0.0F, 0.0F, 1.0F);
                           float f7 = f6 / 8.0F;
                           GlStateManager.scale(f7, f7 / 2.0F, f7);
                           float f8 = customitemproperties.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                           GlStateManager.translate(0.0F, f8, 0.0F);
                           GlStateManager.matrixMode(5888);
                           modelbase.render(entitylivingbase, f, f1, f2, f3, f4, f5);
                        }
                     }
                  }
               }
            }

            if(flag) {
               GlStateManager.enableAlpha();
               GlStateManager.enableBlend();
               GlStateManager.blendFunc(770, 771);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.matrixMode(5890);
               GlStateManager.loadIdentity();
               GlStateManager.matrixMode(5888);
               GlStateManager.enableLighting();
               GlStateManager.depthMask(true);
               GlStateManager.depthFunc(515);
               GlStateManager.disableBlend();
               if(Config.isShaders()) {
                  ShadersRender.renderEnchantedGlintEnd();
               }
            }

            return flag;
         }
      }
   }

   public static boolean isUseGlint() {
      return useGlint;
   }
}
