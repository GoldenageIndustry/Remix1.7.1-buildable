package optifine;

import net.minecraft.block.state.BlockStateBase;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.MatchBlock;

public class Matches {
   public static boolean block(BlockStateBase blockstatebase, MatchBlock[] amatchblock) {
      if(amatchblock == null) {
         return true;
      } else {
         for(int i = 0; i < amatchblock.length; ++i) {
            MatchBlock matchblock = amatchblock[i];
            if(matchblock.matches(blockstatebase)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean block(int i, int j, MatchBlock[] amatchblock) {
      if(amatchblock == null) {
         return true;
      } else {
         for(int k = 0; k < amatchblock.length; ++k) {
            MatchBlock matchblock = amatchblock[k];
            if(matchblock.matches(i, j)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean blockId(int i, MatchBlock[] amatchblock) {
      if(amatchblock == null) {
         return true;
      } else {
         for(int j = 0; j < amatchblock.length; ++j) {
            MatchBlock matchblock = amatchblock[j];
            if(matchblock.getBlockId() == i) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean metadata(int i, int[] aint) {
      if(aint == null) {
         return true;
      } else {
         for(int j = 0; j < aint.length; ++j) {
            if(aint[j] == i) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean sprite(TextureAtlasSprite textureatlassprite, TextureAtlasSprite[] atextureatlassprite) {
      if(atextureatlassprite == null) {
         return true;
      } else {
         for(int i = 0; i < atextureatlassprite.length; ++i) {
            if(atextureatlassprite[i] == textureatlassprite) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean biome(BiomeGenBase biomegenbase, BiomeGenBase[] abiomegenbase) {
      if(abiomegenbase == null) {
         return true;
      } else {
         for(int i = 0; i < abiomegenbase.length; ++i) {
            if(abiomegenbase[i] == biomegenbase) {
               return true;
            }
         }

         return false;
      }
   }
}
