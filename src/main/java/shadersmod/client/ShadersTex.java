package shadersmod.client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import shadersmod.client.MultiTexID;
import shadersmod.client.Shaders;
import shadersmod.common.SMCLog;

public class ShadersTex {
   public static final int initialBufferSize = 1048576;
   public static ByteBuffer byteBuffer = BufferUtils.createByteBuffer(4194304);
   public static IntBuffer intBuffer = byteBuffer.asIntBuffer();
   public static int[] intArray = new int[1048576];
   public static final int defBaseTexColor = 0;
   public static final int defNormTexColor = -8421377;
   public static final int defSpecTexColor = 0;
   public static Map<Integer, MultiTexID> multiTexMap = new HashMap();
   public static TextureMap updatingTextureMap = null;
   public static TextureAtlasSprite updatingSprite = null;
   public static MultiTexID updatingTex = null;
   public static MultiTexID boundTex = null;
   public static int updatingPage = 0;
   public static String iconName = null;
   public static IResourceManager resManager = null;
   static ResourceLocation resLocation = null;
   static int imageSize = 0;

   public static IntBuffer getIntBuffer(int i) {
      if(intBuffer.capacity() < i) {
         int j = roundUpPOT(i);
         byteBuffer = BufferUtils.createByteBuffer(j * 4);
         intBuffer = byteBuffer.asIntBuffer();
      }

      return intBuffer;
   }

   public static int[] getIntArray(int i) {
      if(intArray == null) {
         intArray = new int[1048576];
      }

      if(intArray.length < i) {
         intArray = new int[roundUpPOT(i)];
      }

      return intArray;
   }

   public static int roundUpPOT(int i) {
      int j = i - 1;
      j = j | j >> 1;
      j = j | j >> 2;
      j = j | j >> 4;
      j = j | j >> 8;
      j = j | j >> 16;
      return j + 1;
   }

   public static int log2(int i) {
      int j = 0;
      if((i & -65536) != 0) {
         j += 16;
         i >>= 16;
      }

      if((i & '\uff00') != 0) {
         j += 8;
         i >>= 8;
      }

      if((i & 240) != 0) {
         j += 4;
         i >>= 4;
      }

      if((i & 6) != 0) {
         j += 2;
         i >>= 2;
      }

      if((i & 2) != 0) {
         ++j;
      }

      return j;
   }

   public static IntBuffer fillIntBuffer(int i, int j) {
      int[] aint = getIntArray(i);
      IntBuffer intbuffer = getIntBuffer(i);
      Arrays.fill((int[])intArray, 0, i, (int)j);
      intBuffer.put(intArray, 0, i);
      return intBuffer;
   }

   public static int[] createAIntImage(int i) {
      int[] aint = new int[i * 3];
      Arrays.fill((int[])aint, 0, i, (int)0);
      Arrays.fill(aint, i, i * 2, -8421377);
      Arrays.fill((int[])aint, i * 2, i * 3, (int)0);
      return aint;
   }

   public static int[] createAIntImage(int i, int j) {
      int[] aint = new int[i * 3];
      Arrays.fill((int[])aint, 0, i, (int)j);
      Arrays.fill(aint, i, i * 2, -8421377);
      Arrays.fill((int[])aint, i * 2, i * 3, (int)0);
      return aint;
   }

   public static MultiTexID getMultiTexID(AbstractTexture abstracttexture) {
      MultiTexID multitexid = abstracttexture.multiTex;
      if(multitexid == null) {
         int i = abstracttexture.getGlTextureId();
         multitexid = (MultiTexID)multiTexMap.get(Integer.valueOf(i));
         if(multitexid == null) {
            multitexid = new MultiTexID(i, GL11.glGenTextures(), GL11.glGenTextures());
            multiTexMap.put(Integer.valueOf(i), multitexid);
         }

         abstracttexture.multiTex = multitexid;
      }

      return multitexid;
   }

