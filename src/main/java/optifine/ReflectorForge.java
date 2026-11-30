package optifine;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import optifine.Reflector;

public class ReflectorForge {
   public static void FMLClientHandler_trackBrokenTexture(ResourceLocation resourcelocation, String s) {
      if(!Reflector.FMLClientHandler_trackBrokenTexture.exists()) {
         Object object = Reflector.call(Reflector.FMLClientHandler_instance, new Object[0]);
         Reflector.call(object, Reflector.FMLClientHandler_trackBrokenTexture, new Object[]{resourcelocation, s});
      }
   }

   public static void FMLClientHandler_trackMissingTexture(ResourceLocation resourcelocation) {
      if(!Reflector.FMLClientHandler_trackMissingTexture.exists()) {
         Object object = Reflector.call(Reflector.FMLClientHandler_instance, new Object[0]);
         Reflector.call(object, Reflector.FMLClientHandler_trackMissingTexture, new Object[]{resourcelocation});
      }
   }

   public static void putLaunchBlackboard(String s, Object object) {
      Map map = (Map)Reflector.getFieldValue(Reflector.Launch_blackboard);
      if(map != null) {
         map.put(s, object);
      }
   }

   public static boolean renderFirstPersonHand(RenderGlobal renderglobal, float f, int i) {
      return !Reflector.ForgeHooksClient_renderFirstPersonHand.exists()?false:Reflector.callBoolean(Reflector.ForgeHooksClient_renderFirstPersonHand, new Object[]{renderglobal, Float.valueOf(f), Integer.valueOf(i)});
   }

   public static InputStream getOptiFineResourceStream(String s) {
      if(!Reflector.OptiFineClassTransformer_instance.exists()) {
         return null;
      } else {
         Object object = Reflector.getFieldValue(Reflector.OptiFineClassTransformer_instance);
         if(object == null) {
            return null;
         } else {
            if(s.startsWith("/")) {
               s = s.substring(1);
            }

            byte[] abyte = (byte[])((byte[])Reflector.call(object, Reflector.OptiFineClassTransformer_getOptiFineResource, new Object[]{s}));
            if(abyte == null) {
               return null;
            } else {
               ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
               return bytearrayinputstream;
            }
         }
      }
   }

   public static boolean blockHasTileEntity(IBlockState iblockstate) {
      Block block = iblockstate.getBlock();
      return !Reflector.ForgeBlock_hasTileEntity.exists()?block.hasTileEntity():Reflector.callBoolean(block, Reflector.ForgeBlock_hasTileEntity, new Object[]{iblockstate});
   }

   public static boolean isItemDamaged(ItemStack itemstack) {
      return !Reflector.ForgeItem_showDurabilityBar.exists()?itemstack.isItemDamaged():Reflector.callBoolean(itemstack.getItem(), Reflector.ForgeItem_showDurabilityBar, new Object[]{itemstack});
   }

   public static boolean armorHasOverlay(ItemArmor itemarmor, ItemStack itemstack) {
      int i = itemarmor.getColor(itemstack);
      return i != 16777215;
   }

   public static String[] getForgeModIds() {
      if(!Reflector.Loader.exists()) {
         return new String[0];
      } else {
         Object object = Reflector.call(Reflector.Loader_instance, new Object[0]);
         List list = (List)Reflector.call(object, Reflector.Loader_getActiveModList, new Object[0]);
         if(list == null) {
            return new String[0];
         } else {
            ArrayList arraylist = new ArrayList();

            for(Object object1 : list) {
               if(Reflector.ModContainer.isInstance(object1)) {
                  String s = Reflector.callString(object1, Reflector.ModContainer_getModId, new Object[0]);
                  if(s != null) {
                     arraylist.add(s);
                  }
               }
            }

            String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
            return astring;
         }
      }
   }
}
