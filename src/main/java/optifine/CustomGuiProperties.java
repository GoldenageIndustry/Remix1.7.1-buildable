package optifine;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldNameable;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.CustomGuis;
import optifine.Matches;
import optifine.NbtTagValue;
import optifine.RangeListInt;
import optifine.Reflector;
import optifine.ReflectorField;
import optifine.StrUtils;
import optifine.TextureUtils;
import optifine.VillagerProfession;

public class CustomGuiProperties {
   private String fileName = null;
   private String basePath = null;
   private CustomGuiProperties.EnumContainer container = null;
   private Map<ResourceLocation, ResourceLocation> textureLocations = null;
   private NbtTagValue nbtName = null;
   private BiomeGenBase[] biomes = null;
   private RangeListInt heights = null;
   private Boolean large = null;
   private Boolean trapped = null;
   private Boolean christmas = null;
   private Boolean ender = null;
   private RangeListInt levels = null;
   private VillagerProfession[] professions = null;
   private CustomGuiProperties.EnumVariant[] variants = null;
   private EnumDyeColor[] colors = null;
   private static final CustomGuiProperties.EnumVariant[] VARIANTS_HORSE = new CustomGuiProperties.EnumVariant[]{CustomGuiProperties.EnumVariant.HORSE, CustomGuiProperties.EnumVariant.DONKEY, CustomGuiProperties.EnumVariant.MULE, CustomGuiProperties.EnumVariant.LLAMA};
   private static final CustomGuiProperties.EnumVariant[] VARIANTS_DISPENSER = new CustomGuiProperties.EnumVariant[]{CustomGuiProperties.EnumVariant.DISPENSER, CustomGuiProperties.EnumVariant.DROPPER};
   private static final CustomGuiProperties.EnumVariant[] VARIANTS_INVALID = new CustomGuiProperties.EnumVariant[0];
   private static final EnumDyeColor[] COLORS_INVALID = new EnumDyeColor[0];
   private static final ResourceLocation ANVIL_GUI_TEXTURE = new ResourceLocation("textures/gui/container/anvil.png");
   private static final ResourceLocation BEACON_GUI_TEXTURE = new ResourceLocation("textures/gui/container/beacon.png");
   private static final ResourceLocation BREWING_STAND_GUI_TEXTURE = new ResourceLocation("textures/gui/container/brewing_stand.png");
   private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
   private static final ResourceLocation CRAFTING_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/crafting_table.png");
   private static final ResourceLocation HORSE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/horse.png");
   private static final ResourceLocation DISPENSER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/dispenser.png");
   private static final ResourceLocation ENCHANTMENT_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/enchanting_table.png");
   private static final ResourceLocation FURNACE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/furnace.png");
   private static final ResourceLocation HOPPER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/hopper.png");
   private static final ResourceLocation INVENTORY_GUI_TEXTURE = new ResourceLocation("textures/gui/container/inventory.png");
   private static final ResourceLocation SHULKER_BOX_GUI_TEXTURE = new ResourceLocation("textures/gui/container/shulker_box.png");
   private static final ResourceLocation VILLAGER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/villager.png");

