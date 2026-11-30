package optifine;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import optifine.ResUtils;
import optifine.TextureAnimation;
import optifine.TextureUtils;

public class TextureAnimations {
   private static TextureAnimation[] textureAnimations = null;

   public static void reset() {
      textureAnimations = null;
   }

   public static void update() {
      textureAnimations = null;
      IResourcePack[] airesourcepack = Config.getResourcePacks();
      textureAnimations = getTextureAnimations(airesourcepack);
      if(Config.isAnimatedTextures()) {
         updateAnimations();
      }

   }

   public static void updateCustomAnimations() {
      if(textureAnimations != null) {
         if(Config.isAnimatedTextures()) {
            updateAnimations();
         }
      }
   }

   public static void updateAnimations() {
      if(textureAnimations != null) {
         for(int i = 0; i < textureAnimations.length; ++i) {
            TextureAnimation textureanimation = textureAnimations[i];
            textureanimation.updateTexture();
         }

      }
   }

   public static TextureAnimation[] getTextureAnimations(IResourcePack[] airesourcepack) {
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < airesourcepack.length; ++i) {
         IResourcePack iresourcepack = airesourcepack[i];
         TextureAnimation[] atextureanimation = getTextureAnimations(iresourcepack);
         if(atextureanimation != null) {
            arraylist.addAll(Arrays.asList(atextureanimation));
         }
      }

