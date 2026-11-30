package optifine;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import optifine.BetterGrass;
import optifine.BetterSnow;
import optifine.Config;
import optifine.CustomColors;
import optifine.CustomGuis;
import optifine.CustomItems;
import optifine.CustomPanorama;
import optifine.CustomSky;
import optifine.Lang;
import optifine.NaturalTextures;
import optifine.RandomMobs;
import optifine.SmartLeaves;
import optifine.TextureAnimations;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import shadersmod.client.MultiTexID;
import shadersmod.client.Shaders;

public class TextureUtils {
   public static final String texGrassTop = "grass_top";
   public static final String texStone = "stone";
   public static final String texDirt = "dirt";
   public static final String texCoarseDirt = "coarse_dirt";
   public static final String texGrassSide = "grass_side";
   public static final String texStoneslabSide = "stone_slab_side";
   public static final String texStoneslabTop = "stone_slab_top";
   public static final String texBedrock = "bedrock";
   public static final String texSand = "sand";
   public static final String texGravel = "gravel";
   public static final String texLogOak = "log_oak";
   public static final String texLogBigOak = "log_big_oak";
   public static final String texLogAcacia = "log_acacia";
   public static final String texLogSpruce = "log_spruce";
   public static final String texLogBirch = "log_birch";
   public static final String texLogJungle = "log_jungle";
   public static final String texLogOakTop = "log_oak_top";
   public static final String texLogBigOakTop = "log_big_oak_top";
   public static final String texLogAcaciaTop = "log_acacia_top";
   public static final String texLogSpruceTop = "log_spruce_top";
   public static final String texLogBirchTop = "log_birch_top";
   public static final String texLogJungleTop = "log_jungle_top";
   public static final String texLeavesOak = "leaves_oak";
   public static final String texLeavesBigOak = "leaves_big_oak";
   public static final String texLeavesAcacia = "leaves_acacia";
   public static final String texLeavesBirch = "leaves_birch";
   public static final String texLeavesSpuce = "leaves_spruce";
   public static final String texLeavesJungle = "leaves_jungle";
   public static final String texGoldOre = "gold_ore";
   public static final String texIronOre = "iron_ore";
   public static final String texCoalOre = "coal_ore";
   public static final String texObsidian = "obsidian";
   public static final String texGrassSideOverlay = "grass_side_overlay";
   public static final String texSnow = "snow";
   public static final String texGrassSideSnowed = "grass_side_snowed";
   public static final String texMyceliumSide = "mycelium_side";
   public static final String texMyceliumTop = "mycelium_top";
   public static final String texDiamondOre = "diamond_ore";
   public static final String texRedstoneOre = "redstone_ore";
   public static final String texLapisOre = "lapis_ore";
   public static final String texCactusSide = "cactus_side";
   public static final String texClay = "clay";
   public static final String texFarmlandWet = "farmland_wet";
   public static final String texFarmlandDry = "farmland_dry";
   public static final String texNetherrack = "netherrack";
   public static final String texSoulSand = "soul_sand";
   public static final String texGlowstone = "glowstone";
   public static final String texLeavesSpruce = "leaves_spruce";
   public static final String texLeavesSpruceOpaque = "leaves_spruce_opaque";
   public static final String texEndStone = "end_stone";
   public static final String texSandstoneTop = "sandstone_top";
   public static final String texSandstoneBottom = "sandstone_bottom";
   public static final String texRedstoneLampOff = "redstone_lamp_off";
   public static final String texRedstoneLampOn = "redstone_lamp_on";
   public static final String texWaterStill = "water_still";
   public static final String texWaterFlow = "water_flow";
   public static final String texLavaStill = "lava_still";
   public static final String texLavaFlow = "lava_flow";
   public static final String texFireLayer0 = "fire_layer_0";
   public static final String texFireLayer1 = "fire_layer_1";
   public static final String texPortal = "portal";
   public static final String texGlass = "glass";
   public static final String texGlassPaneTop = "glass_pane_top";
   public static final String texCompass = "compass";
   public static final String texClock = "clock";
   public static TextureAtlasSprite iconGrassTop;
   public static TextureAtlasSprite iconGrassSide;
   public static TextureAtlasSprite iconGrassSideOverlay;
   public static TextureAtlasSprite iconSnow;
   public static TextureAtlasSprite iconGrassSideSnowed;
   public static TextureAtlasSprite iconMyceliumSide;
   public static TextureAtlasSprite iconMyceliumTop;
   public static TextureAtlasSprite iconWaterStill;
   public static TextureAtlasSprite iconWaterFlow;
   public static TextureAtlasSprite iconLavaStill;
   public static TextureAtlasSprite iconLavaFlow;
   public static TextureAtlasSprite iconPortal;
   public static TextureAtlasSprite iconFireLayer0;
   public static TextureAtlasSprite iconFireLayer1;
   public static TextureAtlasSprite iconGlass;
   public static TextureAtlasSprite iconGlassPaneTop;
   public static TextureAtlasSprite iconCompass;
   public static TextureAtlasSprite iconClock;
   public static final String SPRITE_PREFIX_BLOCKS = "minecraft:blocks/";
   public static final String SPRITE_PREFIX_ITEMS = "minecraft:items/";
   private static IntBuffer staticBuffer = GLAllocation.createDirectIntBuffer(256);