   public static void deleteTextures(AbstractTexture abstracttexture, int i) {
      MultiTexID multitexid = abstracttexture.multiTex;
      if(multitexid != null) {
         abstracttexture.multiTex = null;
         multiTexMap.remove(Integer.valueOf(multitexid.base));
         GlStateManager.deleteTexture(multitexid.norm);
         GlStateManager.deleteTexture(multitexid.spec);
         if(multitexid.base != i) {
            SMCLog.warning("Error : MultiTexID.base mismatch: " + multitexid.base + ", texid: " + i);
            GlStateManager.deleteTexture(multitexid.base);
         }
      }

   }

   public static void bindNSTextures(int i, int j) {
      if(Shaders.isRenderingWorld && GlStateManager.getActiveTextureUnit() == '\u84c0') {
         GlStateManager.setActiveTexture('\u84c2');
         GlStateManager.bindTexture(i);
         GlStateManager.setActiveTexture('\u84c3');
         GlStateManager.bindTexture(j);
         GlStateManager.setActiveTexture('\u84c0');
      }

   }

   public static void bindNSTextures(MultiTexID multitexid) {
      bindNSTextures(multitexid.norm, multitexid.spec);
   }

   public static void bindTextures(int i, int j, int k) {
      if(Shaders.isRenderingWorld && GlStateManager.getActiveTextureUnit() == '\u84c0') {
         GlStateManager.setActiveTexture('\u84c2');
         GlStateManager.bindTexture(j);
         GlStateManager.setActiveTexture('\u84c3');
         GlStateManager.bindTexture(k);
         GlStateManager.setActiveTexture('\u84c0');
      }

      GlStateManager.bindTexture(i);
   }

   public static void bindTextures(MultiTexID multitexid) {
      boundTex = multitexid;
      if(Shaders.isRenderingWorld && GlStateManager.getActiveTextureUnit() == '\u84c0') {
         if(Shaders.configNormalMap) {
            GlStateManager.setActiveTexture('\u84c2');
            GlStateManager.bindTexture(multitexid.norm);
         }

         if(Shaders.configSpecularMap) {
            GlStateManager.setActiveTexture('\u84c3');
            GlStateManager.bindTexture(multitexid.spec);
         }

         GlStateManager.setActiveTexture('\u84c0');
      }

      GlStateManager.bindTexture(multitexid.base);
   }

   public static void bindTexture(ITextureObject itextureobject) {
      int i = itextureobject.getGlTextureId();
      if(itextureobject instanceof TextureMap) {
         Shaders.atlasSizeX = ((TextureMap)itextureobject).atlasWidth;
         Shaders.atlasSizeY = ((TextureMap)itextureobject).atlasHeight;
         bindTextures(itextureobject.getMultiTexID());
      } else {
         Shaders.atlasSizeX = 0;
         Shaders.atlasSizeY = 0;
         bindTextures(itextureobject.getMultiTexID());
      }

   }

   public static void bindTextureMapForUpdateAndRender(TextureManager texturemanager, ResourceLocation resourcelocation) {
      TextureMap texturemap = (TextureMap)texturemanager.getTexture(resourcelocation);
      Shaders.atlasSizeX = texturemap.atlasWidth;
      Shaders.atlasSizeY = texturemap.atlasHeight;
      bindTextures(updatingTex = texturemap.getMultiTexID());
   }

   public static void bindTextures(int i) {
      MultiTexID multitexid = (MultiTexID)multiTexMap.get(Integer.valueOf(i));
      bindTextures(multitexid);
   }

