package optifine;

import java.awt.Dimension;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.GLAllocation;
import optifine.Config;
import optifine.TextureUtils;
import org.lwjgl.opengl.GL11;

public class Mipmaps {
   private final String iconName;
   private final int width;
   private final int height;
   private final int[] data;
   private final boolean direct;
   private int[][] mipmapDatas;
   private IntBuffer[] mipmapBuffers;
   private Dimension[] mipmapDimensions;

   public Mipmaps(String s, int i, int j, int[] aint, boolean flag) {
      this.iconName = s;
      this.width = i;
      this.height = j;
      this.data = aint;
      this.direct = flag;
      this.mipmapDimensions = makeMipmapDimensions(i, j, s);
      this.mipmapDatas = generateMipMapData(aint, i, j, this.mipmapDimensions);
      if(flag) {
         this.mipmapBuffers = makeMipmapBuffers(this.mipmapDimensions, this.mipmapDatas);
      }

   }

   public static Dimension[] makeMipmapDimensions(int i, int j, String s) {
      int k = TextureUtils.ceilPowerOfTwo(i);
      int l = TextureUtils.ceilPowerOfTwo(j);
      if(k == i && l == j) {
         ArrayList arraylist = new ArrayList();
         int i1 = k;
         int j1 = l;

         while(true) {
            i1 /= 2;
            j1 /= 2;
            if(i1 <= 0 && j1 <= 0) {
               Dimension[] adimension = (Dimension[])((Dimension[])arraylist.toArray(new Dimension[arraylist.size()]));
               return adimension;
            }

            if(i1 <= 0) {
               i1 = 1;
            }

            if(j1 <= 0) {
               j1 = 1;
            }

            int k1 = i1 * j1 * 4;
            Dimension dimension = new Dimension(i1, j1);
            arraylist.add(dimension);
         }
      } else {
         Config.warn("Mipmaps not possible (power of 2 dimensions needed), texture: " + s + ", dim: " + i + "x" + j);
         return new Dimension[0];
      }
   }

   public static int[][] generateMipMapData(int[] aint, int i, int var2, Dimension[] adimension) {
      int[] aint1 = aint;
      int j = i;
      boolean flag = true;
      int[][] aint2 = new int[adimension.length][];

      for(int k = 0; k < adimension.length; ++k) {
         Dimension dimension = adimension[k];
         int l = dimension.width;
         int i1 = dimension.height;
         int[] aint3 = new int[l * i1];
         aint2[k] = aint3;
         int j1 = k + 1;
         if(flag) {
            for(int k1 = 0; k1 < l; ++k1) {
               for(int l1 = 0; l1 < i1; ++l1) {
                  int i2 = aint1[k1 * 2 + 0 + (l1 * 2 + 0) * j];
                  int j2 = aint1[k1 * 2 + 1 + (l1 * 2 + 0) * j];
                  int k2 = aint1[k1 * 2 + 1 + (l1 * 2 + 1) * j];
                  int l2 = aint1[k1 * 2 + 0 + (l1 * 2 + 1) * j];
                  int i3 = alphaBlend(i2, j2, k2, l2);
                  aint3[k1 + l1 * l] = i3;
               }
            }
         }

         aint1 = aint3;
         j = l;
         if(l <= 1 || i1 <= 1) {
            flag = false;
         }
      }

      return aint2;
   }

   public static int alphaBlend(int i, int j, int k, int l) {
      int i1 = alphaBlend(i, j);
      int j1 = alphaBlend(k, l);
      int k1 = alphaBlend(i1, j1);
      return k1;
   }

   private static int alphaBlend(int i, int j) {
      int k = (i & -16777216) >> 24 & 255;
      int l = (j & -16777216) >> 24 & 255;
      int i1 = (k + l) / 2;
      if(k == 0 && l == 0) {
         k = 1;
         l = 1;
      } else {
         if(k == 0) {
            i = j;
            i1 /= 2;
         }

         if(l == 0) {
            j = i;
            i1 /= 2;
         }
      }

      int j1 = (i >> 16 & 255) * k;
      int k1 = (i >> 8 & 255) * k;
      int l1 = (i & 255) * k;
      int i2 = (j >> 16 & 255) * l;
      int j2 = (j >> 8 & 255) * l;
      int k2 = (j & 255) * l;
      int l2 = (j1 + i2) / (k + l);
      int i3 = (k1 + j2) / (k + l);
      int j3 = (l1 + k2) / (k + l);
      return i1 << 24 | l2 << 16 | i3 << 8 | j3;
   }

   private int averageColor(int i, int j) {
      int k = (i & -16777216) >> 24 & 255;
      int l = (j & -16777216) >> 24 & 255;
      return (k + l >> 1 << 24) + ((i & 16711422) + (j & 16711422) >> 1);
   }

   public static IntBuffer[] makeMipmapBuffers(Dimension[] adimension, int[][] aint) {
      if(adimension == null) {
         return null;
      } else {
         IntBuffer[] aintbuffer = new IntBuffer[adimension.length];

         for(int i = 0; i < adimension.length; ++i) {
            Dimension dimension = adimension[i];
            int j = dimension.width * dimension.height;
            IntBuffer intbuffer = GLAllocation.createDirectIntBuffer(j);
            int[] aint1 = aint[i];
            intbuffer.clear();
            intbuffer.put(aint1);
            intbuffer.clear();
            aintbuffer[i] = intbuffer;
         }

         return aintbuffer;
      }
   }

   public static void allocateMipmapTextures(int i, int j, String s) {
      Dimension[] adimension = makeMipmapDimensions(i, j, s);

      for(int k = 0; k < adimension.length; ++k) {
         Dimension dimension = adimension[k];
         int l = dimension.width;
         int i1 = dimension.height;
         int j1 = k + 1;
         GL11.glTexImage2D(3553, j1, 6408, l, i1, 0, '\u80e1', '\u8367', (IntBuffer)((IntBuffer)null));
      }

   }
}