   public static void update() {
      TextureMap texturemap = getTextureMapBlocks();
      if(texturemap != null) {
         String s = "minecraft:blocks/";
         iconGrassTop = texturemap.getSpriteSafe(s + "grass_top");
         iconGrassSide = texturemap.getSpriteSafe(s + "grass_side");
         iconGrassSideOverlay = texturemap.getSpriteSafe(s + "grass_side_overlay");
         iconSnow = texturemap.getSpriteSafe(s + "snow");
         iconGrassSideSnowed = texturemap.getSpriteSafe(s + "grass_side_snowed");
         iconMyceliumSide = texturemap.getSpriteSafe(s + "mycelium_side");
         iconMyceliumTop = texturemap.getSpriteSafe(s + "mycelium_top");
         iconWaterStill = texturemap.getSpriteSafe(s + "water_still");
         iconWaterFlow = texturemap.getSpriteSafe(s + "water_flow");
         iconLavaStill = texturemap.getSpriteSafe(s + "lava_still");
         iconLavaFlow = texturemap.getSpriteSafe(s + "lava_flow");
         iconFireLayer0 = texturemap.getSpriteSafe(s + "fire_layer_0");
         iconFireLayer1 = texturemap.getSpriteSafe(s + "fire_layer_1");
         iconPortal = texturemap.getSpriteSafe(s + "portal");
         iconGlass = texturemap.getSpriteSafe(s + "glass");
         iconGlassPaneTop = texturemap.getSpriteSafe(s + "glass_pane_top");
         String s1 = "minecraft:items/";
         iconCompass = texturemap.getSpriteSafe(s1 + "compass");
         iconClock = texturemap.getSpriteSafe(s1 + "clock");
      }
   }

   public static BufferedImage fixTextureDimensions(String s, BufferedImage bufferedimage) {
      if(s.startsWith("/mob/zombie") || s.startsWith("/mob/pigzombie")) {
         int i = bufferedimage.getWidth();
         int j = bufferedimage.getHeight();
         if(i == j * 2) {
            BufferedImage bufferedimage1 = new BufferedImage(i, j * 2, 2);
            Graphics2D graphics2d = bufferedimage1.createGraphics();
            graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            graphics2d.drawImage(bufferedimage, 0, 0, i, j, (ImageObserver)null);
            return bufferedimage1;
         }
      }

      return bufferedimage;
   }

   public static int ceilPowerOfTwo(int i) {
      int j;
      for(j = 1; j < i; j *= 2) {
         ;
      }

      return j;
   }

   public static int getPowerOfTwo(int i) {
      int j = 1;

      int k;
      for(k = 0; j < i; ++k) {
         j *= 2;
      }

      return k;
   }

   public static int twoToPower(int i) {
      int j = 1;

      for(int k = 0; k < i; ++k) {
         j *= 2;
      }

      return j;
   }

   public static ITextureObject getTexture(ResourceLocation resourcelocation) {
      ITextureObject itextureobject = Config.getTextureManager().getTexture(resourcelocation);
      if(itextureobject != null) {
         return itextureobject;
      } else if(!Config.hasResource(resourcelocation)) {
         return null;
      } else {
         SimpleTexture simpletexture = new SimpleTexture(resourcelocation);
         Config.getTextureManager().loadTexture(resourcelocation, simpletexture);
         return simpletexture;
      }
   }

   public static void resourcesReloaded(IResourceManager var0) {
      if(getTextureMapBlocks() != null) {
         Config.dbg("*** Reloading custom textures ***");
         CustomSky.reset();
         TextureAnimations.reset();
         update();
         NaturalTextures.update();
         BetterGrass.update();
         BetterSnow.update();
         TextureAnimations.update();
         CustomColors.update();
         CustomSky.update();
         RandomMobs.resetTextures();
         CustomItems.updateModels();
         Shaders.resourcesReloaded();
         Lang.resourcesReloaded();
         Config.updateTexturePackClouds();
         SmartLeaves.updateLeavesModels();
         CustomPanorama.update();
         CustomGuis.update();
         Config.getTextureManager().tick();
      }
   }

