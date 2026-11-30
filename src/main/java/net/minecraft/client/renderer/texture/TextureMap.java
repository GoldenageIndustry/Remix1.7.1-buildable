package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import optifine.BetterGrass;
import optifine.Config;
import optifine.ConnectedTextures;
import optifine.CounterInt;
import optifine.CustomItems;
import optifine.Reflector;
import optifine.ReflectorForge;
import optifine.TextureUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shadersmod.client.ShadersTex;

public class TextureMap extends AbstractTexture implements ITickableTextureObject {
   private static final boolean ENABLE_SKIP = Boolean.parseBoolean(System.getProperty("fml.skipFirstTextureLoad", "true"));
   private static final Logger logger = LogManager.getLogger();
   public static final ResourceLocation LOCATION_MISSING_TEXTURE = new ResourceLocation("missingno");
   public static final ResourceLocation locationBlocksTexture = new ResourceLocation("textures/atlas/blocks.png");
   private final List<TextureAtlasSprite> listAnimatedSprites;
   private final Map<String, TextureAtlasSprite> mapRegisteredSprites;
   private final Map<String, TextureAtlasSprite> mapUploadedSprites;
   private final String basePath;
   private final IIconCreator iconCreator;
   private int mipmapLevels;
   private final TextureAtlasSprite missingImage;
   private static final String __OBFID = "CL_00001058";
   private boolean skipFirst = false;
   private TextureAtlasSprite[] iconGrid = null;
   private int iconGridSize = -1;
   private int iconGridCountX = -1;
   private int iconGridCountY = -1;
   private double iconGridSizeU = -1.0;
   private double iconGridSizeV = -1.0;
   private CounterInt counterIndexInMap = new CounterInt(0);
   public int atlasWidth = 0;
   public int atlasHeight = 0;

   public TextureMap(String var1) {
      this(var1, (IIconCreator)null);
   }

   public TextureMap(String var1, boolean var2) {
      this(var1, (IIconCreator)null, var2);
   }

   public TextureMap(String var1, IIconCreator var2) {
      this(var1, var2, false);
   }

   public TextureMap(String var1, IIconCreator var2, boolean var3) {
      this.listAnimatedSprites = Lists.newArrayList();
      this.mapRegisteredSprites = Maps.newHashMap();
      this.mapUploadedSprites = Maps.newHashMap();
      this.missingImage = new TextureAtlasSprite("missingno");
      this.basePath = var1;
      this.iconCreator = var2;
      this.skipFirst = var3 && ENABLE_SKIP;
   }

   private void initMissingImage() {
      int var1 = this.getMinSpriteSize();
      int[] var2 = this.getMissingImageData(var1);
      this.missingImage.setIconWidth(var1);
      this.missingImage.setIconHeight(var1);
      int[][] var3 = new int[this.mipmapLevels + 1][];
      var3[0] = var2;
      this.missingImage.setFramesTextureData(Lists.newArrayList(new int[][][]{var3}));
      this.missingImage.setIndexInMap(this.counterIndexInMap.nextValue());
   }

   @Override
   public void loadTexture(IResourceManager var1) throws IOException {
      ShadersTex.resManager = var1;
      if (this.iconCreator != null) {
         this.loadSprites(var1, this.iconCreator);
      }
   }

   public void loadSprites(IResourceManager var1, IIconCreator var2) {
      this.mapRegisteredSprites.clear();
      this.counterIndexInMap.reset();
      var2.registerSprites(this);
      if (this.mipmapLevels >= 4) {
         this.mipmapLevels = this.detectMaxMipmapLevel(this.mapRegisteredSprites, var1);
         Config.log("Mipmap levels: " + this.mipmapLevels);
      }

      this.initMissingImage();
      this.deleteGlTexture();
      this.loadTextureAtlas(var1);
   }

