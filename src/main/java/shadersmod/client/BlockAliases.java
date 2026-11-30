package shadersmod.client;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.MatchBlock;
import optifine.PropertiesOrdered;
import optifine.Reflector;
import optifine.ReflectorForge;
import optifine.StrUtils;
import shadersmod.client.BlockAlias;
import shadersmod.client.IShaderPack;
import shadersmod.client.Shaders;

public class BlockAliases {
   private static BlockAlias[][] blockAliases = (BlockAlias[][])null;
   private static boolean updateOnResourcesReloaded;

   public static int getMappedBlockId(int i, int j) {
      if(blockAliases == null) {
         return i;
      } else if(i >= 0 && i < blockAliases.length) {
         BlockAlias[] ablockalias = blockAliases[i];
         if(ablockalias == null) {
            return i;
         } else {
            for(int k = 0; k < ablockalias.length; ++k) {
               BlockAlias blockalias = ablockalias[k];
               if(blockalias.matches(i, j)) {
                  return blockalias.getBlockId();
               }
            }

            return i;
         }
      } else {
         return i;
      }
   }

   public static void resourcesReloaded() {
      if(updateOnResourcesReloaded) {
         updateOnResourcesReloaded = false;
         update(Shaders.shaderPack);
      }
   }

   public static void update(IShaderPack ishaderpack) {
      reset();
      if(ishaderpack != null) {
         if(Reflector.Loader_getActiveModList.exists() && Minecraft.getMinecraft().getResourcePackRepository() == null) {
            Config.dbg("[Shaders] Delayed loading of block mappings after resources are loaded");
            updateOnResourcesReloaded = true;
         } else {
            ArrayList arraylist = new ArrayList();
            String s = "/shaders/block.properties";
            InputStream inputstream = ishaderpack.getResourceAsStream(s);
            if(inputstream != null) {
               loadBlockAliases(inputstream, s, arraylist);
            }

            loadModBlockAliases(arraylist);
            if(arraylist.size() > 0) {
               blockAliases = toArrays(arraylist);
            }
         }
      }
   }

   private static void loadModBlockAliases(List<List<BlockAlias>> list) {
      String[] astring = ReflectorForge.getForgeModIds();

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];

         try {
            ResourceLocation resourcelocation = new ResourceLocation(s, "shaders/block.properties");
            InputStream inputstream = Config.getResourceStream(resourcelocation);
            loadBlockAliases(inputstream, resourcelocation.toString(), list);
         } catch (IOException var6) {
            ;
         }
      }

   }

   private static void loadBlockAliases(InputStream inputstream, String s, List<List<BlockAlias>> list) {
      if(inputstream != null) {
         try {
            PropertiesOrdered propertiesordered = new PropertiesOrdered();
            propertiesordered.load(inputstream);
            inputstream.close();
            Config.dbg("[Shaders] Parsing block mappings: " + s);
            ConnectedParser connectedparser = new ConnectedParser("Shaders");

            for(String s1 : (Iterable<String>)(Iterable<?>)propertiesordered.keySet()) {
               String s2 = propertiesordered.getProperty(s1);
               String s3 = "block.";
               if(!s1.startsWith(s3)) {
                  Config.warn("[Shaders] Invalid block ID: " + s1);
               } else {
                  String s4 = StrUtils.removePrefix(s1, s3);
                  int i = Config.parseInt(s4, -1);
                  if(i < 0) {
                     Config.warn("[Shaders] Invalid block ID: " + s1);
                  } else {
                     MatchBlock[] amatchblock = connectedparser.parseMatchBlocks(s2);
                     if(amatchblock != null && amatchblock.length >= 1) {
                        BlockAlias blockalias = new BlockAlias(i, amatchblock);
                        addToList(list, blockalias);
                     } else {
                        Config.warn("[Shaders] Invalid block ID mapping: " + s1 + "=" + s2);
                     }
                  }
               }
            }
         } catch (IOException var14) {
            Config.warn("[Shaders] Error reading: " + s);
         }

      }
   }

   private static void addToList(List<List<BlockAlias>> list, BlockAlias blockalias) {
      int[] aint = blockalias.getMatchBlockIds();

      for(int i = 0; i < aint.length; ++i) {
         int j = aint[i];

         while(j >= list.size()) {
            list.add(null);
         }

         Object object = (List)list.get(j);
         if(object == null) {
            object = new ArrayList();
            list.set(j, (List<BlockAlias>)object);
         }

         BlockAlias blockalias1 = new BlockAlias(blockalias.getBlockId(), blockalias.getMatchBlocks(j));
         ((List)object).add(blockalias1);
      }

   }

   private static BlockAlias[][] toArrays(List<List<BlockAlias>> list) {
      BlockAlias[][] ablockalias = new BlockAlias[list.size()][];

      for(int i = 0; i < ablockalias.length; ++i) {
         List list1 = (List)list.get(i);
         if(list1 != null) {
            ablockalias[i] = (BlockAlias[])((BlockAlias[])list1.toArray(new BlockAlias[list1.size()]));
         }
      }

      return ablockalias;
   }

   public static void reset() {
      blockAliases = (BlockAlias[][])null;
   }
}