   public static TextureMap getTextureMapBlocks() {
      return Minecraft.getMinecraft().getTextureMapBlocks();
   }

   public static void registerResourceListener() {
      IResourceManager iresourcemanager = Config.getResourceManager();
      if(iresourcemanager instanceof IReloadableResourceManager) {
         IReloadableResourceManager ireloadableresourcemanager = (IReloadableResourceManager)iresourcemanager;
         IResourceManagerReloadListener iresourcemanagerreloadlistener = new IResourceManagerReloadListener() {
            public void onResourceManagerReload(IResourceManager iresourcemanager1) {
               TextureUtils.resourcesReloaded(iresourcemanager1);
            }
         };
         ireloadableresourcemanager.registerReloadListener(iresourcemanagerreloadlistener);
      }

      ITickableTextureObject itickabletextureobject = new ITickableTextureObject() {
         public void tick() {
            TextureAnimations.updateCustomAnimations();
         }

         public void loadTexture(IResourceManager var1) throws IOException {
         }

         public int getGlTextureId() {
            return 0;
         }

         public void setBlurMipmap(boolean var1, boolean var2) {
         }

         public void restoreLastBlurMipmap() {
         }

         public MultiTexID getMultiTexID() {
            return null;
         }
      };
      ResourceLocation resourcelocation = new ResourceLocation("optifine/TickableTextures");
      Config.getTextureManager().loadTickableTexture(resourcelocation, itickabletextureobject);
   }

   public static ResourceLocation fixResourceLocation(ResourceLocation resourcelocation, String s) {
      if(!resourcelocation.getResourceDomain().equals("minecraft")) {
         return resourcelocation;
      } else {
         String s1 = resourcelocation.getResourcePath();
         String s2 = fixResourcePath(s1, s);
         if(s2 != s1) {
            resourcelocation = new ResourceLocation(resourcelocation.getResourceDomain(), s2);
         }

         return resourcelocation;
      }
   }

   public static String fixResourcePath(String s, String s1) {
      String s2 = "assets/minecraft/";
      if(s.startsWith(s2)) {
         s = s.substring(s2.length());
         return s;
      } else if(s.startsWith("./")) {
         s = s.substring(2);
         if(!s1.endsWith("/")) {
            s1 = s1 + "/";
         }

         s = s1 + s;
         return s;
      } else {
         if(s.startsWith("/~")) {
            s = s.substring(1);
         }

         String s3 = "mcpatcher/";
         if(s.startsWith("~/")) {
            s = s.substring(2);
            s = s3 + s;
            return s;
         } else if(s.startsWith("/")) {
            s = s3 + s.substring(1);
            return s;
         } else {
            return s;
         }
      }
   }

   public static String getBasePath(String s) {
      int i = s.lastIndexOf(47);
      return i < 0?"":s.substring(0, i);
   }

   public static void applyAnisotropicLevel() {
      if(GLContext.getCapabilities().GL_EXT_texture_filter_anisotropic) {
         float f = GL11.glGetFloat('\u84ff');
         float f1 = (float)Config.getAnisotropicFilterLevel();
         f1 = Math.min(f1, f);
         GL11.glTexParameterf(3553, '\u84fe', f1);
      }

   }

   public static void bindTexture(int i) {
      GlStateManager.bindTexture(i);
   }

   public static boolean isPowerOfTwo(int i) {
      int j = MathHelper.roundUpToPowerOfTwo(i);
      return j == i;
   }