   public void loadTextureAtlas(IResourceManager var1) {
      ShadersTex.resManager = var1;
      Config.dbg("Multitexture: " + Config.isMultiTexture());
      if (Config.isMultiTexture()) {
         for (TextureAtlasSprite var3 : this.mapUploadedSprites.values()) {
            var3.deleteSpriteTexture();
         }
      }

      ConnectedTextures.updateIcons(this);
      CustomItems.updateIcons(this);
      BetterGrass.updateIcons(this);
      int var28 = TextureUtils.getGLMaximumTextureSize();
      Stitcher var29 = new Stitcher(var28, var28, true, 0, this.mipmapLevels);
      this.mapUploadedSprites.clear();
      this.listAnimatedSprites.clear();
      int var4 = Integer.MAX_VALUE;
      Reflector.callVoid(Reflector.ForgeHooksClient_onTextureStitchedPre, this);
      int var5 = this.getMinSpriteSize();
      this.iconGridSize = var5;
      int var6 = 1 << this.mipmapLevels;
      Iterator var7 = this.mapRegisteredSprites.entrySet().iterator();

      while (var7.hasNext() && !this.skipFirst) {
         Entry var8 = (Entry)var7.next();
         TextureAtlasSprite var9 = (TextureAtlasSprite)var8.getValue();
         ResourceLocation var10 = new ResourceLocation(var9.getIconName());
         ResourceLocation var11 = this.completeResourceLocation(var10, 0);
         var9.updateIndexInMap(this.counterIndexInMap);
         if (var9.hasCustomLoader(var1, var10)) {
            if (!var9.load(var1, var10)) {
               var4 = Math.min(var4, Math.min(var9.getIconWidth(), var9.getIconHeight()));
               var29.addSprite(var9);
            }

            Config.dbg("Custom loader: " + var9);
         } else {
            try {
               IResource var12 = ShadersTex.loadResource(var1, var11);
               BufferedImage[] var13 = new BufferedImage[1 + this.mipmapLevels];
               var13[0] = TextureUtil.readBufferedImage(var12.getInputStream());
               BufferedImage[] var14 = var13;
               if (var14 != null) {
                  int var15 = var14[0].getWidth();
                  if (var15 < var5 || this.mipmapLevels > 0) {
                     var14[0] = this.mipmapLevels > 0 ? TextureUtils.scaleToPowerOfTwo(var14[0], var5) : TextureUtils.scaleMinTo(var14[0], var5);
                     int var16 = var14[0].getWidth();
                     if (var16 != var15) {
                        if (!TextureUtils.isPowerOfTwo(var15)) {
                           Config.log("Scaled non power of 2: " + var9.getIconName() + ", " + var15 + " -> " + var16);
                        } else {
                           Config.log("Scaled too small texture: " + var9.getIconName() + ", " + var15 + " -> " + var16);
                        }
                     }
                  }
               }

               TextureMetadataSection var44 = var12.getMetadata("texture");
               if (var44 != null) {
                  List var46 = var44.getListMipmaps();
                  if (!var46.isEmpty()) {
                     int var18 = var13[0].getWidth();
                     int var17 = var13[0].getHeight();
                     if (MathHelper.roundUpToPowerOfTwo(var18) != var18 || MathHelper.roundUpToPowerOfTwo(var17) != var17) {
                        throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                     }
                  }

                  for (Object _o50 : var46) {
                     int var50 = (Integer)_o50;
                     if (var50 > 0 && var50 < var13.length - 1 && var13[var50] == null) {
                        ResourceLocation var19 = this.completeResourceLocation(var10, var50);

                        try {
                           var13[var50] = TextureUtil.readBufferedImage(ShadersTex.loadResource(var1, var19).getInputStream());
                        } catch (IOException var25) {
                           logger.error("Unable to load miplevel {} from: {}", var50, var19, var25);
                        }
                     }
                  }
               }

               AnimationMetadataSection var47 = var12.getMetadata("animation");
               var9.loadSprite(var13, var47);
            } catch (RuntimeException var26) {
               logger.error("Unable to parse metadata from " + var11, var26);
               ReflectorForge.FMLClientHandler_trackBrokenTexture(var11, var26.getMessage());
               continue;
            } catch (IOException var27) {
               logger.error("Using missing texture, unable to load " + var11 + ", " + var27.getClass().getName());
               ReflectorForge.FMLClientHandler_trackMissingTexture(var11);
               continue;
            }

            var4 = Math.min(var4, Math.min(var9.getIconWidth(), var9.getIconHeight()));
            int var35 = Math.min(Integer.lowestOneBit(var9.getIconWidth()), Integer.lowestOneBit(var9.getIconHeight()));
            if (var35 < var6) {
               logger.warn(
                  "Texture {} with size {}x{} limits mip level from {} to {}",
                  var11,
                  var9.getIconWidth(),
                  var9.getIconHeight(),
                  MathHelper.calculateLogBaseTwo(var6),
                  MathHelper.calculateLogBaseTwo(var35)
               );
               var6 = var35;
            }

            var29.addSprite(var9);
         }
      }

      int var30 = Math.min(var4, var6);
      int var31 = MathHelper.calculateLogBaseTwo(var30);
      if (var31 < 0) {
         var31 = 0;
      }

      if (var31 < this.mipmapLevels) {
         logger.info("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", this.basePath, this.mipmapLevels, var31, var30);
         this.mipmapLevels = var31;
      }

      Iterator var32 = this.mapRegisteredSprites.values().iterator();

      while (var32.hasNext() && !this.skipFirst) {
         final TextureAtlasSprite var33 = (TextureAtlasSprite)var32.next();

         try {
            var33.generateMipmaps(this.mipmapLevels);
         } catch (Throwable var24) {
            CrashReport var38 = CrashReport.makeCrashReport(var24, "Applying mipmap");
            CrashReportCategory var41 = var38.makeCategory("Sprite being mipmapped");
            var41.addCrashSectionCallable("Sprite name", new Callable<String>() {
               private static final String __OBFID = "CL_00001059";

               public String call() throws Exception {
                  return var33.getIconName();
               }
            });
            var41.addCrashSectionCallable("Sprite size", new Callable<String>() {
               private static final String __OBFID = "CL_00001060";

               public String call() throws Exception {
                  return var33.getIconWidth() + " x " + var33.getIconHeight();
               }
            });
            var41.addCrashSectionCallable("Sprite frames", new Callable<String>() {
               private static final String __OBFID = "CL_00001061";

               public String call() throws Exception {
                  return var33.getFrameCount() + " frames";
               }
            });
            var41.addCrashSection("Mipmap levels", this.mipmapLevels);
            throw new ReportedException(var38);
         }
      }

      this.missingImage.generateMipmaps(this.mipmapLevels);
      var29.addSprite(this.missingImage);
      this.skipFirst = false;

      try {
         var29.doStitch();
      } catch (StitcherException var23) {
         throw var23;
      }

      logger.info("Created: {}x{} {}-atlas", var29.getCurrentWidth(), var29.getCurrentHeight(), this.basePath);
      if (Config.isShaders()) {
         ShadersTex.allocateTextureMap(this.getGlTextureId(), this.mipmapLevels, var29.getCurrentWidth(), var29.getCurrentHeight(), var29, this);
      } else {
         TextureUtil.allocateTextureImpl(this.getGlTextureId(), this.mipmapLevels, var29.getCurrentWidth(), var29.getCurrentHeight());
      }

      HashMap var34 = Maps.newHashMap(this.mapRegisteredSprites);

      for (TextureAtlasSprite var39 : var29.getStichSlots()) {
         if (Config.isShaders()) {
            ShadersTex.setIconName(ShadersTex.setSprite(var39).getIconName());
         }

         String var42 = var39.getIconName();
         var34.remove(var42);
         this.mapUploadedSprites.put(var42, var39);

         try {
            if (Config.isShaders()) {
               ShadersTex.uploadTexSubForLoadAtlas(
                  var39.getFrameTextureData(0), var39.getIconWidth(), var39.getIconHeight(), var39.getOriginX(), var39.getOriginY(), false, false
               );
            } else {
               TextureUtil.uploadTextureMipmap(
                  var39.getFrameTextureData(0), var39.getIconWidth(), var39.getIconHeight(), var39.getOriginX(), var39.getOriginY(), false, false
               );
            }
         } catch (Throwable var22) {
            CrashReport var48 = CrashReport.makeCrashReport(var22, "Stitching texture atlas");
            CrashReportCategory var51 = var48.makeCategory("Texture being stitched together");
            var51.addCrashSection("Atlas path", this.basePath);
            var51.addCrashSection("Sprite", var39);
            throw new ReportedException(var48);
         }

         if (var39.hasAnimationMetadata()) {
            this.listAnimatedSprites.add(var39);
         }
      }

      for (Object _o40 : var34.values()) {
         TextureAtlasSprite var40 = (TextureAtlasSprite)_o40;
         var40.copyFrom(this.missingImage);
      }

      if (Config.isMultiTexture()) {
         int var43 = var29.getCurrentWidth();
         int var45 = var29.getCurrentHeight();

         for (TextureAtlasSprite var54 : var29.getStichSlots()) {
            var54.sheetWidth = var43;
            var54.sheetHeight = var45;
            var54.mipmapLevels = this.mipmapLevels;
            TextureAtlasSprite var55 = var54.spriteSingle;
            if (var55 != null) {
               var55.sheetWidth = var43;
               var55.sheetHeight = var45;
               var55.mipmapLevels = this.mipmapLevels;
               var54.bindSpriteTexture();
               boolean var20 = false;
               boolean var21 = true;
               TextureUtil.uploadTextureMipmap(
                  var55.getFrameTextureData(0), var55.getIconWidth(), var55.getIconHeight(), var55.getOriginX(), var55.getOriginY(), var20, var21
               );
            }
         }

         Config.getMinecraft().getTextureManager().bindTexture(locationBlocksTexture);
      }

      Reflector.callVoid(Reflector.ForgeHooksClient_onTextureStitchedPost, this);
      this.updateIconGrid(var29.getCurrentWidth(), var29.getCurrentHeight());
      if (Config.equals(System.getProperty("saveTextureMap"), "true")) {
         Config.dbg("Exporting texture map to: " + this.basePath + "_x.png");
         TextureUtil.saveGlTexture(
            this.basePath.replaceAll("/", "_"), this.getGlTextureId(), this.mipmapLevels, var29.getCurrentWidth(), var29.getCurrentHeight()
         );
      }
   }