   public CustomGuiProperties(Properties properties, String s) {
      ConnectedParser connectedparser = new ConnectedParser("CustomGuis");
      this.fileName = connectedparser.parseName(s);
      this.basePath = connectedparser.parseBasePath(s);
      this.container = (CustomGuiProperties.EnumContainer)connectedparser.parseEnum(properties.getProperty("container"), CustomGuiProperties.EnumContainer.values(), "container");
      this.textureLocations = parseTextureLocations(properties, "texture", this.container, "textures/gui/", this.basePath);
      this.nbtName = connectedparser.parseNbtTagValue("name", properties.getProperty("name"));
      this.biomes = connectedparser.parseBiomes(properties.getProperty("biomes"));
      this.heights = connectedparser.parseRangeListInt(properties.getProperty("heights"));
      this.large = connectedparser.parseBooleanObject(properties.getProperty("large"));
      this.trapped = connectedparser.parseBooleanObject(properties.getProperty("trapped"));
      this.christmas = connectedparser.parseBooleanObject(properties.getProperty("christmas"));
      this.ender = connectedparser.parseBooleanObject(properties.getProperty("ender"));
      this.levels = connectedparser.parseRangeListInt(properties.getProperty("levels"));
      this.professions = connectedparser.parseProfessions(properties.getProperty("professions"));
      CustomGuiProperties.EnumVariant[] acustomguiproperties$enumvariant = getContainerVariants(this.container);
      this.variants = (CustomGuiProperties.EnumVariant[])((CustomGuiProperties.EnumVariant[])connectedparser.parseEnums(properties.getProperty("variants"), acustomguiproperties$enumvariant, "variants", VARIANTS_INVALID));
      this.colors = parseEnumDyeColors(properties.getProperty("colors"));
   }

   private static CustomGuiProperties.EnumVariant[] getContainerVariants(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer) {
      return customguiproperties$enumcontainer == CustomGuiProperties.EnumContainer.HORSE?VARIANTS_HORSE:(customguiproperties$enumcontainer == CustomGuiProperties.EnumContainer.DISPENSER?VARIANTS_DISPENSER:new CustomGuiProperties.EnumVariant[0]);
   }