   public static BufferedImage scaleImage(BufferedImage bufferedimage, int i) {
      int j = bufferedimage.getWidth();
      int k = bufferedimage.getHeight();
      int l = k * i / j;
      BufferedImage bufferedimage1 = new BufferedImage(i, l, 2);
      Graphics2D graphics2d = bufferedimage1.createGraphics();
      Object object = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
      if(i < j || i % j != 0) {
         object = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
      }

      graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, object);
      graphics2d.drawImage(bufferedimage, 0, 0, i, l, (ImageObserver)null);
      return bufferedimage1;
   }

   public static BufferedImage scaleToPowerOfTwo(BufferedImage bufferedimage, int i) {
      if(bufferedimage == null) {
         return bufferedimage;
      } else {
         int j = bufferedimage.getWidth();
         int k = bufferedimage.getHeight();
         int l = Math.max(j, i);
         l = MathHelper.roundUpToPowerOfTwo(l);
         if(l == j) {
            return bufferedimage;
         } else {
            int i1 = k * l / j;
            BufferedImage bufferedimage1 = new BufferedImage(l, i1, 2);
            Graphics2D graphics2d = bufferedimage1.createGraphics();
            Object object = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
            if(l % j != 0) {
               object = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
            }

            graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, object);
            graphics2d.drawImage(bufferedimage, 0, 0, l, i1, (ImageObserver)null);
            return bufferedimage1;
         }
      }
   }

   public static BufferedImage scaleMinTo(BufferedImage bufferedimage, int i) {
      if(bufferedimage == null) {
         return bufferedimage;
      } else {
         int j = bufferedimage.getWidth();
         int k = bufferedimage.getHeight();
         if(j >= i) {
            return bufferedimage;
         } else {
            int l;
            for(l = j; l < i; l *= 2) {
               ;
            }

            int i1 = k * l / j;
            BufferedImage bufferedimage1 = new BufferedImage(l, i1, 2);
            Graphics2D graphics2d = bufferedimage1.createGraphics();
            Object object = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
            graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, object);
            graphics2d.drawImage(bufferedimage, 0, 0, l, i1, (ImageObserver)null);
            return bufferedimage1;
         }
      }
   }

   public static Dimension getImageSize(InputStream inputstream, String s) {
      Iterator iterator = ImageIO.getImageReadersBySuffix(s);

      while(true) {
         if(iterator.hasNext()) {
            ImageReader imagereader = (ImageReader)iterator.next();

            Dimension dimension;
            try {
               ImageInputStream imageinputstream = ImageIO.createImageInputStream(inputstream);
               imagereader.setInput(imageinputstream);
               int i = imagereader.getWidth(imagereader.getMinIndex());
               int j = imagereader.getHeight(imagereader.getMinIndex());
               dimension = new Dimension(i, j);
            } catch (IOException var11) {
               continue;
            } finally {
               imagereader.dispose();
            }

            return dimension;
         }

         return null;
      }
   }

   public static void dbgMipmaps(TextureAtlasSprite textureatlassprite) {
      int[][] aint = textureatlassprite.getFrameTextureData(0);

      for(int i = 0; i < aint.length; ++i) {
         int[] aint1 = aint[i];
         if(aint1 == null) {
            Config.dbg("" + i + ": " + aint1);
         } else {
            Config.dbg("" + i + ": " + aint1.length);
         }
      }

   }

   public static void saveGlTexture(String s, int i, int j, int k, int l) {
      bindTexture(i);
      GL11.glPixelStorei(3333, 1);
      GL11.glPixelStorei(3317, 1);
      File file1 = new File(s);
      File file2 = file1.getParentFile();
      if(file2 != null) {
         file2.mkdirs();
      }

      for(int i1 = 0; i1 < 16; ++i1) {
         File file3 = new File(s + "_" + i1 + ".png");
         file3.delete();
      }

      for(int i2 = 0; i2 <= j; ++i2) {
         File file4 = new File(s + "_" + i2 + ".png");
         int j1 = k >> i2;
         int k1 = l >> i2;
         int l1 = j1 * k1;
         IntBuffer intbuffer = BufferUtils.createIntBuffer(l1);
         int[] aint = new int[l1];
         GL11.glGetTexImage(3553, i2, '\u80e1', '\u8367', (IntBuffer)intbuffer);
         intbuffer.get(aint);
         BufferedImage bufferedimage = new BufferedImage(j1, k1, 2);
         bufferedimage.setRGB(0, 0, j1, k1, aint, 0, j1);

         try {
            ImageIO.write(bufferedimage, "png", (File)file4);
            Config.dbg("Exported: " + file4);
         } catch (Exception exception) {
            Config.warn("Error writing: " + file4);
            Config.warn("" + exception.getClass().getName() + ": " + exception.getMessage());
         }
      }

   }

   public static int getGLMaximumTextureSize() {
      for(int i = 65536; i > 0; i >>= 1) {
         GL11.glTexImage2D('\u8064', 0, 6408, i, i, 0, 6408, 5121, (IntBuffer)((IntBuffer)null));
         int j = GL11.glGetError();
         int k = GL11.glGetTexLevelParameteri('\u8064', 0, 4096);
         if(k != 0) {
            return i;
         }
      }

      return -1;
   }
}