   public static void initDynamicTexture(int var0, int i, int j, DynamicTexture dynamictexture) {
      MultiTexID multitexid = dynamictexture.getMultiTexID();
      int[] aint = dynamictexture.getTextureData();
      int k = i * j;
      Arrays.fill(aint, k, k * 2, -8421377);
      Arrays.fill((int[])aint, k * 2, k * 3, (int)0);
      TextureUtil.allocateTexture(multitexid.base, i, j);
      TextureUtil.setTextureBlurMipmap(false, false);
      TextureUtil.setTextureClamped(false);
      TextureUtil.allocateTexture(multitexid.norm, i, j);
      TextureUtil.setTextureBlurMipmap(false, false);
      TextureUtil.setTextureClamped(false);
      TextureUtil.allocateTexture(multitexid.spec, i, j);
      TextureUtil.setTextureBlurMipmap(false, false);
      TextureUtil.setTextureClamped(false);
      GlStateManager.bindTexture(multitexid.base);
   }

   public static void updateDynamicTexture(int var0, int[] aint, int i, int j, DynamicTexture dynamictexture) {
      MultiTexID multitexid = dynamictexture.getMultiTexID();
      GlStateManager.bindTexture(multitexid.base);
      updateDynTexSubImage1(aint, i, j, 0, 0, 0);
      GlStateManager.bindTexture(multitexid.norm);
      updateDynTexSubImage1(aint, i, j, 0, 0, 1);
      GlStateManager.bindTexture(multitexid.spec);
      updateDynTexSubImage1(aint, i, j, 0, 0, 2);
      GlStateManager.bindTexture(multitexid.base);
   }

   public static void updateDynTexSubImage1(int[] aint, int i, int j, int k, int l, int i1) {
      int j1 = i * j;
      IntBuffer intbuffer = getIntBuffer(j1);
      intbuffer.clear();
      int k1 = i1 * j1;
      if(aint.length >= k1 + j1) {
         intbuffer.put(aint, k1, j1).position(0).limit(j1);
         GL11.glTexSubImage2D(3553, 0, k, l, i, j, '\u80e1', '\u8367', (IntBuffer)intbuffer);
         intbuffer.clear();
      }
   }

   public static ITextureObject createDefaultTexture() {
      DynamicTexture dynamictexture = new DynamicTexture(1, 1);
      dynamictexture.getTextureData()[0] = -1;
      dynamictexture.updateDynamicTexture();
      return dynamictexture;
   }

   public static void allocateTextureMap(int i, int j, int k, int l, Stitcher var4, TextureMap texturemap) {
      SMCLog.info("allocateTextureMap " + j + " " + k + " " + l + " ");
      updatingTextureMap = texturemap;
      texturemap.atlasWidth = k;
      texturemap.atlasHeight = l;
      MultiTexID multitexid = getMultiTexID(texturemap);
      updatingTex = multitexid;
      TextureUtil.allocateTextureImpl(multitexid.base, j, k, l);
      if(Shaders.configNormalMap) {
         TextureUtil.allocateTextureImpl(multitexid.norm, j, k, l);
      }

      if(Shaders.configSpecularMap) {
         TextureUtil.allocateTextureImpl(multitexid.spec, j, k, l);
      }

      GlStateManager.bindTexture(i);
   }

   public static TextureAtlasSprite setSprite(TextureAtlasSprite textureatlassprite) {
      updatingSprite = textureatlassprite;
      return textureatlassprite;
   }

   public static String setIconName(String s) {
      iconName = s;
      return s;
   }

   public static void uploadTexSubForLoadAtlas(int[][] aint, int i, int j, int k, int l, boolean flag, boolean flag1) {
      TextureUtil.uploadTextureMipmap(aint, i, j, k, l, flag, flag1);
      boolean flag2 = false;
      if(Shaders.configNormalMap) {
         int[][] aint1 = readImageAndMipmaps(iconName + "_n", i, j, aint.length, flag2, -8421377);
         GlStateManager.bindTexture(updatingTex.norm);
         TextureUtil.uploadTextureMipmap(aint1, i, j, k, l, flag, flag1);
      }

      if(Shaders.configSpecularMap) {
         int[][] aint2 = readImageAndMipmaps(iconName + "_s", i, j, aint.length, flag2, 0);
         GlStateManager.bindTexture(updatingTex.spec);
         TextureUtil.uploadTextureMipmap(aint2, i, j, k, l, flag, flag1);
      }

      GlStateManager.bindTexture(updatingTex.base);
   }

