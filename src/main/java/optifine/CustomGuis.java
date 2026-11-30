package optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import optifine.Config;
import optifine.CustomGuiProperties;
import optifine.PlayerControllerOF;
import optifine.ResUtils;

public class CustomGuis {
   private static Minecraft mc = Config.getMinecraft();
   private static PlayerControllerOF playerControllerOF = null;
   private static CustomGuiProperties[][] guiProperties = (CustomGuiProperties[][])null;
   public static boolean isChristmas = isChristmas();

   public static ResourceLocation getTextureLocation(ResourceLocation resourcelocation) {
      if(guiProperties == null) {
         return resourcelocation;
      } else {
         GuiScreen guiscreen = mc.currentScreen;
         if(!(guiscreen instanceof GuiContainer)) {
            return resourcelocation;
         } else if(resourcelocation.getResourceDomain().equals("minecraft") && resourcelocation.getResourcePath().startsWith("textures/gui/")) {
            if(playerControllerOF == null) {
               return resourcelocation;
            } else {
               WorldClient worldclient = mc.theWorld;
               if(worldclient == null) {
                  return resourcelocation;
               } else if(guiscreen instanceof GuiContainerCreative) {
                  return getTexturePos(CustomGuiProperties.EnumContainer.CREATIVE, mc.thePlayer.getPosition(), worldclient, resourcelocation, guiscreen);
               } else if(guiscreen instanceof GuiInventory) {
                  return getTexturePos(CustomGuiProperties.EnumContainer.INVENTORY, mc.thePlayer.getPosition(), worldclient, resourcelocation, guiscreen);
               } else {
                  BlockPos blockpos = playerControllerOF.getLastClickBlockPos();
                  if(blockpos != null) {
                     if(guiscreen instanceof GuiRepair) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.ANVIL, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiBeacon) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.BEACON, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiBrewingStand) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.BREWING_STAND, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiChest) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.CHEST, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiCrafting) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.CRAFTING, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiDispenser) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.DISPENSER, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiEnchantment) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.ENCHANTMENT, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiFurnace) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.FURNACE, blockpos, worldclient, resourcelocation, guiscreen);
                     }

                     if(guiscreen instanceof GuiHopper) {
                        return getTexturePos(CustomGuiProperties.EnumContainer.HOPPER, blockpos, worldclient, resourcelocation, guiscreen);
                     }
                  }

                  Entity entity = playerControllerOF.getLastClickEntity();
                  if(entity != null) {
                     if(guiscreen instanceof GuiScreenHorseInventory) {
                        return getTextureEntity(CustomGuiProperties.EnumContainer.HORSE, entity, worldclient, resourcelocation);
                     }

                     if(guiscreen instanceof GuiMerchant) {
                        return getTextureEntity(CustomGuiProperties.EnumContainer.VILLAGER, entity, worldclient, resourcelocation);
                     }
                  }

                  return resourcelocation;
               }
            }
         } else {
            return resourcelocation;
         }
      }
   }

   private static ResourceLocation getTexturePos(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer, BlockPos blockpos, IBlockAccess iblockaccess, ResourceLocation resourcelocation, GuiScreen guiscreen) {
      CustomGuiProperties[] acustomguiproperties = guiProperties[customguiproperties$enumcontainer.ordinal()];
      if(acustomguiproperties == null) {
         return resourcelocation;
      } else {
         for(int i = 0; i < acustomguiproperties.length; ++i) {
            CustomGuiProperties customguiproperties = acustomguiproperties[i];
            if(customguiproperties.matchesPos(customguiproperties$enumcontainer, blockpos, iblockaccess, guiscreen)) {
               return customguiproperties.getTextureLocation(resourcelocation);
            }
         }

         return resourcelocation;
      }
   }

   private static ResourceLocation getTextureEntity(CustomGuiProperties.EnumContainer customguiproperties$enumcontainer, Entity entity, IBlockAccess iblockaccess, ResourceLocation resourcelocation) {
      CustomGuiProperties[] acustomguiproperties = guiProperties[customguiproperties$enumcontainer.ordinal()];
      if(acustomguiproperties == null) {
         return resourcelocation;
      } else {
         for(int i = 0; i < acustomguiproperties.length; ++i) {
            CustomGuiProperties customguiproperties = acustomguiproperties[i];
            if(customguiproperties.matchesEntity(customguiproperties$enumcontainer, entity, iblockaccess)) {
               return customguiproperties.getTextureLocation(resourcelocation);
            }
         }

         return resourcelocation;
      }
   }

   public static void update() {
      guiProperties = (CustomGuiProperties[][])null;
      if(Config.isCustomGuis()) {
         ArrayList arraylist = new ArrayList();
         IResourcePack[] airesourcepack = Config.getResourcePacks();

         for(int i = airesourcepack.length - 1; i >= 0; --i) {
            IResourcePack iresourcepack = airesourcepack[i];
            update(iresourcepack, arraylist);
         }

         guiProperties = propertyListToArray(arraylist);
      }
   }

   private static CustomGuiProperties[][] propertyListToArray(List<List<CustomGuiProperties>> list) {
      if(list.isEmpty()) {
         return (CustomGuiProperties[][])null;
      } else {
         CustomGuiProperties[][] acustomguiproperties = new CustomGuiProperties[CustomGuiProperties.EnumContainer.VALUES.length][];

         for(int i = 0; i < acustomguiproperties.length; ++i) {
            if(list.size() > i) {
               List list1 = (List)list.get(i);
               if(list1 != null) {
                  CustomGuiProperties[] acustomguiproperties1 = (CustomGuiProperties[])((CustomGuiProperties[])list1.toArray(new CustomGuiProperties[list1.size()]));
                  acustomguiproperties[i] = acustomguiproperties1;
               }
            }
         }

         return acustomguiproperties;
      }
   }

   private static void update(IResourcePack iresourcepack, List<List<CustomGuiProperties>> list) {
      String[] astring = ResUtils.collectFiles(iresourcepack, (String)"optifine/gui/container/", (String)".properties", (String[])null);
      Arrays.sort((Object[])astring);

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         Config.dbg("CustomGuis: " + s);

         try {
            ResourceLocation resourcelocation = new ResourceLocation(s);
            InputStream inputstream = iresourcepack.getInputStream(resourcelocation);
            if(inputstream == null) {
               Config.warn("CustomGuis file not found: " + s);
            } else {
               Properties properties = new Properties();
               properties.load(inputstream);
               inputstream.close();
               CustomGuiProperties customguiproperties = new CustomGuiProperties(properties, s);
               if(customguiproperties.isValid(s)) {
                  addToList(customguiproperties, list);
               }
            }
         } catch (FileNotFoundException var9) {
            Config.warn("CustomGuis file not found: " + s);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

   }

   private static void addToList(CustomGuiProperties customguiproperties, List<List<CustomGuiProperties>> list) {
      if(customguiproperties.getContainer() == null) {
         warn("Invalid container: " + customguiproperties.getContainer());
      } else {
         int i = customguiproperties.getContainer().ordinal();

         while(list.size() <= i) {
            list.add(null);
         }

         Object object = (List)list.get(i);
         if(object == null) {
            object = new ArrayList();
            list.set(i, (List<CustomGuiProperties>)object);
         }

         ((List)object).add(customguiproperties);
      }
   }

   public static PlayerControllerOF getPlayerControllerOF() {
      return playerControllerOF;
   }

   public static void setPlayerControllerOF(PlayerControllerOF playercontrollerof) {
      playerControllerOF = playercontrollerof;
   }

   private static boolean isChristmas() {
      Calendar calendar = Calendar.getInstance();
      return calendar.get(2) + 1 == 12 && calendar.get(5) >= 24 && calendar.get(5) <= 26;
   }

   private static void warn(String s) {
      Config.warn("[CustomGuis] " + s);
   }
}
