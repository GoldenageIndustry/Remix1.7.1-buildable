package optifine;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import optifine.Config;

public class NaturalProperties {
   public int rotation = 1;
   public boolean flip = false;
   private Map[] quadMaps = new Map[8];

   public NaturalProperties(String s) {
      if(s.equals("4")) {
         this.rotation = 4;
      } else if(s.equals("2")) {
         this.rotation = 2;
      } else if(s.equals("F")) {
         this.flip = true;
      } else if(s.equals("4F")) {
         this.rotation = 4;
         this.flip = true;
      } else if(s.equals("2F")) {
         this.rotation = 2;
         this.flip = true;
      } else {
         Config.warn("NaturalTextures: Unknown type: " + s);
      }
   }

   public boolean isValid() {
      return this.rotation != 2 && this.rotation != 4?this.flip:true;
   }

   public synchronized BakedQuad getQuad(BakedQuad bakedquad, int i, boolean flag) {
      int j = i;
      if(flag) {
         j = i | 4;
      }

      if(j > 0 && j < this.quadMaps.length) {
         Object object = this.quadMaps[j];
         if(object == null) {
            object = new IdentityHashMap(1);
            this.quadMaps[j] = (Map)object;
         }

         BakedQuad bakedquad1 = (BakedQuad)((Map)object).get(bakedquad);
         if(bakedquad1 == null) {
            bakedquad1 = this.makeQuad(bakedquad, i, flag);
            ((Map)object).put(bakedquad, bakedquad1);
         }

         return bakedquad1;
      } else {
         return bakedquad;
      }
   }

   private BakedQuad makeQuad(BakedQuad bakedquad, int i, boolean flag) {
      int[] aint = bakedquad.getVertexData();
      int j = bakedquad.getTintIndex();
      EnumFacing enumfacing = bakedquad.getFace();
      TextureAtlasSprite textureatlassprite = bakedquad.getSprite();
      if(!this.isFullSprite(bakedquad)) {
         i = 0;
      }

      aint = this.transformVertexData(aint, i, flag);
      BakedQuad bakedquad1 = new BakedQuad(aint, j, enumfacing, textureatlassprite);
      return bakedquad1;
   }

   private int[] transformVertexData(int[] aint, int i, boolean flag) {
      int[] aint1 = (int[])aint.clone();
      int j = 4 - i;
      if(flag) {
         j += 3;
      }

      j = j % 4;
      int k = aint1.length / 4;

      for(int l = 0; l < 4; ++l) {
         int i1 = l * k;
         int j1 = j * k;
         aint1[j1 + 4] = aint[i1 + 4];
         aint1[j1 + 4 + 1] = aint[i1 + 4 + 1];
         if(flag) {
            --j;
            if(j < 0) {
               j = 3;
            }
         } else {
            ++j;
            if(j > 3) {
               j = 0;
            }
         }
      }

      return aint1;
   }

   private boolean isFullSprite(BakedQuad bakedquad) {
      TextureAtlasSprite textureatlassprite = bakedquad.getSprite();
      float f = textureatlassprite.getMinU();
      float f1 = textureatlassprite.getMaxU();
      float f2 = f1 - f;
      float f3 = f2 / 256.0F;
      float f4 = textureatlassprite.getMinV();
      float f5 = textureatlassprite.getMaxV();
      float f6 = f5 - f4;
      float f7 = f6 / 256.0F;
      int[] aint = bakedquad.getVertexData();
      int i = aint.length / 4;

      for(int j = 0; j < 4; ++j) {
         int k = j * i;
         float f8 = Float.intBitsToFloat(aint[k + 4]);
         float f9 = Float.intBitsToFloat(aint[k + 4 + 1]);
         if(!this.equalsDelta(f8, f, f3) && !this.equalsDelta(f8, f1, f3)) {
            return false;
         }

         if(!this.equalsDelta(f9, f4, f7) && !this.equalsDelta(f9, f5, f7)) {
            return false;
         }
      }

      return true;
   }

   private boolean equalsDelta(float f, float f1, float f2) {
      float f3 = MathHelper.abs(f - f1);
      return f3 < f2;
   }
}