   public ResourceLocation completeResourceLocation(ResourceLocation var1, int var2) {
      if (this.isAbsoluteLocation(var1)) {
         return var2 == 0
            ? new ResourceLocation(var1.getResourceDomain(), var1.getResourcePath() + ".png")
            : new ResourceLocation(var1.getResourceDomain(), var1.getResourcePath() + "mipmap" + var2 + ".png");
      } else {
         return var2 == 0
            ? new ResourceLocation(var1.getResourceDomain(), String.format("%s/%s%s", this.basePath, var1.getResourcePath(), ".png"))
            : new ResourceLocation(var1.getResourceDomain(), String.format("%s/mipmaps/%s.%d%s", this.basePath, var1.getResourcePath(), var2, ".png"));
      }
   }

   public TextureAtlasSprite getAtlasSprite(String var1) {
      TextureAtlasSprite var2 = this.mapUploadedSprites.get(var1);
      if (var2 == null) {
         var2 = this.missingImage;
      }

      return var2;
   }

   public void updateAnimations() {
      if (Config.isShaders()) {
         ShadersTex.updatingTex = this.getMultiTexID();
      }

      boolean var1 = false;
      boolean var2 = false;
      TextureUtil.bindTexture(this.getGlTextureId());

      for (TextureAtlasSprite var4 : this.listAnimatedSprites) {
         if (this.isTerrainAnimationActive(var4)) {
            var4.updateAnimation();
            if (var4.spriteNormal != null) {
               var1 = true;
            }

            if (var4.spriteSpecular != null) {
               var2 = true;
            }
         }
      }

      if (Config.isMultiTexture()) {
         for (TextureAtlasSprite var5 : this.listAnimatedSprites) {
            if (this.isTerrainAnimationActive(var5)) {
               TextureAtlasSprite var6 = var5.spriteSingle;
               if (var6 != null) {
                  if (var5 == TextureUtils.iconClock || var5 == TextureUtils.iconCompass) {
                     var6.frameCounter = var5.frameCounter;
                  }

                  var5.bindSpriteTexture();
                  var6.updateAnimation();
               }
            }
         }

         TextureUtil.bindTexture(this.getGlTextureId());
      }

      if (Config.isShaders()) {
         if (var1) {
            TextureUtil.bindTexture(this.getMultiTexID().norm);

            for (TextureAtlasSprite var10 : this.listAnimatedSprites) {
               if (var10.spriteNormal != null && this.isTerrainAnimationActive(var10)) {
                  if (var10 == TextureUtils.iconClock || var10 == TextureUtils.iconCompass) {
                     var10.spriteNormal.frameCounter = var10.frameCounter;
                  }

                  var10.spriteNormal.updateAnimation();
               }
            }
         }

         if (var2) {
            TextureUtil.bindTexture(this.getMultiTexID().spec);

            for (TextureAtlasSprite var11 : this.listAnimatedSprites) {
               if (var11.spriteSpecular != null && this.isTerrainAnimationActive(var11)) {
                  if (var11 == TextureUtils.iconClock || var11 == TextureUtils.iconCompass) {
                     var11.spriteNormal.frameCounter = var11.frameCounter;
                  }

                  var11.spriteSpecular.updateAnimation();
               }
            }
         }

         if (var1 || var2) {
            TextureUtil.bindTexture(this.getGlTextureId());
         }
      }

      if (Config.isShaders()) {
         ShadersTex.updatingTex = null;
      }
   }