   public static int[][] readImageAndMipmaps(String s, int i, int j, int k, boolean flag, int l) {
      int[][] aint = new int[k][];
      int[] aint1;
      aint[0] = aint1 = new int[i * j];
      boolean flag1 = false;
      BufferedImage bufferedimage = readImage(updatingTextureMap.completeResourceLocation(new ResourceLocation(s), 0));
      if(bufferedimage != null) {
         int i1 = bufferedimage.getWidth();
         int j1 = bufferedimage.getHeight();
         if(i1 + (flag?16:0) == i) {
            flag1 = true;
            bufferedimage.getRGB(0, 0, i1, i1, aint1, 0, i1);
         }
      }

      if(!flag1) {
         Arrays.fill(aint1, l);
      }

      GlStateManager.bindTexture(updatingTex.spec);
      aint = genMipmapsSimple(aint.length - 1, i, aint);
      return aint;
   }

   public static BufferedImage readImage(ResourceLocation resourcelocation) {
      try {
         if(!Config.hasResource(resourcelocation)) {
            return null;
         } else {
            InputStream inputstream = Config.getResourceStream(resourcelocation);
            if(inputstream == null) {
               return null;
            } else {
               BufferedImage bufferedimage = ImageIO.read(inputstream);
               inputstream.close();
               return bufferedimage;
            }
         }
      } catch (IOException var3) {
         return null;
      }
   }

   public static int[][] genMipmapsSimple(int i, int j, int[][] aint) {
      for(int k = 1; k <= i; ++k) {
         if(aint[k] == null) {
            int l = j >> k;
            int i1 = l * 2;
            int[] aint1 = aint[k - 1];
            int[] aint2 = aint[k] = new int[l * l];

            for(int k1 = 0; k1 < l; ++k1) {
               for(int j1 = 0; j1 < l; ++j1) {
                  int l1 = k1 * 2 * i1 + j1 * 2;
                  aint2[k1 * l + j1] = blend4Simple(aint1[l1], aint1[l1 + 1], aint1[l1 + i1], aint1[l1 + i1 + 1]);
               }
            }
         }
      }

      return aint;
   }

   public static void uploadTexSub(int[][] aint, int i, int j, int k, int l, boolean flag, boolean flag1) {
      TextureUtil.uploadTextureMipmap(aint, i, j, k, l, flag, flag1);
      if(Shaders.configNormalMap || Shaders.configSpecularMap) {
         if(Shaders.configNormalMap) {
            GlStateManager.bindTexture(updatingTex.norm);
            uploadTexSub1(aint, i, j, k, l, 1);
         }

         if(Shaders.configSpecularMap) {
            GlStateManager.bindTexture(updatingTex.spec);
            uploadTexSub1(aint, i, j, k, l, 2);
         }

         GlStateManager.bindTexture(updatingTex.base);
      }

   }

   public static void uploadTexSub1(int[][] aint, int i, int j, int k, int l, int i1) {
      int j1 = i * j;
      IntBuffer intbuffer = getIntBuffer(j1);
      int k1 = aint.length;
      int l1 = 0;
      int i2 = i;
      int j2 = j;
      int k2 = k;

      for(int l2 = l; i2 > 0 && j2 > 0 && l1 < k1; ++l1) {
         int i3 = i2 * j2;
         int[] aint1 = aint[l1];
         intbuffer.clear();
         if(aint1.length >= i3 * (i1 + 1)) {
            intbuffer.put(aint1, i3 * i1, i3).position(0).limit(i3);
            GL11.glTexSubImage2D(3553, l1, k2, l2, i2, j2, '\u80e1', '\u8367', (IntBuffer)intbuffer);
         }

         i2 >>= 1;
         j2 >>= 1;
         k2 >>= 1;
         l2 >>= 1;
      }

      intbuffer.clear();
   }

