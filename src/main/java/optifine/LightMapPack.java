package optifine;

import net.minecraft.world.World;
import optifine.LightMap;

public class LightMapPack {
   private LightMap lightMap;
   private LightMap lightMapRain;
   private LightMap lightMapThunder;
   private int[] colorBuffer1 = new int[0];
   private int[] colorBuffer2 = new int[0];

   public LightMapPack(LightMap lightmap, LightMap lightmap1, LightMap lightmap2) {
      if(lightmap1 != null || lightmap2 != null) {
         if(lightmap1 == null) {
            lightmap1 = lightmap;
         }

         if(lightmap2 == null) {
            lightmap2 = lightmap1;
         }
      }

      this.lightMap = lightmap;
      this.lightMapRain = lightmap1;
      this.lightMapThunder = lightmap2;
   }

   public boolean updateLightmap(World world, float f, int[] aint, boolean flag, float f1) {
      if(this.lightMapRain == null && this.lightMapThunder == null) {
         return this.lightMap.updateLightmap(world, f, aint, flag);
      } else {
         int i = world.provider.getDimensionId();
         if(i != 1 && i != -1) {
            float f2 = world.getRainStrength(f1);
            float f3 = world.getThunderStrength(f1);
            float f4 = 1.0E-4F;
            boolean flag1 = f2 > f4;
            boolean flag2 = f3 > f4;
            if(!flag1 && !flag2) {
               return this.lightMap.updateLightmap(world, f, aint, flag);
            } else {
               if(f2 > 0.0F) {
                  f3 /= f2;
               }

               float f5 = 1.0F - f2;
               float f6 = f2 - f3;
               if(this.colorBuffer1.length != aint.length) {
                  this.colorBuffer1 = new int[aint.length];
                  this.colorBuffer2 = new int[aint.length];
               }

               int j = 0;
               int[][] aint1 = new int[][]{aint, this.colorBuffer1, this.colorBuffer2};
               float[] afloat = new float[3];
               if(f5 > f4 && this.lightMap.updateLightmap(world, f, aint1[j], flag)) {
                  afloat[j] = f5;
                  ++j;
               }

               if(f6 > f4 && this.lightMapRain != null && this.lightMapRain.updateLightmap(world, f, aint1[j], flag)) {
                  afloat[j] = f6;
                  ++j;
               }

               if(f3 > f4 && this.lightMapThunder != null && this.lightMapThunder.updateLightmap(world, f, aint1[j], flag)) {
                  afloat[j] = f3;
                  ++j;
               }

               return j == 2?this.blend(aint1[0], afloat[0], aint1[1], afloat[1]):(j == 3?this.blend(aint1[0], afloat[0], aint1[1], afloat[1], aint1[2], afloat[2]):true);
            }
         } else {
            return this.lightMap.updateLightmap(world, f, aint, flag);
         }
      }
   }

   private boolean blend(int[] aint, float f, int[] aint1, float f1) {
      if(aint1.length != aint.length) {
         return false;
      } else {
         for(int i = 0; i < aint.length; ++i) {
            int j = aint[i];
            int k = j >> 16 & 255;
            int l = j >> 8 & 255;
            int i1 = j & 255;
            int j1 = aint1[i];
            int k1 = j1 >> 16 & 255;
            int l1 = j1 >> 8 & 255;
            int i2 = j1 & 255;
            int j2 = (int)((float)k * f + (float)k1 * f1);
            int k2 = (int)((float)l * f + (float)l1 * f1);
            int l2 = (int)((float)i1 * f + (float)i2 * f1);
            aint[i] = -16777216 | j2 << 16 | k2 << 8 | l2;
         }

         return true;
      }
   }

   private boolean blend(int[] aint, float f, int[] aint1, float f1, int[] aint2, float f2) {
      if(aint1.length == aint.length && aint2.length == aint.length) {
         for(int i = 0; i < aint.length; ++i) {
            int j = aint[i];
            int k = j >> 16 & 255;
            int l = j >> 8 & 255;
            int i1 = j & 255;
            int j1 = aint1[i];
            int k1 = j1 >> 16 & 255;
            int l1 = j1 >> 8 & 255;
            int i2 = j1 & 255;
            int j2 = aint2[i];
            int k2 = j2 >> 16 & 255;
            int l2 = j2 >> 8 & 255;
            int i3 = j2 & 255;
            int j3 = (int)((float)k * f + (float)k1 * f1 + (float)k2 * f2);
            int k3 = (int)((float)l * f + (float)l1 * f1 + (float)l2 * f2);
            int l3 = (int)((float)i1 * f + (float)i2 * f1 + (float)i3 * f2);
            aint[i] = -16777216 | j3 << 16 | k3 << 8 | l3;
         }

         return true;
      } else {
         return false;
      }
   }
}