      TextureAnimation[] atextureanimation1 = (TextureAnimation[])((TextureAnimation[])arraylist.toArray(new TextureAnimation[arraylist.size()]));
      return atextureanimation1;
   }

   public static TextureAnimation[] getTextureAnimations(IResourcePack iresourcepack) {
      String[] astring = ResUtils.collectFiles(iresourcepack, (String)"mcpatcher/anim/", (String)".properties", (String[])null);
      if(astring.length <= 0) {
         return null;
      } else {
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < astring.length; ++i) {
            String s = astring[i];
            Config.dbg("Texture animation: " + s);

            try {
               ResourceLocation resourcelocation = new ResourceLocation(s);
               InputStream inputstream = iresourcepack.getInputStream(resourcelocation);
               Properties properties = new Properties();
               properties.load(inputstream);
               TextureAnimation textureanimation = makeTextureAnimation(properties, resourcelocation);
               if(textureanimation != null) {
                  ResourceLocation resourcelocation1 = new ResourceLocation(textureanimation.getDstTex());
                  if(Config.getDefiningResourcePack(resourcelocation1) != iresourcepack) {
                     Config.dbg("Skipped: " + s + ", target texture not loaded from same resource pack");
                  } else {
                     arraylist.add(textureanimation);
                  }
               }
            } catch (FileNotFoundException filenotfoundexception) {
               Config.warn("File not found: " + filenotfoundexception.getMessage());
            } catch (IOException ioexception) {
               ioexception.printStackTrace();
            }
         }

         TextureAnimation[] atextureanimation = (TextureAnimation[])((TextureAnimation[])arraylist.toArray(new TextureAnimation[arraylist.size()]));
         return atextureanimation;
      }
   }

   public static TextureAnimation makeTextureAnimation(Properties properties, ResourceLocation resourcelocation) {
      String s = properties.getProperty("from");
      String s1 = properties.getProperty("to");
      int i = Config.parseInt(properties.getProperty("x"), -1);
      int j = Config.parseInt(properties.getProperty("y"), -1);
      int k = Config.parseInt(properties.getProperty("w"), -1);
      int l = Config.parseInt(properties.getProperty("h"), -1);
      if(s != null && s1 != null) {
         if(i >= 0 && j >= 0 && k >= 0 && l >= 0) {
            s = s.trim();
            s1 = s1.trim();
            String s2 = TextureUtils.getBasePath(resourcelocation.getResourcePath());
            s = TextureUtils.fixResourcePath(s, s2);
            s1 = TextureUtils.fixResourcePath(s1, s2);
            byte[] abyte = getCustomTextureData(s, k);
            if(abyte == null) {
               Config.warn("TextureAnimation: Source texture not found: " + s1);
               return null;
            } else {
               int i1 = abyte.length / 4;
               int j1 = i1 / (k * l);
               int k1 = j1 * k * l;
               if(i1 != k1) {
                  Config.warn("TextureAnimation: Source texture has invalid number of frames: " + s + ", frames: " + (float)i1 / (float)(k * l));
                  return null;
               } else {
                  ResourceLocation resourcelocation1 = new ResourceLocation(s1);

                  try {
                     InputStream inputstream = Config.getResourceStream(resourcelocation1);
                     if(inputstream == null) {
                        Config.warn("TextureAnimation: Target texture not found: " + s1);
                        return null;
                     } else {
                        BufferedImage bufferedimage = readTextureImage(inputstream);
                        if(i + k <= bufferedimage.getWidth() && j + l <= bufferedimage.getHeight()) {
                           TextureAnimation textureanimation = new TextureAnimation(s, abyte, s1, resourcelocation1, i, j, k, l, properties, 1);
                           return textureanimation;
                        } else {
                           Config.warn("TextureAnimation: Animation coordinates are outside the target texture: " + s1);
                           return null;
                        }
                     }
                  } catch (IOException var17) {
                     Config.warn("TextureAnimation: Target texture not found: " + s1);
                     return null;
                  }
               }
            }
         } else {
            Config.warn("TextureAnimation: Invalid coordinates");
            return null;
         }
      } else {
         Config.warn("TextureAnimation: Source or target texture not specified");
         return null;
      }
   }

   public static byte[] getCustomTextureData(String s, int i) {
      byte[] abyte = loadImage(s, i);
      if(abyte == null) {
         abyte = loadImage("/anim" + s, i);
      }

      return abyte;
   }

   private static byte[] loadImage(String s, int i) {
      GameSettings gamesettings = Config.getGameSettings();

      try {
         ResourceLocation resourcelocation = new ResourceLocation(s);
         InputStream inputstream = Config.getResourceStream(resourcelocation);
         if(inputstream == null) {
            return null;
         } else {
            BufferedImage bufferedimage = readTextureImage(inputstream);
            inputstream.close();
            if(bufferedimage == null) {
               return null;
            } else {
               if(i > 0 && bufferedimage.getWidth() != i) {
                  double d0 = (double)(bufferedimage.getHeight() / bufferedimage.getWidth());
                  int k = (int)((double)i * d0);
                  bufferedimage = scaleBufferedImage(bufferedimage, i, k);
               }

               int l2 = bufferedimage.getWidth();
               int j = bufferedimage.getHeight();
               int[] aint = new int[l2 * j];
               byte[] abyte = new byte[l2 * j * 4];
               bufferedimage.getRGB(0, 0, l2, j, aint, 0, l2);

               for(int l = 0; l < aint.length; ++l) {
                  int i1 = aint[l] >> 24 & 255;
                  int j1 = aint[l] >> 16 & 255;
                  int k1 = aint[l] >> 8 & 255;
                  int l1 = aint[l] & 255;
                  if(gamesettings != null && gamesettings.anaglyph) {
                     int i2 = (j1 * 30 + k1 * 59 + l1 * 11) / 100;
                     int j2 = (j1 * 30 + k1 * 70) / 100;
                     int k2 = (j1 * 30 + l1 * 70) / 100;
                     j1 = i2;
                     k1 = j2;
                     l1 = k2;
                  }

                  abyte[l * 4 + 0] = (byte)j1;
                  abyte[l * 4 + 1] = (byte)k1;
                  abyte[l * 4 + 2] = (byte)l1;
                  abyte[l * 4 + 3] = (byte)i1;
               }

               return abyte;
            }
         }
      } catch (FileNotFoundException var18) {
         return null;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   private static BufferedImage readTextureImage(InputStream inputstream) throws IOException {
      BufferedImage bufferedimage = ImageIO.read(inputstream);
      inputstream.close();
      return bufferedimage;
   }

   public static BufferedImage scaleBufferedImage(BufferedImage bufferedimage, int i, int j) {
      BufferedImage bufferedimage1 = new BufferedImage(i, j, 2);
      Graphics2D graphics2d = bufferedimage1.createGraphics();
      graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      graphics2d.drawImage(bufferedimage, 0, 0, i, j, (ImageObserver)null);
      return bufferedimage1;
   }
}