   public static int blend4Alpha(int i, int j, int k, int l) {
      int i1 = i >>> 24 & 255;
      int j1 = j >>> 24 & 255;
      int k1 = k >>> 24 & 255;
      int l1 = l >>> 24 & 255;
      int i2 = i1 + j1 + k1 + l1;
      int j2 = (i2 + 2) / 4;
      int k2;
      if(i2 != 0) {
         k2 = i2;
      } else {
         k2 = 4;
         i1 = 1;
         j1 = 1;
         k1 = 1;
         l1 = 1;
      }

      int l2 = (k2 + 1) / 2;
      int i3 = j2 << 24 | ((i >>> 16 & 255) * i1 + (j >>> 16 & 255) * j1 + (k >>> 16 & 255) * k1 + (l >>> 16 & 255) * l1 + l2) / k2 << 16 | ((i >>> 8 & 255) * i1 + (j >>> 8 & 255) * j1 + (k >>> 8 & 255) * k1 + (l >>> 8 & 255) * l1 + l2) / k2 << 8 | ((i >>> 0 & 255) * i1 + (j >>> 0 & 255) * j1 + (k >>> 0 & 255) * k1 + (l >>> 0 & 255) * l1 + l2) / k2 << 0;
      return i3;
   }

   public static int blend4Simple(int i, int j, int k, int l) {
      int i1 = ((i >>> 24 & 255) + (j >>> 24 & 255) + (k >>> 24 & 255) + (l >>> 24 & 255) + 2) / 4 << 24 | ((i >>> 16 & 255) + (j >>> 16 & 255) + (k >>> 16 & 255) + (l >>> 16 & 255) + 2) / 4 << 16 | ((i >>> 8 & 255) + (j >>> 8 & 255) + (k >>> 8 & 255) + (l >>> 8 & 255) + 2) / 4 << 8 | ((i >>> 0 & 255) + (j >>> 0 & 255) + (k >>> 0 & 255) + (l >>> 0 & 255) + 2) / 4 << 0;
      return i1;
   }

   public static void genMipmapAlpha(int[] aint, int i, int j, int k) {
      Math.min(j, k);
      int j2 = i;
      int j1 = j;
      int l1 = k;
      int i2 = 0;
      int i1 = 0;
      int k1 = 0;

      int l;
      for(l = 0; j1 > 1 && l1 > 1; j2 = i2) {
         i2 = j2 + j1 * l1;
         i1 = j1 / 2;
         k1 = l1 / 2;

         for(int k2 = 0; k2 < k1; ++k2) {
            int l2 = i2 + k2 * i1;
            int i3 = j2 + k2 * 2 * j1;

            for(int j3 = 0; j3 < i1; ++j3) {
               aint[l2 + j3] = blend4Alpha(aint[i3 + j3 * 2], aint[i3 + j3 * 2 + 1], aint[i3 + j1 + j3 * 2], aint[i3 + j1 + j3 * 2 + 1]);
            }
         }

         ++l;
         j1 = i1;
         l1 = k1;
      }

      while(l > 0) {
         --l;
         j1 = j >> l;
         l1 = k >> l;
         j2 = i2 - j1 * l1;
         int k3 = j2;

         for(int l3 = 0; l3 < l1; ++l3) {
            for(int i4 = 0; i4 < j1; ++i4) {
               if(aint[k3] == 0) {
                  aint[k3] = aint[i2 + l3 / 2 * i1 + i4 / 2] & 16777215;
               }

               ++k3;
            }
         }

         i2 = j2;
         i1 = j1;
      }

   }