   private static EnumDyeColor[] parseEnumDyeColors(String s) {
      if(s == null) {
         return null;
      } else {
         s = s.toLowerCase();
         String[] astring = Config.tokenize(s, " ");
         EnumDyeColor[] aenumdyecolor = new EnumDyeColor[astring.length];

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            EnumDyeColor enumdyecolor = parseEnumDyeColor(s1);
            if(enumdyecolor == null) {
               warn("Invalid color: " + s1);
               return COLORS_INVALID;
            }

            aenumdyecolor[i] = enumdyecolor;
         }

         return aenumdyecolor;
      }
   }

   private static EnumDyeColor parseEnumDyeColor(String s) {
      if(s == null) {
         return null;
      } else {
         EnumDyeColor[] aenumdyecolor = EnumDyeColor.values();

         for(int i = 0; i < aenumdyecolor.length; ++i) {
            EnumDyeColor enumdyecolor = aenumdyecolor[i];
            if(enumdyecolor.getName().equals(s)) {
               return enumdyecolor;
            }

            if(enumdyecolor.getUnlocalizedName().equals(s)) {
               return enumdyecolor;
            }
         }

         return null;
      }
   }

   private static ResourceLocation parseTextureLocation(String s, String s1) {
      if(s == null) {
         return null;
      } else {
         s = s.trim();
         String s2 = TextureUtils.fixResourcePath(s, s1);
         if(!s2.endsWith(".png")) {
            s2 = s2 + ".png";
         }

         return new ResourceLocation(s1 + "/" + s2);
      }
   }

   private static Map<ResourceLocation, ResourceLocation> parseTextureLocations(Properties properties, String s, CustomGuiProperties.EnumContainer customguiproperties$enumcontainer, String s1, String s2) {
      HashMap hashmap = new HashMap();
      String s3 = properties.getProperty(s);
      if(s3 != null) {
         ResourceLocation resourcelocation = getGuiTextureLocation(customguiproperties$enumcontainer);
         ResourceLocation resourcelocation1 = parseTextureLocation(s3, s2);
         if(resourcelocation != null && resourcelocation1 != null) {
            hashmap.put(resourcelocation, resourcelocation1);
         }
      }

      String s8 = s + ".";

      for(String s4 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         if(s4.startsWith(s8)) {
            String s5 = s4.substring(s8.length());
            s5 = s5.replace('\\', '/');
            s5 = StrUtils.removePrefixSuffix(s5, "/", ".png");
            String s6 = s1 + s5 + ".png";
            String s7 = properties.getProperty(s4);
            ResourceLocation resourcelocation2 = new ResourceLocation(s6);
            ResourceLocation resourcelocation3 = parseTextureLocation(s7, s2);
            hashmap.put(resourcelocation2, resourcelocation3);
         }
      }

      return hashmap;
   }

   private static ResourceLocation getGuiTextureLocation(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer) {
      switch(customguiproperties$enumcontainer) {
      case ANVIL:
         return ANVIL_GUI_TEXTURE;
      case BEACON:
         return BEACON_GUI_TEXTURE;
      case BREWING_STAND:
         return BREWING_STAND_GUI_TEXTURE;
      case CHEST:
         return CHEST_GUI_TEXTURE;
      case CRAFTING:
         return CRAFTING_TABLE_GUI_TEXTURE;
      case CREATIVE:
         return null;
      case DISPENSER:
         return DISPENSER_GUI_TEXTURE;
      case ENCHANTMENT:
         return ENCHANTMENT_TABLE_GUI_TEXTURE;
      case FURNACE:
         return FURNACE_GUI_TEXTURE;
      case HOPPER:
         return HOPPER_GUI_TEXTURE;
      case HORSE:
         return HORSE_GUI_TEXTURE;
      case INVENTORY:
         return INVENTORY_GUI_TEXTURE;
      case SHULKER_BOX:
         return SHULKER_BOX_GUI_TEXTURE;
      case VILLAGER:
         return VILLAGER_GUI_TEXTURE;
      default:
         return null;
      }
   }

   public boolean isValid(String s) {
      if(this.fileName != null && this.fileName.length() > 0) {
         if(this.basePath == null) {
            warn("No base path found: " + s);
            return false;
         } else if(this.container == null) {
            warn("No container found: " + s);
            return false;
         } else if(this.textureLocations.isEmpty()) {
            warn("No texture found: " + s);
            return false;
         } else if(this.professions == ConnectedParser.PROFESSIONS_INVALID) {
            warn("Invalid professions or careers: " + s);
            return false;
         } else if(this.variants == VARIANTS_INVALID) {
            warn("Invalid variants: " + s);
            return false;
         } else if(this.colors == COLORS_INVALID) {
            warn("Invalid colors: " + s);
            return false;
         } else {
            return true;
         }
      } else {
         warn("No name found: " + s);
         return false;
      }
   }

   private static void warn(String s) {
      Config.warn("[CustomGuis] " + s);
   }

   private boolean matchesGeneral(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer, BlockPos blockpos, IBlockAccess iblockaccess) {
      if(this.container != customguiproperties$enumcontainer) {
         return false;
      } else {
         if(this.biomes != null) {
            BiomeGenBase biomegenbase = iblockaccess.getBiomeGenForCoords(blockpos);
            if(!Matches.biome(biomegenbase, this.biomes)) {
               return false;
            }
         }

         return this.heights == null || this.heights.isInRange(blockpos.getY());
      }
   }

   public boolean matchesPos(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer, BlockPos blockpos, IBlockAccess iblockaccess, GuiScreen guiscreen) {
      if(!this.matchesGeneral(customguiproperties$enumcontainer, blockpos, iblockaccess)) {
         return false;
      } else {
         if(this.nbtName != null) {
            String s = getName(guiscreen);
            if(!this.nbtName.matchesValue(s)) {
               return false;
            }
         }

         switch(customguiproperties$enumcontainer) {
         case BEACON:
            return this.matchesBeacon(blockpos, iblockaccess);
         case CHEST:
            return this.matchesChest(blockpos, iblockaccess);
         case DISPENSER:
            return this.matchesDispenser(blockpos, iblockaccess);
         default:
            return true;
         }
      }
   }

   public static String getName(GuiScreen guiscreen) {
      IWorldNameable iworldnameable = getWorldNameable(guiscreen);
      return iworldnameable == null?null:iworldnameable.getDisplayName().getUnformattedText();
   }

   private static IWorldNameable getWorldNameable(GuiScreen guiscreen) {
      return (IWorldNameable)(guiscreen instanceof GuiBeacon?getWorldNameable(guiscreen, Reflector.GuiBeacon_tileBeacon):(guiscreen instanceof GuiBrewingStand?getWorldNameable(guiscreen, Reflector.GuiBrewingStand_tileBrewingStand):(guiscreen instanceof GuiChest?getWorldNameable(guiscreen, Reflector.GuiChest_lowerChestInventory):(guiscreen instanceof GuiDispenser?((GuiDispenser)guiscreen).dispenserInventory:(guiscreen instanceof GuiEnchantment?getWorldNameable(guiscreen, Reflector.GuiEnchantment_nameable):(guiscreen instanceof GuiFurnace?getWorldNameable(guiscreen, Reflector.GuiFurnace_tileFurnace):(guiscreen instanceof GuiHopper?getWorldNameable(guiscreen, Reflector.GuiHopper_hopperInventory):null)))))));
   }

   private static IWorldNameable getWorldNameable(GuiScreen guiscreen, ReflectorField reflectorfield) {
      Object object = Reflector.getFieldValue(guiscreen, reflectorfield);
      return !(object instanceof IWorldNameable)?null:(IWorldNameable)object;
   }

   private boolean matchesBeacon(BlockPos blockpos, IBlockAccess iblockaccess) {
      TileEntity tileentity = iblockaccess.getTileEntity(blockpos);
      if(!(tileentity instanceof TileEntityBeacon)) {
         return false;
      } else {
         TileEntityBeacon tileentitybeacon = (TileEntityBeacon)tileentity;
         if(this.levels != null) {
            NBTTagCompound nbttagcompound = new NBTTagCompound();
            tileentitybeacon.writeToNBT(nbttagcompound);
            int i = nbttagcompound.getInteger("Levels");
            if(!this.levels.isInRange(i)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean matchesChest(BlockPos blockpos, IBlockAccess iblockaccess) {
      TileEntity tileentity = iblockaccess.getTileEntity(blockpos);
      if(tileentity instanceof TileEntityChest) {
         TileEntityChest tileentitychest = (TileEntityChest)tileentity;
         return this.matchesChest(tileentitychest, blockpos, iblockaccess);
      } else if(tileentity instanceof TileEntityEnderChest) {
         TileEntityEnderChest tileentityenderchest = (TileEntityEnderChest)tileentity;
         return this.matchesEnderChest(tileentityenderchest, blockpos, iblockaccess);
      } else {
         return false;
      }
   }

   private boolean matchesChest(TileEntityChest tileentitychest, BlockPos var2, IBlockAccess var3) {
      boolean flag = tileentitychest.adjacentChestXNeg != null || tileentitychest.adjacentChestXPos != null || tileentitychest.adjacentChestZNeg != null || tileentitychest.adjacentChestZPos != null;
      boolean flag1 = tileentitychest.getChestType() == 1;
      boolean flag2 = CustomGuis.isChristmas;
      boolean flag3 = false;
      return this.matchesChest(flag, flag1, flag2, flag3);
   }

   private boolean matchesEnderChest(TileEntityEnderChest var1, BlockPos var2, IBlockAccess var3) {
      return this.matchesChest(false, false, false, true);
   }

   private boolean matchesChest(boolean flag, boolean flag1, boolean flag2, boolean flag3) {
      return this.large != null && this.large.booleanValue() != flag?false:(this.trapped != null && this.trapped.booleanValue() != flag1?false:(this.christmas != null && this.christmas.booleanValue() != flag2?false:this.ender == null || this.ender.booleanValue() == flag3));
   }

   private boolean matchesDispenser(BlockPos blockpos, IBlockAccess iblockaccess) {
      TileEntity tileentity = iblockaccess.getTileEntity(blockpos);
      if(!(tileentity instanceof TileEntityDispenser)) {
         return false;
      } else {
         TileEntityDispenser tileentitydispenser = (TileEntityDispenser)tileentity;
         if(this.variants != null) {
            CustomGuiProperties.EnumVariant customguiproperties$enumvariant = this.getDispenserVariant(tileentitydispenser);
            if(!Config.equalsOne(customguiproperties$enumvariant, this.variants)) {
               return false;
            }
         }

         return true;
      }
   }

   private CustomGuiProperties.EnumVariant getDispenserVariant(TileEntityDispenser tileentitydispenser) {
      return tileentitydispenser instanceof TileEntityDropper?CustomGuiProperties.EnumVariant.DROPPER:CustomGuiProperties.EnumVariant.DISPENSER;
   }

   public boolean matchesEntity(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer, Entity entity, IBlockAccess iblockaccess) {
      if(!this.matchesGeneral(customguiproperties$enumcontainer, entity.getPosition(), iblockaccess)) {
         return false;
      } else {
         if(this.nbtName != null) {
            String s = entity.getName();
            if(!this.nbtName.matchesValue(s)) {
               return false;
            }
         }

         switch(customguiproperties$enumcontainer) {
         case HORSE:
            return this.matchesHorse(entity, iblockaccess);
         case VILLAGER:
            return this.matchesVillager(entity, iblockaccess);
         default:
            return true;
         }
      }
   }

   private boolean matchesVillager(Entity entity, IBlockAccess var2) {
      if(!(entity instanceof EntityVillager)) {
         return false;
      } else {
         EntityVillager entityvillager = (EntityVillager)entity;
         if(this.professions != null) {
            int i = entityvillager.getProfession();
            int j = Reflector.getFieldValueInt(entityvillager, Reflector.EntityVillager_careerId, -1);
            if(j < 0) {
               return false;
            }

            boolean flag = false;

            for(int k = 0; k < this.professions.length; ++k) {
               VillagerProfession villagerprofession = this.professions[k];
               if(villagerprofession.matches(i, j)) {
                  flag = true;
                  break;
               }
            }

            if(!flag) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean matchesHorse(Entity entity, IBlockAccess var2) {
      if(!(entity instanceof EntityHorse)) {
         return false;
      } else {
         EntityHorse entityhorse = (EntityHorse)entity;
         if(this.variants != null) {
            CustomGuiProperties.EnumVariant customguiproperties$enumvariant = this.getHorseVariant(entityhorse);
            if(!Config.equalsOne(customguiproperties$enumvariant, this.variants)) {
               return false;
            }
         }

         return true;
      }
   }

   private CustomGuiProperties.EnumVariant getHorseVariant(EntityHorse entityhorse) {
      int i = entityhorse.getHorseType();
      switch(i) {
      case 0:
         return CustomGuiProperties.EnumVariant.HORSE;
      case 1:
         return CustomGuiProperties.EnumVariant.DONKEY;
      case 2:
         return CustomGuiProperties.EnumVariant.MULE;
      default:
         return null;
      }
   }

   public CustomGuiProperties.EnumContainer getContainer() {
      return this.container;
   }

   public ResourceLocation getTextureLocation(ResourceLocation resourcelocation) {
      ResourceLocation resourcelocation1 = (ResourceLocation)this.textureLocations.get(resourcelocation);
      return resourcelocation1 == null?resourcelocation:resourcelocation1;
   }

   public String toString() {
      return "name: " + this.fileName + ", container: " + this.container + ", textures: " + this.textureLocations;
   }

   public static enum EnumContainer {
      ANVIL,
      BEACON,
      BREWING_STAND,
      CHEST,
      CRAFTING,
      DISPENSER,
      ENCHANTMENT,
      FURNACE,
      HOPPER,
      HORSE,
      VILLAGER,
      SHULKER_BOX,
      CREATIVE,
      INVENTORY;

      public static final CustomGuiProperties.EnumContainer[] VALUES = values();
   }

   private static enum EnumVariant {
      HORSE,
      DONKEY,
      MULE,
      LLAMA,
      DISPENSER,
      DROPPER;
   }
}
