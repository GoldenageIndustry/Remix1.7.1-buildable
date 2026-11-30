package optifine;

import net.minecraft.world.World;
import optifine.Config;
import optifine.CustomColormap;

public class LightMap {
   private CustomColormap lightMapRgb = null;
   private float[][] sunRgbs = new float[16][3];
   private float[][] torchRgbs = new float[16][3];

   public LightMap(CustomColormap customcolormap) {
      this.lightMapRgb = customcolormap;
   }

   public CustomColormap getColormap() {
      return this.lightMapRgb;
   }

   public boolean updateLightmap(World world, float f, int[] aint, boolean flag) {
      if(this.lightMapRgb == null) {
         return false;
      } else {
         int i = this.lightMapRgb.getHeight();
         if(flag && i < 64) {
            return false;
         } else {
            int j = this.lightMapRgb.getWidth();
            if(j < 16) {
               warn("Invalid lightmap width: " + j);
               this.lightMapRgb = null;
               return false;
            } else {
               int k = 0;
               if(flag) {
                  k = j * 16 * 2;
               }

               float f1 = 1.1666666F * (world.getSunBrightness(1.0F) - 0.2F);
               if(world.getLastLightningBolt() > 0) {
                  f1 = 1.0F;
               }

               f1 = Config.limitTo1(f1);
               float f2 = f1 * (float)(j - 1);
               float f3 = Config.limitTo1(f + 0.5F) * (float)(j - 1);
               float f4 = Config.limitTo1(Config.getGameSettings().gammaSetting);
               boolean flag1 = f4 > 1.0E-4F;
               float[][] afloat = this.lightMapRgb.getColorsRgb();
               this.getLightMapColumn(afloat, f2, k, j, this.sunRgbs);
               this.getLightMapColumn(afloat, f3, k + 16 * j, j, this.torchRgbs);
               float[] afloat1 = new float[3];

               for(int l = 0; l < 16; ++l) {
                  for(int i1 = 0; i1 < 16; ++i1) {
                     for(int j1 = 0; j1 < 3; ++j1) {
                        float f5 = Config.limitTo1(this.sunRgbs[l][j1] + this.torchRgbs[i1][j1]);
                        if(flag1) {
                           float f6 = 1.0F - f5;
                           f6 = 1.0F - f6 * f6 * f6 * f6;
                           f5 = f4 * f6 + (1.0F - f4) * f5;
                        }

                        afloat1[j1] = f5;
                     }

                     int k1 = (int)(afloat1[0] * 255.0F);
                     int l1 = (int)(afloat1[1] * 255.0F);
                     int i2 = (int)(afloat1[2] * 255.0F);
                     aint[l * 16 + i1] = -16777216 | k1 << 16 | l1 << 8 | i2;
                  }
               }

               return true;
            }
         }
      }
   }

   private void getLightMapColumn(float[][] afloat, float f, int i, int j, float[][] afloat1) {
      int k = (int)Math.floor((double)f);
      int l = (int)Math.ceil((double)f);
      if(k == l) {
         for(int k1 = 0; k1 < 16; ++k1) {
            float[] afloat5 = afloat[i + k1 * j + k];
            float[] afloat6 = afloat1[k1];

            for(int l1 = 0; l1 < 3; ++l1) {
               afloat6[l1] = afloat5[l1];
            }
         }

      } else {
         float f1 = 1.0F - (f - (float)k);
         float f2 = 1.0F - ((float)l - f);

         for(int i1 = 0; i1 < 16; ++i1) {
            float[] afloat2 = afloat[i + i1 * j + k];
            float[] afloat3 = afloat[i + i1 * j + l];
            float[] afloat4 = afloat1[i1];

            for(int j1 = 0; j1 < 3; ++j1) {
               afloat4[j1] = afloat2[j1] * f1 + afloat3[j1] * f2;
            }
         }

      }
   }

   private static void dbg(String s) {
      Config.dbg("CustomColors: " + s);
   }

   private static void warn(String s) {
      Config.warn("CustomColors: " + s);
   }
}