   public static void genMipmapSimple(int[] aint, int i, int j, int k) {
      Math.min(j, k);
      int j2 = i;
      int j1 = j;
      int l1 = k;
      int i2 = 0;
      int i1 = 0;
      int k1 = 0;

      int l;
      for(l = 0; j1 > 1 && l1 > 1; j2 = i2) {
         i2 = j2 + j1 * l1;
         i1 = j1 / 2;
         k1 = l1 / 2;

         for(int k2 = 0; k2 < k1; ++k2) {
            int l2 = i2 + k2 * i1;
            int i3 = j2 + k2 * 2 * j1;

            for(int j3 = 0; j3 < i1; ++j3) {
               aint[l2 + j3] = blend4Simple(aint[i3 + j3 * 2], aint[i3 + j3 * 2 + 1], aint[i3 + j1 + j3 * 2], aint[i3 + j1 + j3 * 2 + 1]);
            }
         }

         ++l;
         j1 = i1;
         l1 = k1;
      }

      while(l > 0) {
         --l;
         j1 = j >> l;
         l1 = k >> l;
         j2 = i2 - j1 * l1;
         int k3 = j2;

         for(int l3 = 0; l3 < l1; ++l3) {
            for(int i4 = 0; i4 < j1; ++i4) {
               if(aint[k3] == 0) {
                  aint[k3] = aint[i2 + l3 / 2 * i1 + i4 / 2] & 16777215;
               }

               ++k3;
            }
         }

         i2 = j2;
         i1 = j1;
      }

   }

   public static boolean isSemiTransparent(int[] aint, int i, int j) {
      int k = i * j;
      if(aint[0] >>> 24 == 255 && aint[k - 1] == 0) {
         return true;
      } else {
         for(int l = 0; l < k; ++l) {
            int i1 = aint[l] >>> 24;
            if(i1 != 0 && i1 != 255) {
               return true;
            }
         }

         return false;
      }
   }

   public static void updateSubTex1(int[] var0, int i, int j, int k, int l) {
      int i1 = 0;
      int j1 = i;
      int k1 = j;
      int l1 = k;

      for(int i2 = l; j1 > 0 && k1 > 0; i2 /= 2) {
         GL11.glCopyTexSubImage2D(3553, i1, l1, i2, 0, 0, j1, k1);
         ++i1;
         j1 /= 2;
         k1 /= 2;
         l1 /= 2;
      }

   }

   public static void setupTexture(MultiTexID multitexid, int[] aint, int i, int j, boolean flag, boolean flag1) {
      int k = flag?9729:9728;
      int l = flag1?10496:10497;
      int i1 = i * j;
      IntBuffer intbuffer = getIntBuffer(i1);
      intbuffer.clear();
      intbuffer.put(aint, 0, i1).position(0).limit(i1);
      GlStateManager.bindTexture(multitexid.base);
      GL11.glTexImage2D(3553, 0, 6408, i, j, 0, '\u80e1', '\u8367', (IntBuffer)intbuffer);
      GL11.glTexParameteri(3553, 10241, k);
      GL11.glTexParameteri(3553, 10240, k);
      GL11.glTexParameteri(3553, 10242, l);
      GL11.glTexParameteri(3553, 10243, l);
      intbuffer.put(aint, i1, i1).position(0).limit(i1);
      GlStateManager.bindTexture(multitexid.norm);
      GL11.glTexImage2D(3553, 0, 6408, i, j, 0, '\u80e1', '\u8367', (IntBuffer)intbuffer);
      GL11.glTexParameteri(3553, 10241, k);
      GL11.glTexParameteri(3553, 10240, k);
      GL11.glTexParameteri(3553, 10242, l);
      GL11.glTexParameteri(3553, 10243, l);
      intbuffer.put(aint, i1 * 2, i1).position(0).limit(i1);
      GlStateManager.bindTexture(multitexid.spec);
      GL11.glTexImage2D(3553, 0, 6408, i, j, 0, '\u80e1', '\u8367', (IntBuffer)intbuffer);
      GL11.glTexParameteri(3553, 10241, k);
      GL11.glTexParameteri(3553, 10240, k);
      GL11.glTexParameteri(3553, 10242, l);
      GL11.glTexParameteri(3553, 10243, l);
      GlStateManager.bindTexture(multitexid.base);
   }