   public TextureAtlasSprite registerSprite(ResourceLocation var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      }

      TextureAtlasSprite var2 = this.mapRegisteredSprites.get(var1.toString());
      if (var2 == null) {
         var2 = TextureAtlasSprite.makeAtlasSprite(var1);
         this.mapRegisteredSprites.put(var1.toString(), var2);
         var2.updateIndexInMap(this.counterIndexInMap);
      }

      return var2;
   }

   @Override
   public void tick() {
      this.updateAnimations();
   }

   public void setMipmapLevels(int var1) {
      this.mipmapLevels = var1;
   }

   public TextureAtlasSprite getMissingSprite() {
      return this.missingImage;
   }

   public TextureAtlasSprite getTextureExtry(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      return this.mapRegisteredSprites.get(var2.toString());
   }

   public boolean setTextureEntry(String var1, TextureAtlasSprite var2) {
      if (!this.mapRegisteredSprites.containsKey(var1)) {
         this.mapRegisteredSprites.put(var1, var2);
         var2.updateIndexInMap(this.counterIndexInMap);
         return true;
      } else {
         return false;
      }
   }

   public boolean setTextureEntry(TextureAtlasSprite var1) {
      return this.setTextureEntry(var1.getIconName(), var1);
   }

   public String getBasePath() {
      return this.basePath;
   }

   public int getMipmapLevels() {
      return this.mipmapLevels;
   }

   private boolean isAbsoluteLocation(ResourceLocation var1) {
      String var2 = var1.getResourcePath();
      return this.isAbsoluteLocationPath(var2);
   }

   private boolean isAbsoluteLocationPath(String var1) {
      String var2 = var1.toLowerCase();
      return var2.startsWith("mcpatcher/") || var2.startsWith("optifine/");
   }

   public TextureAtlasSprite getSpriteSafe(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      return this.mapRegisteredSprites.get(var2.toString());
   }

   public TextureAtlasSprite getRegisteredSprite(ResourceLocation var1) {
      return this.mapRegisteredSprites.get(var1.toString());
   }

   private boolean isTerrainAnimationActive(TextureAtlasSprite var1) {
      if (var1 == TextureUtils.iconWaterStill || var1 == TextureUtils.iconWaterFlow) {
         return Config.isAnimatedWater();
      } else if (var1 == TextureUtils.iconLavaStill || var1 == TextureUtils.iconLavaFlow) {
         return Config.isAnimatedLava();
      } else if (var1 == TextureUtils.iconFireLayer0 || var1 == TextureUtils.iconFireLayer1) {
         return Config.isAnimatedFire();
      } else if (var1 == TextureUtils.iconPortal) {
         return Config.isAnimatedPortal();
      } else {
         return var1 != TextureUtils.iconClock && var1 != TextureUtils.iconCompass ? Config.isAnimatedTerrain() : true;
      }
   }

   public int getCountRegisteredSprites() {
      return this.counterIndexInMap.getValue();
   }

   private int detectMaxMipmapLevel(Map var1, IResourceManager var2) {
      int var3 = this.detectMinimumSpriteSize(var1, var2, 20);
      if (var3 < 16) {
         var3 = 16;
      }

      var3 = MathHelper.roundUpToPowerOfTwo(var3);
      if (var3 > 16) {
         Config.log("Sprite size: " + var3);
      }

      int var4 = MathHelper.calculateLogBaseTwo(var3);
      if (var4 < 4) {
         var4 = 4;
      }

      return var4;
   }

   private int detectMinimumSpriteSize(Map var1, IResourceManager var2, int var3) {
      HashMap var4 = new HashMap();

      for (Object _o7 : var1.entrySet()) {
         Entry var7 = (Entry)_o7;
         TextureAtlasSprite var8 = (TextureAtlasSprite)var7.getValue();
         ResourceLocation var9 = new ResourceLocation(var8.getIconName());
         ResourceLocation var10 = this.completeResourceLocation(var9, 0);
         if (!var8.hasCustomLoader(var2, var9)) {
            try {
               IResource var11 = var2.getResource(var10);
               if (var11 != null) {
                  InputStream var12 = var11.getInputStream();
                  if (var12 != null) {
                     Dimension var13 = TextureUtils.getImageSize(var12, "png");
                     if (var13 != null) {
                        int var14 = var13.width;
                        int var15 = MathHelper.roundUpToPowerOfTwo(var14);
                        if (!var4.containsKey(var15)) {
                           var4.put(var15, 1);
                        } else {
                           int var16 = (Integer)var4.get(var15);
                           var4.put(var15, var16 + 1);
                        }
                     }
                  }
               }
            } catch (Exception var17) {
            }
         }
      }

      int var18 = 0;
      Set var19 = var4.keySet();
      TreeSet var20 = new TreeSet(var19);

      for (Object _o23 : var20) {
         int var23 = (Integer)_o23;
         int var25 = (Integer)var4.get(var23);
         var18 += var25;
      }

      int var22 = 16;
      int var24 = 0;
      int var26 = var18 * var3 / 100;

      for (Object _o28 : var20) {
         int var28 = (Integer)_o28;
         int var29 = (Integer)var4.get(var28);
         var24 += var29;
         if (var28 > var22) {
            var22 = var28;
         }

         if (var24 > var26) {
            return var22;
         }
      }

      return var22;
   }

   private int getMinSpriteSize() {
      int var1 = 1 << this.mipmapLevels;
      if (var1 < 8) {
         var1 = 8;
      }

      return var1;
   }

   private int[] getMissingImageData(int var1) {
      BufferedImage var2 = new BufferedImage(16, 16, 2);
      var2.setRGB(0, 0, 16, 16, TextureUtil.missingTextureData, 0, 16);
      BufferedImage var3 = TextureUtils.scaleToPowerOfTwo(var2, var1);
      int[] var4 = new int[var1 * var1];
      var3.getRGB(0, 0, var1, var1, var4, 0, var1);
      return var4;
   }

   public boolean isTextureBound() {
      int var1 = GlStateManager.getBoundTexture();
      int var2 = this.getGlTextureId();
      return var1 == var2;
   }

   private void updateIconGrid(int var1, int var2) {
      this.iconGridCountX = -1;
      this.iconGridCountY = -1;
      this.iconGrid = null;
      if (this.iconGridSize > 0) {
         this.iconGridCountX = var1 / this.iconGridSize;
         this.iconGridCountY = var2 / this.iconGridSize;
         this.iconGrid = new TextureAtlasSprite[this.iconGridCountX * this.iconGridCountY];
         this.iconGridSizeU = 1.0 / this.iconGridCountX;
         this.iconGridSizeV = 1.0 / this.iconGridCountY;

         for (TextureAtlasSprite var4 : this.mapUploadedSprites.values()) {
            double var5 = 0.5 / var1;
            double var7 = 0.5 / var2;
            double var9 = Math.min(var4.getMinU(), var4.getMaxU()) + var5;
            double var11 = Math.min(var4.getMinV(), var4.getMaxV()) + var7;
            double var13 = Math.max(var4.getMinU(), var4.getMaxU()) - var5;
            double var15 = Math.max(var4.getMinV(), var4.getMaxV()) - var7;
            int var17 = (int)(var9 / this.iconGridSizeU);
            int var18 = (int)(var11 / this.iconGridSizeV);
            int var19 = (int)(var13 / this.iconGridSizeU);
            int var20 = (int)(var15 / this.iconGridSizeV);

            for (int var21 = var17; var21 <= var19; var21++) {
               if (var21 >= 0 && var21 < this.iconGridCountX) {
                  for (int var22 = var18; var22 <= var20; var22++) {
                     if (var22 >= 0 && var22 < this.iconGridCountX) {
                        int var23 = var22 * this.iconGridCountX + var21;
                        this.iconGrid[var23] = var4;
                     } else {
                        Config.warn("Invalid grid V: " + var22 + ", icon: " + var4.getIconName());
                     }
                  }
               } else {
                  Config.warn("Invalid grid U: " + var21 + ", icon: " + var4.getIconName());
               }
            }
         }
      }
   }

   public TextureAtlasSprite getIconByUV(double var1, double var3) {
      if (this.iconGrid == null) {
         return null;
      }

      int var5 = (int)(var1 / this.iconGridSizeU);
      int var6 = (int)(var3 / this.iconGridSizeV);
      int var7 = var6 * this.iconGridCountX + var5;
      return var7 >= 0 && var7 <= this.iconGrid.length ? this.iconGrid[var7] : null;
   }
}