   public static void updateSubImage(MultiTexID multitexid, int[] aint, int i, int j, int k, int l, boolean var6, boolean var7) {
      int i1 = i * j;
      IntBuffer intbuffer = getIntBuffer(i1);
      intbuffer.clear();
      intbuffer.put(aint, 0, i1);
      intbuffer.position(0).limit(i1);
      GlStateManager.bindTexture(multitexid.base);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, k, l, i, j, '\u80e1', '\u8367', (IntBuffer)intbuffer);
      if(aint.length == i1 * 3) {
         intbuffer.clear();
         intbuffer.put(aint, i1, i1).position(0);
         intbuffer.position(0).limit(i1);
      }

      GlStateManager.bindTexture(multitexid.norm);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, k, l, i, j, '\u80e1', '\u8367', (IntBuffer)intbuffer);
      if(aint.length == i1 * 3) {
         intbuffer.clear();
         intbuffer.put(aint, i1 * 2, i1);
         intbuffer.position(0).limit(i1);
      }

      GlStateManager.bindTexture(multitexid.spec);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, k, l, i, j, '\u80e1', '\u8367', (IntBuffer)intbuffer);
      GlStateManager.setActiveTexture('\u84c0');
   }

   public static ResourceLocation getNSMapLocation(ResourceLocation resourcelocation, String s) {
      String s1 = resourcelocation.getResourcePath();
      String[] astring = s1.split(".png");
      String s2 = astring[0];
      return new ResourceLocation(resourcelocation.getResourceDomain(), s2 + "_" + s + ".png");
   }

   public static void loadNSMap(IResourceManager iresourcemanager, ResourceLocation resourcelocation, int i, int j, int[] aint) {
      if(Shaders.configNormalMap) {
         loadNSMap1(iresourcemanager, getNSMapLocation(resourcelocation, "n"), i, j, aint, i * j, -8421377);
      }

      if(Shaders.configSpecularMap) {
         loadNSMap1(iresourcemanager, getNSMapLocation(resourcelocation, "s"), i, j, aint, i * j * 2, 0);
      }

   }

   public static void loadNSMap1(IResourceManager iresourcemanager, ResourceLocation resourcelocation, int i, int j, int[] aint, int k, int l) {
      boolean flag = false;

      try {
         IResource iresource = iresourcemanager.getResource(resourcelocation);
         BufferedImage bufferedimage = ImageIO.read(iresource.getInputStream());
         if(bufferedimage != null && bufferedimage.getWidth() == i && bufferedimage.getHeight() == j) {
            bufferedimage.getRGB(0, 0, i, j, aint, k, i);
            flag = true;
         }
      } catch (IOException var10) {
         ;
      }

      if(!flag) {
         Arrays.fill(aint, k, k + i * j, l);
      }

   }

   public static int loadSimpleTexture(int i, BufferedImage bufferedimage, boolean flag, boolean flag1, IResourceManager iresourcemanager, ResourceLocation resourcelocation, MultiTexID multitexid) {
      int j = bufferedimage.getWidth();
      int k = bufferedimage.getHeight();
      int l = j * k;
      int[] aint = getIntArray(l * 3);
      bufferedimage.getRGB(0, 0, j, k, aint, 0, j);
      loadNSMap(iresourcemanager, resourcelocation, j, k, aint);
      setupTexture(multitexid, aint, j, k, flag, flag1);
      return i;
   }

   public static void mergeImage(int[] var0, int var1, int var2, int var3) {
   }

   public static int blendColor(int i, int j, int k) {
      int l = 255 - k;
      return ((i >>> 24 & 255) * k + (j >>> 24 & 255) * l) / 255 << 24 | ((i >>> 16 & 255) * k + (j >>> 16 & 255) * l) / 255 << 16 | ((i >>> 8 & 255) * k + (j >>> 8 & 255) * l) / 255 << 8 | ((i >>> 0 & 255) * k + (j >>> 0 & 255) * l) / 255 << 0;
   }

   public static void loadLayeredTexture(LayeredTexture layeredtexture, IResourceManager iresourcemanager, List list) {
      int i = 0;
      int j = 0;
      int k = 0;
      int[] aint = null;

      for(String s : (Iterable<String>)(Iterable<?>)list) {
         if(s != null) {
            try {
               ResourceLocation resourcelocation = new ResourceLocation(s);
               InputStream inputstream = iresourcemanager.getResource(resourcelocation).getInputStream();
               BufferedImage bufferedimage = ImageIO.read(inputstream);
               if(k == 0) {
                  i = bufferedimage.getWidth();
                  j = bufferedimage.getHeight();
                  k = i * j;
                  aint = createAIntImage(k, 0);
               }

               int[] aint1 = getIntArray(k * 3);
               bufferedimage.getRGB(0, 0, i, j, aint1, 0, i);
               loadNSMap(iresourcemanager, resourcelocation, i, j, aint1);

               for(int l = 0; l < k; ++l) {
                  int i1 = aint1[l] >>> 24 & 255;
                  aint[k * 0 + l] = blendColor(aint1[k * 0 + l], aint[k * 0 + l], i1);
                  aint[k * 1 + l] = blendColor(aint1[k * 1 + l], aint[k * 1 + l], i1);
                  aint[k * 2 + l] = blendColor(aint1[k * 2 + l], aint[k * 2 + l], i1);
               }
            } catch (IOException ioexception) {
               ioexception.printStackTrace();
            }
         }
      }

      setupTexture(layeredtexture.getMultiTexID(), aint, i, j, false, false);
   }

   static void updateTextureMinMagFilter() {
      TextureManager texturemanager = Minecraft.getMinecraft().getTextureManager();
      ITextureObject itextureobject = texturemanager.getTexture(TextureMap.locationBlocksTexture);
      if(itextureobject != null) {
         MultiTexID multitexid = itextureobject.getMultiTexID();
         GlStateManager.bindTexture(multitexid.base);
         GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilB]);
         GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilB]);
         GlStateManager.bindTexture(multitexid.norm);
         GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilN]);
         GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilN]);
         GlStateManager.bindTexture(multitexid.spec);
         GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilS]);
         GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilS]);
         GlStateManager.bindTexture(0);
      }

   }

   public static IResource loadResource(IResourceManager iresourcemanager, ResourceLocation resourcelocation) throws IOException {
      resManager = iresourcemanager;
      resLocation = resourcelocation;
      return iresourcemanager.getResource(resourcelocation);
   }

   public static int[] loadAtlasSprite(BufferedImage bufferedimage, int i, int j, int k, int l, int[] aint, int i1, int j1) {
      imageSize = k * l;
      bufferedimage.getRGB(i, j, k, l, aint, i1, j1);
      loadNSMap(resManager, resLocation, k, l, aint);
      return aint;
   }

   public static int[][] getFrameTexData(int[][] aint, int i, int j, int k) {
      int l = aint.length;
      int[][] aint1 = new int[l][];

      for(int i1 = 0; i1 < l; ++i1) {
         int[] aint2 = aint[i1];
         if(aint2 != null) {
            int j1 = (i >> i1) * (j >> i1);
            int[] aint3 = new int[j1 * 3];
            aint1[i1] = aint3;
            int k1 = aint2.length / 3;
            int l1 = j1 * k;
            int i2 = 0;
            System.arraycopy(aint2, l1, aint3, i2, j1);
            l1 = l1 + k1;
            i2 = i2 + j1;
            System.arraycopy(aint2, l1, aint3, i2, j1);
            l1 = l1 + k1;
            i2 = i2 + j1;
            System.arraycopy(aint2, l1, aint3, i2, j1);
         }
      }

      return aint1;
   }

   public static int[][] prepareAF(TextureAtlasSprite var0, int[][] aint, int var2, int var3) {
      boolean flag = true;
      return aint;
   }

   public static void fixTransparentColor(TextureAtlasSprite var0, int[] var1) {
   }
}
