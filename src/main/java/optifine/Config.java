package optifine;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import optifine.DisplayModeComparator;
import optifine.DynamicLights;
import optifine.GlVersion;
import optifine.GuiMessage;
import optifine.Reflector;
import optifine.ReflectorForge;
import optifine.TextureUtils;
import optifine.VersionCheckThread;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;
import shadersmod.client.Shaders;

public class Config {
   public static final String OF_NAME = "OptiFine";
   public static final String MC_VERSION = "1.8.8";
   public static final String OF_EDITION = "HD_U";
   public static final String OF_RELEASE = "I7";
   public static final String VERSION = "OptiFine_1.8.8_HD_U_I7";
   private static String newRelease = null;
   private static boolean notify64BitJava = false;
   public static String openGlVersion = null;
   public static String openGlRenderer = null;
   public static String openGlVendor = null;
   public static String[] openGlExtensions = null;
   public static GlVersion glVersion = null;
   public static GlVersion glslVersion = null;
   public static int minecraftVersionInt = -1;
   public static boolean fancyFogAvailable = false;
   public static boolean occlusionAvailable = false;
   private static GameSettings gameSettings = null;
   private static Minecraft minecraft = Minecraft.getMinecraft();
   private static boolean initialized = false;
   private static Thread minecraftThread = null;
   private static DisplayMode desktopDisplayMode = null;
   private static DisplayMode[] displayModes = null;
   private static int antialiasingLevel = 0;
   private static int availableProcessors = 0;
   public static boolean zoomMode = false;
   private static int texturePackClouds = 0;
   public static boolean waterOpacityChanged = false;
   private static boolean fullscreenModeChecked = false;
   private static boolean desktopModeChecked = false;
   private static DefaultResourcePack defaultResourcePackLazy = null;
   public static final Float DEF_ALPHA_FUNC_LEVEL = Float.valueOf(0.1F);
   private static final Logger LOGGER = LogManager.getLogger();
   public static float renderPartialTicks;

   public static String getVersion() {
      return "OptiFine_1.8.8_HD_U_I7";
   }

   public static String getVersionDebug() {
      StringBuffer stringbuffer = new StringBuffer(32);
      if(isDynamicLights()) {
         stringbuffer.append("DL: ");
         stringbuffer.append(String.valueOf(DynamicLights.getCount()));
         stringbuffer.append(", ");
      }

      stringbuffer.append("OptiFine_1.8.8_HD_U_I7");
      String s = Shaders.getShaderPackName();
      if(s != null) {
         stringbuffer.append(", ");
         stringbuffer.append(s);
      }

      return stringbuffer.toString();
   }

   public static void initGameSettings(GameSettings gamesettings) {
      if(gameSettings == null) {
         gameSettings = gamesettings;
         desktopDisplayMode = Display.getDesktopDisplayMode();
         updateAvailableProcessors();
         ReflectorForge.putLaunchBlackboard("optifine.ForgeSplashCompatible", Boolean.TRUE);
      }
   }

   public static void initDisplay() {
      checkInitialized();
      antialiasingLevel = gameSettings.ofAaLevel;
      checkDisplaySettings();
      checkDisplayMode();
      minecraftThread = Thread.currentThread();
      updateThreadPriorities();
      Shaders.startup(Minecraft.getMinecraft());
   }

   public static void checkInitialized() {
      if(!initialized) {
         if(Display.isCreated()) {
            initialized = true;
            checkOpenGlCaps();
            startVersionCheckThread();
         }
      }
   }

   private static void checkOpenGlCaps() {
      log("");
      log(getVersion());
      log("Build: " + getBuild());
      log("OS: " + System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version"));
      log("Java: " + System.getProperty("java.version") + ", " + System.getProperty("java.vendor"));
      log("VM: " + System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor"));
      log("LWJGL: " + Sys.getVersion());
      openGlVersion = GL11.glGetString(7938);
      openGlRenderer = GL11.glGetString(7937);
      openGlVendor = GL11.glGetString(7936);
      log("OpenGL: " + openGlRenderer + ", version " + openGlVersion + ", " + openGlVendor);
      log("OpenGL Version: " + getOpenGlVersionString());
      if(!GLContext.getCapabilities().OpenGL12) {
         log("OpenGL Mipmap levels: Not available (GL12.GL_TEXTURE_MAX_LEVEL)");
      }

      fancyFogAvailable = GLContext.getCapabilities().GL_NV_fog_distance;
      if(!fancyFogAvailable) {
         log("OpenGL Fancy fog: Not available (GL_NV_fog_distance)");
      }

      occlusionAvailable = GLContext.getCapabilities().GL_ARB_occlusion_query;
      if(!occlusionAvailable) {
         log("OpenGL Occlussion culling: Not available (GL_ARB_occlusion_query)");
      }

      int i = TextureUtils.getGLMaximumTextureSize();
      dbg("Maximum texture size: " + i + "x" + i);
   }

   private static String getBuild() {
      try {
         InputStream inputstream = Config.class.getResourceAsStream("/buildof.txt");
         if(inputstream == null) {
            return null;
         } else {
            String s = readLines(inputstream)[0];
            return s;
         }
      } catch (Exception exception) {
         warn("" + exception.getClass().getName() + ": " + exception.getMessage());
         return null;
      }
   }

   public static boolean isFancyFogAvailable() {
      return fancyFogAvailable;
   }

   public static boolean isOcclusionAvailable() {
      return occlusionAvailable;
   }

   public static int getMinecraftVersionInt() {
      if(minecraftVersionInt < 0) {
         String[] astring = tokenize("1.8.8", ".");
         int i = 0;
         if(astring.length > 0) {
            i += 10000 * parseInt(astring[0], 0);
         }

         if(astring.length > 1) {
            i += 100 * parseInt(astring[1], 0);
         }

         if(astring.length > 2) {
            i += 1 * parseInt(astring[2], 0);
         }

         minecraftVersionInt = i;
      }

      return minecraftVersionInt;
   }

   public static String getOpenGlVersionString() {
      GlVersion glversion = getGlVersion();
      String s = "" + glversion.getMajor() + "." + glversion.getMinor() + "." + glversion.getRelease();
      return s;
   }

   private static GlVersion getGlVersionLwjgl() {
      return GLContext.getCapabilities().OpenGL44?new GlVersion(4, 4):(GLContext.getCapabilities().OpenGL43?new GlVersion(4, 3):(GLContext.getCapabilities().OpenGL42?new GlVersion(4, 2):(GLContext.getCapabilities().OpenGL41?new GlVersion(4, 1):(GLContext.getCapabilities().OpenGL40?new GlVersion(4, 0):(GLContext.getCapabilities().OpenGL33?new GlVersion(3, 3):(GLContext.getCapabilities().OpenGL32?new GlVersion(3, 2):(GLContext.getCapabilities().OpenGL31?new GlVersion(3, 1):(GLContext.getCapabilities().OpenGL30?new GlVersion(3, 0):(GLContext.getCapabilities().OpenGL21?new GlVersion(2, 1):(GLContext.getCapabilities().OpenGL20?new GlVersion(2, 0):(GLContext.getCapabilities().OpenGL15?new GlVersion(1, 5):(GLContext.getCapabilities().OpenGL14?new GlVersion(1, 4):(GLContext.getCapabilities().OpenGL13?new GlVersion(1, 3):(GLContext.getCapabilities().OpenGL12?new GlVersion(1, 2):(GLContext.getCapabilities().OpenGL11?new GlVersion(1, 1):new GlVersion(1, 0))))))))))))))));
   }

   public static GlVersion getGlVersion() {
      if(glVersion == null) {
         String s = GL11.glGetString(7938);
         glVersion = parseGlVersion(s, (GlVersion)null);
         if(glVersion == null) {
            glVersion = getGlVersionLwjgl();
         }

         if(glVersion == null) {
            glVersion = new GlVersion(1, 0);
         }
      }

      return glVersion;
   }

   public static GlVersion getGlslVersion() {
      if(glslVersion == null) {
         String s = GL11.glGetString('\u8b8c');
         glslVersion = parseGlVersion(s, (GlVersion)null);
         if(glslVersion == null) {
            glslVersion = new GlVersion(1, 10);
         }
      }

      return glslVersion;
   }

   public static GlVersion parseGlVersion(String s, GlVersion glversion) {
      try {
         if(s == null) {
            return glversion;
         } else {
            Pattern pattern = Pattern.compile("([0-9]+)\\.([0-9]+)(\\.([0-9]+))?(.+)?");
            Matcher matcher = pattern.matcher(s);
            if(!matcher.matches()) {
               return glversion;
            } else {
               int i = Integer.parseInt(matcher.group(1));
               int j = Integer.parseInt(matcher.group(2));
               int k = matcher.group(4) != null?Integer.parseInt(matcher.group(4)):0;
               String s1 = matcher.group(5);
               return new GlVersion(i, j, k, s1);
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         return glversion;
      }
   }

   public static String[] getOpenGlExtensions() {
      if(openGlExtensions == null) {
         openGlExtensions = detectOpenGlExtensions();
      }

      return openGlExtensions;
   }

   private static String[] detectOpenGlExtensions() {
      try {
         GlVersion glversion = getGlVersion();
         if(glversion.getMajor() >= 3) {
            int i = GL11.glGetInteger('\u821d');
            if(i > 0) {
               String[] astring = new String[i];

               for(int j = 0; j < i; ++j) {
                  astring[j] = GL30.glGetStringi(7939, j);
               }

               return astring;
            }
         }
      } catch (Exception exception1) {
         exception1.printStackTrace();
      }

      try {
         String s = GL11.glGetString(7939);
         String[] astring1 = s.split(" ");
         return astring1;
      } catch (Exception exception) {
         exception.printStackTrace();
         return new String[0];
      }
   }

   public static void updateThreadPriorities() {
      updateAvailableProcessors();
      boolean flag = true;
      if(isSingleProcessor()) {
         if(isSmoothWorld()) {
            minecraftThread.setPriority(10);
            setThreadPriority("Server thread", 1);
         } else {
            minecraftThread.setPriority(5);
            setThreadPriority("Server thread", 5);
         }
      } else {
         minecraftThread.setPriority(10);
         setThreadPriority("Server thread", 5);
      }

   }

   private static void setThreadPriority(String s, int i) {
      try {
         ThreadGroup threadgroup = Thread.currentThread().getThreadGroup();
         if(threadgroup == null) {
            return;
         }

         int j = (threadgroup.activeCount() + 10) * 2;
         Thread[] athread = new Thread[j];
         threadgroup.enumerate(athread, false);

         for(int k = 0; k < athread.length; ++k) {
            Thread thread = athread[k];
            if(thread != null && thread.getName().startsWith(s)) {
               thread.setPriority(i);
            }
         }
      } catch (Throwable throwable) {
         warn(throwable.getClass().getName() + ": " + throwable.getMessage());
      }

   }

   public static boolean isMinecraftThread() {
      return Thread.currentThread() == minecraftThread;
   }

   private static void startVersionCheckThread() {
      VersionCheckThread versioncheckthread = new VersionCheckThread();
      versioncheckthread.start();
   }

   public static boolean isMipmaps() {
      return gameSettings.mipmapLevels > 0;
   }

   public static int getMipmapLevels() {
      return gameSettings.mipmapLevels;
   }

   public static int getMipmapType() {
      switch(gameSettings.ofMipmapType) {
      case 0:
         return 9986;
      case 1:
         return 9986;
      case 2:
         if(isMultiTexture()) {
            return 9985;
         }

         return 9986;
      case 3:
         if(isMultiTexture()) {
            return 9987;
         }

         return 9986;
      default:
         return 9986;
      }
   }

   public static boolean isUseAlphaFunc() {
      float f = getAlphaFuncLevel();
      return f > DEF_ALPHA_FUNC_LEVEL.floatValue() + 1.0E-5F;
   }

   public static float getAlphaFuncLevel() {
      return DEF_ALPHA_FUNC_LEVEL.floatValue();
   }

   public static boolean isFogFancy() {
      return !isFancyFogAvailable()?false:gameSettings.ofFogType == 2;
   }

   public static boolean isFogFast() {
      return gameSettings.ofFogType == 1;
   }

   public static boolean isFogOff() {
      return gameSettings.ofFogType == 3;
   }

   public static float getFogStart() {
      return gameSettings.ofFogStart;
   }

   public static void dbg(String s) {
      LOGGER.info("[OptiFine] " + s);
   }

   public static void warn(String s) {
      LOGGER.warn("[OptiFine] " + s);
   }

   public static void error(String s) {
      LOGGER.error("[OptiFine] " + s);
   }

   public static void log(String s) {
      dbg(s);
   }

   public static int getUpdatesPerFrame() {
      return gameSettings.ofChunkUpdates;
   }

   public static boolean isDynamicUpdates() {
      return gameSettings.ofChunkUpdatesDynamic;
   }

   public static boolean isRainFancy() {
      return gameSettings.ofRain == 0?gameSettings.fancyGraphics:gameSettings.ofRain == 2;
   }

   public static boolean isRainOff() {
      return gameSettings.ofRain == 3;
   }

   public static boolean isCloudsFancy() {
      return gameSettings.ofClouds != 0?gameSettings.ofClouds == 2:(isShaders() && !Shaders.shaderPackClouds.isDefault()?Shaders.shaderPackClouds.isFancy():(texturePackClouds != 0?texturePackClouds == 2:gameSettings.fancyGraphics));
   }

   public static boolean isCloudsOff() {
      return gameSettings.ofClouds != 0?gameSettings.ofClouds == 3:(isShaders() && !Shaders.shaderPackClouds.isDefault()?Shaders.shaderPackClouds.isOff():(texturePackClouds != 0?texturePackClouds == 3:false));
   }

   public static void updateTexturePackClouds() {
      texturePackClouds = 0;
      IResourceManager iresourcemanager = getResourceManager();
      if(iresourcemanager != null) {
         try {
            InputStream inputstream = iresourcemanager.getResource(new ResourceLocation("mcpatcher/color.properties")).getInputStream();
            if(inputstream == null) {
               return;
            }

            Properties properties = new Properties();
            properties.load(inputstream);
            inputstream.close();
            String s = properties.getProperty("clouds");
            if(s == null) {
               return;
            }

            dbg("Texture pack clouds: " + s);
            s = s.toLowerCase();
            if(s.equals("fast")) {
               texturePackClouds = 1;
            }

            if(s.equals("fancy")) {
               texturePackClouds = 2;
            }

            if(s.equals("off")) {
               texturePackClouds = 3;
            }
         } catch (Exception var4) {
            ;
         }

      }
   }

   public static ModelManager getModelManager() {
      return minecraft.getRenderItem().modelManager;
   }

   public static boolean isTreesFancy() {
      return gameSettings.ofTrees == 0?gameSettings.fancyGraphics:gameSettings.ofTrees != 1;
   }

   public static boolean isTreesSmart() {
      return gameSettings.ofTrees == 4;
   }

   public static boolean isCullFacesLeaves() {
      return gameSettings.ofTrees == 0?!gameSettings.fancyGraphics:gameSettings.ofTrees == 4;
   }

   public static boolean isDroppedItemsFancy() {
      return gameSettings.ofDroppedItems == 0?gameSettings.fancyGraphics:gameSettings.ofDroppedItems == 2;
   }

   public static int limit(int i, int j, int k) {
      return i < j?j:(i > k?k:i);
   }

   public static float limit(float f, float f1, float f2) {
      return f < f1?f1:(f > f2?f2:f);
   }

   public static double limit(double d0, double d1, double d2) {
      return d0 < d1?d1:(d0 > d2?d2:d0);
   }

   public static float limitTo1(float f) {
      return f < 0.0F?0.0F:(f > 1.0F?1.0F:f);
   }

   public static boolean isAnimatedWater() {
      return gameSettings.ofAnimatedWater != 2;
   }

   public static boolean isGeneratedWater() {
      return gameSettings.ofAnimatedWater == 1;
   }

   public static boolean isAnimatedPortal() {
      return gameSettings.ofAnimatedPortal;
   }

   public static boolean isAnimatedLava() {
      return gameSettings.ofAnimatedLava != 2;
   }

   public static boolean isGeneratedLava() {
      return gameSettings.ofAnimatedLava == 1;
   }

   public static boolean isAnimatedFire() {
      return gameSettings.ofAnimatedFire;
   }

   public static boolean isAnimatedRedstone() {
      return gameSettings.ofAnimatedRedstone;
   }

   public static boolean isAnimatedExplosion() {
      return gameSettings.ofAnimatedExplosion;
   }

   public static boolean isAnimatedFlame() {
      return gameSettings.ofAnimatedFlame;
   }

   public static boolean isAnimatedSmoke() {
      return gameSettings.ofAnimatedSmoke;
   }

   public static boolean isVoidParticles() {
      return gameSettings.ofVoidParticles;
   }

   public static boolean isWaterParticles() {
      return gameSettings.ofWaterParticles;
   }

   public static boolean isRainSplash() {
      return gameSettings.ofRainSplash;
   }

   public static boolean isPortalParticles() {
      return gameSettings.ofPortalParticles;
   }

   public static boolean isPotionParticles() {
      return gameSettings.ofPotionParticles;
   }

   public static boolean isFireworkParticles() {
      return gameSettings.ofFireworkParticles;
   }

   public static float getAmbientOcclusionLevel() {
      return isShaders() && Shaders.aoLevel >= 0.0F?Shaders.aoLevel:gameSettings.ofAoLevel;
   }

   public static String listToString(List list) {
      return listToString(list, ", ");
   }

   public static String listToString(List list, String s) {
      if(list == null) {
         return "";
      } else {
         StringBuffer stringbuffer = new StringBuffer(list.size() * 5);

         for(int i = 0; i < list.size(); ++i) {
            Object object = list.get(i);
            if(i > 0) {
               stringbuffer.append(s);
            }

            stringbuffer.append(String.valueOf(object));
         }

         return stringbuffer.toString();
      }
   }

   public static String arrayToString(Object[] aobject) {
      return arrayToString(aobject, ", ");
   }

   public static String arrayToString(Object[] aobject, String s) {
      if(aobject == null) {
         return "";
      } else {
         StringBuffer stringbuffer = new StringBuffer(aobject.length * 5);

         for(int i = 0; i < aobject.length; ++i) {
            Object object = aobject[i];
            if(i > 0) {
               stringbuffer.append(s);
            }

            stringbuffer.append(String.valueOf(object));
         }

         return stringbuffer.toString();
      }
   }

   public static String arrayToString(int[] aint) {
      return arrayToString(aint, ", ");
   }

   public static String arrayToString(int[] aint, String s) {
      if(aint == null) {
         return "";
      } else {
         StringBuffer stringbuffer = new StringBuffer(aint.length * 5);

         for(int i = 0; i < aint.length; ++i) {
            int j = aint[i];
            if(i > 0) {
               stringbuffer.append(s);
            }

            stringbuffer.append(String.valueOf(j));
         }

         return stringbuffer.toString();
      }
   }

   public static Minecraft getMinecraft() {
      return minecraft;
   }

   public static TextureManager getTextureManager() {
      return minecraft.getTextureManager();
   }

   public static IResourceManager getResourceManager() {
      return minecraft.getResourceManager();
   }

   public static InputStream getResourceStream(ResourceLocation resourcelocation) throws IOException {
      return getResourceStream(minecraft.getResourceManager(), resourcelocation);
   }

   public static InputStream getResourceStream(IResourceManager iresourcemanager, ResourceLocation resourcelocation) throws IOException {
      IResource iresource = iresourcemanager.getResource(resourcelocation);
      return iresource == null?null:iresource.getInputStream();
   }

   public static IResource getResource(ResourceLocation resourcelocation) throws IOException {
      return minecraft.getResourceManager().getResource(resourcelocation);
   }

   public static boolean hasResource(ResourceLocation resourcelocation) {
      IResourcePack iresourcepack = getDefiningResourcePack(resourcelocation);
      return iresourcepack != null;
   }

   public static boolean hasResource(IResourceManager iresourcemanager, ResourceLocation resourcelocation) {
      try {
         IResource iresource = iresourcemanager.getResource(resourcelocation);
         return iresource != null;
      } catch (IOException var3) {
         return false;
      }
   }

   public static IResourcePack[] getResourcePacks() {
      ResourcePackRepository resourcepackrepository = minecraft.getResourcePackRepository();
      List list = resourcepackrepository.getRepositoryEntries();
      ArrayList arraylist = new ArrayList();

      for(ResourcePackRepository.Entry resourcepackrepository$entry : (Iterable<ResourcePackRepository.Entry>)(Iterable<?>)list) {
         arraylist.add(resourcepackrepository$entry.getResourcePack());
      }

      if(resourcepackrepository.getResourcePackInstance() != null) {
         arraylist.add(resourcepackrepository.getResourcePackInstance());
      }

      IResourcePack[] airesourcepack = (IResourcePack[])((IResourcePack[])arraylist.toArray(new IResourcePack[arraylist.size()]));
      return airesourcepack;
   }

   public static String getResourcePackNames() {
      if(minecraft.getResourcePackRepository() == null) {
         return "";
      } else {
         IResourcePack[] airesourcepack = getResourcePacks();
         if(airesourcepack.length <= 0) {
            return getDefaultResourcePack().getPackName();
         } else {
            String[] astring = new String[airesourcepack.length];

            for(int i = 0; i < airesourcepack.length; ++i) {
               astring[i] = airesourcepack[i].getPackName();
            }

            String s = arrayToString((Object[])astring);
            return s;
         }
      }
   }

   public static DefaultResourcePack getDefaultResourcePack() {
      if(defaultResourcePackLazy == null) {
         Minecraft minecraftx = Minecraft.getMinecraft();
         defaultResourcePackLazy = (DefaultResourcePack)Reflector.getFieldValue(minecraftx, Reflector.Minecraft_defaultResourcePack);
         if(defaultResourcePackLazy == null) {
            ResourcePackRepository resourcepackrepository = minecraftx.getResourcePackRepository();
            if(resourcepackrepository != null) {
               defaultResourcePackLazy = (DefaultResourcePack)resourcepackrepository.rprDefaultResourcePack;
            }
         }
      }

      return defaultResourcePackLazy;
   }

   public static boolean isFromDefaultResourcePack(ResourceLocation resourcelocation) {
      IResourcePack iresourcepack = getDefiningResourcePack(resourcelocation);
      return iresourcepack == getDefaultResourcePack();
   }

   public static IResourcePack getDefiningResourcePack(ResourceLocation resourcelocation) {
      ResourcePackRepository resourcepackrepository = minecraft.getResourcePackRepository();
      IResourcePack iresourcepack = resourcepackrepository.getResourcePackInstance();
      if(iresourcepack != null && iresourcepack.resourceExists(resourcelocation)) {
         return iresourcepack;
      } else {
         List list = (List)Reflector.getFieldValue(resourcepackrepository, Reflector.ResourcePackRepository_repositoryEntries);
         if(list != null) {
            for(int i = list.size() - 1; i >= 0; --i) {
               ResourcePackRepository.Entry resourcepackrepository$entry = (ResourcePackRepository.Entry)list.get(i);
               IResourcePack iresourcepack1 = resourcepackrepository$entry.getResourcePack();
               if(iresourcepack1.resourceExists(resourcelocation)) {
                  return iresourcepack1;
               }
            }
         }

         return getDefaultResourcePack().resourceExists(resourcelocation)?getDefaultResourcePack():null;
      }
   }

   public static RenderGlobal getRenderGlobal() {
      return minecraft.renderGlobal;
   }

   public static boolean isBetterGrass() {
      return gameSettings.ofBetterGrass != 3;
   }

   public static boolean isBetterGrassFancy() {
      return gameSettings.ofBetterGrass == 2;
   }

   public static boolean isWeatherEnabled() {
      return gameSettings.ofWeather;
   }

   public static boolean isSkyEnabled() {
      return gameSettings.ofSky;
   }

   public static boolean isSunMoonEnabled() {
      return gameSettings.ofSunMoon;
   }

   public static boolean isSunTexture() {
      return !isSunMoonEnabled()?false:!isShaders() || Shaders.isSun();
   }

   public static boolean isMoonTexture() {
      return !isSunMoonEnabled()?false:!isShaders() || Shaders.isMoon();
   }

   public static boolean isVignetteEnabled() {
      return isShaders() && !Shaders.isVignette()?false:(gameSettings.ofVignette == 0?gameSettings.fancyGraphics:gameSettings.ofVignette == 2);
   }

   public static boolean isStarsEnabled() {
      return gameSettings.ofStars;
   }

   public static void sleep(long i) {
      try {
         Thread.sleep(i);
      } catch (InterruptedException interruptedexception) {
         interruptedexception.printStackTrace();
      }

   }

   public static boolean isTimeDayOnly() {
      return gameSettings.ofTime == 1;
   }

   public static boolean isTimeDefault() {
      return gameSettings.ofTime == 0;
   }

   public static boolean isTimeNightOnly() {
      return gameSettings.ofTime == 2;
   }

   public static boolean isClearWater() {
      return gameSettings.ofClearWater;
   }

   public static int getAnisotropicFilterLevel() {
      return gameSettings.ofAfLevel;
   }

   public static boolean isAnisotropicFiltering() {
      return getAnisotropicFilterLevel() > 1;
   }

   public static int getAntialiasingLevel() {
      return antialiasingLevel;
   }

   public static boolean isAntialiasing() {
      return getAntialiasingLevel() > 0;
   }

   public static boolean isAntialiasingConfigured() {
      return getGameSettings().ofAaLevel > 0;
   }

   public static boolean isMultiTexture() {
      return getAnisotropicFilterLevel() > 1?true:getAntialiasingLevel() > 0;
   }

   public static boolean between(int i, int j, int k) {
      return i >= j && i <= k;
   }

   public static boolean isDrippingWaterLava() {
      return gameSettings.ofDrippingWaterLava;
   }

   public static boolean isBetterSnow() {
      return gameSettings.ofBetterSnow;
   }

   public static Dimension getFullscreenDimension() {
      if(desktopDisplayMode == null) {
         return null;
      } else if(gameSettings == null) {
         return new Dimension(desktopDisplayMode.getWidth(), desktopDisplayMode.getHeight());
      } else {
         String s = gameSettings.ofFullscreenMode;
         if(s.equals("Default")) {
            return new Dimension(desktopDisplayMode.getWidth(), desktopDisplayMode.getHeight());
         } else {
            String[] astring = tokenize(s, " x");
            return astring.length < 2?new Dimension(desktopDisplayMode.getWidth(), desktopDisplayMode.getHeight()):new Dimension(parseInt(astring[0], -1), parseInt(astring[1], -1));
         }
      }
   }

   public static int parseInt(String s, int i) {
      try {
         if(s == null) {
            return i;
         } else {
            s = s.trim();
            return Integer.parseInt(s);
         }
      } catch (NumberFormatException var3) {
         return i;
      }
   }

   public static float parseFloat(String s, float f) {
      try {
         if(s == null) {
            return f;
         } else {
            s = s.trim();
            return Float.parseFloat(s);
         }
      } catch (NumberFormatException var3) {
         return f;
      }
   }

   public static boolean parseBoolean(String s, boolean flag) {
      try {
         if(s == null) {
            return flag;
         } else {
            s = s.trim();
            return Boolean.parseBoolean(s);
         }
      } catch (NumberFormatException var3) {
         return flag;
      }
   }

   public static String[] tokenize(String s, String s1) {
      StringTokenizer stringtokenizer = new StringTokenizer(s, s1);
      ArrayList arraylist = new ArrayList();

      while(stringtokenizer.hasMoreTokens()) {
         String s2 = stringtokenizer.nextToken();
         arraylist.add(s2);
      }

      String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      return astring;
   }

   public static DisplayMode getDesktopDisplayMode() {
      return desktopDisplayMode;
   }

   public static DisplayMode[] getDisplayModes() {
      if(displayModes == null) {
         try {
            DisplayMode[] adisplaymode = Display.getAvailableDisplayModes();
            Set set = getDisplayModeDimensions(adisplaymode);
            ArrayList arraylist = new ArrayList();

            for(Dimension dimension : (Iterable<Dimension>)(Iterable<?>)set) {
               DisplayMode[] adisplaymode1 = getDisplayModes(adisplaymode, dimension);
               DisplayMode displaymode = getDisplayMode(adisplaymode1, desktopDisplayMode);
               if(displaymode != null) {
                  arraylist.add(displaymode);
               }
            }

            DisplayMode[] adisplaymode2 = (DisplayMode[])((DisplayMode[])arraylist.toArray(new DisplayMode[arraylist.size()]));
            Arrays.sort(adisplaymode2, new DisplayModeComparator());
            return adisplaymode2;
         } catch (Exception exception) {
            exception.printStackTrace();
            displayModes = new DisplayMode[]{desktopDisplayMode};
         }
      }

      return displayModes;
   }

   public static DisplayMode getLargestDisplayMode() {
      DisplayMode[] adisplaymode = getDisplayModes();
      if(adisplaymode != null && adisplaymode.length >= 1) {
         DisplayMode displaymode = adisplaymode[adisplaymode.length - 1];
         return desktopDisplayMode.getWidth() > displaymode.getWidth()?desktopDisplayMode:(desktopDisplayMode.getWidth() == displaymode.getWidth() && desktopDisplayMode.getHeight() > displaymode.getHeight()?desktopDisplayMode:displaymode);
      } else {
         return desktopDisplayMode;
      }
   }

   private static Set<Dimension> getDisplayModeDimensions(DisplayMode[] adisplaymode) {
      HashSet hashset = new HashSet();

      for(int i = 0; i < adisplaymode.length; ++i) {
         DisplayMode displaymode = adisplaymode[i];
         Dimension dimension = new Dimension(displaymode.getWidth(), displaymode.getHeight());
         hashset.add(dimension);
      }

      return hashset;
   }

   private static DisplayMode[] getDisplayModes(DisplayMode[] adisplaymode, Dimension dimension) {
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < adisplaymode.length; ++i) {
         DisplayMode displaymode = adisplaymode[i];
         if((double)displaymode.getWidth() == dimension.getWidth() && (double)displaymode.getHeight() == dimension.getHeight()) {
            arraylist.add(displaymode);
         }
      }

      DisplayMode[] adisplaymode1 = (DisplayMode[])((DisplayMode[])arraylist.toArray(new DisplayMode[arraylist.size()]));
      return adisplaymode1;
   }

   private static DisplayMode getDisplayMode(DisplayMode[] adisplaymode, DisplayMode displaymode) {
      if(displaymode != null) {
         for(int i = 0; i < adisplaymode.length; ++i) {
            DisplayMode displaymode1 = adisplaymode[i];
            if(displaymode1.getBitsPerPixel() == displaymode.getBitsPerPixel() && displaymode1.getFrequency() == displaymode.getFrequency()) {
               return displaymode1;
            }
         }
      }

      if(adisplaymode.length <= 0) {
         return null;
      } else {
         Arrays.sort(adisplaymode, new DisplayModeComparator());
         return adisplaymode[adisplaymode.length - 1];
      }
   }

   public static String[] getDisplayModeNames() {
      DisplayMode[] adisplaymode = getDisplayModes();
      String[] astring = new String[adisplaymode.length];

      for(int i = 0; i < adisplaymode.length; ++i) {
         DisplayMode displaymode = adisplaymode[i];
         String s = "" + displaymode.getWidth() + "x" + displaymode.getHeight();
         astring[i] = s;
      }

      return astring;
   }

   public static DisplayMode getDisplayMode(Dimension dimension) throws LWJGLException {
      DisplayMode[] adisplaymode = getDisplayModes();

      for(int i = 0; i < adisplaymode.length; ++i) {
         DisplayMode displaymode = adisplaymode[i];
         if(displaymode.getWidth() == dimension.width && displaymode.getHeight() == dimension.height) {
            return displaymode;
         }
      }

      return desktopDisplayMode;
   }

   public static boolean isAnimatedTerrain() {
      return gameSettings.ofAnimatedTerrain;
   }

   public static boolean isAnimatedTextures() {
      return gameSettings.ofAnimatedTextures;
   }

   public static boolean isSwampColors() {
      return gameSettings.ofSwampColors;
   }

   public static boolean isRandomMobs() {
      return gameSettings.ofRandomMobs;
   }

   public static void checkGlError(String s) {
      int i = GL11.glGetError();
      if(i != 0) {
         String s1 = GLU.gluErrorString(i);
         error("OpenGlError: " + i + " (" + s1 + "), at: " + s);
      }

   }

   public static boolean isSmoothBiomes() {
      return gameSettings.ofSmoothBiomes;
   }

   public static boolean isCustomColors() {
      return gameSettings.ofCustomColors;
   }

   public static boolean isCustomSky() {
      return gameSettings.ofCustomSky;
   }

   public static boolean isCustomFonts() {
      return gameSettings.ofCustomFonts;
   }

   public static boolean isShowCapes() {
      return gameSettings.ofShowCapes;
   }

   public static boolean isConnectedTextures() {
      return gameSettings.ofConnectedTextures != 3;
   }

   public static boolean isNaturalTextures() {
      return gameSettings.ofNaturalTextures;
   }

   public static boolean isConnectedTexturesFancy() {
      return gameSettings.ofConnectedTextures == 2;
   }

   public static boolean isFastRender() {
      return gameSettings.ofFastRender;
   }

   public static boolean isTranslucentBlocksFancy() {
      return gameSettings.ofTranslucentBlocks == 0?gameSettings.fancyGraphics:gameSettings.ofTranslucentBlocks == 2;
   }

   public static boolean isShaders() {
      return Shaders.shaderPackLoaded;
   }

   public static String[] readLines(File file1) throws IOException {
      FileInputStream fileinputstream = new FileInputStream(file1);
      return readLines((InputStream)fileinputstream);
   }

   public static String[] readLines(InputStream inputstream) throws IOException {
      ArrayList arraylist = new ArrayList();
      InputStreamReader inputstreamreader = new InputStreamReader(inputstream, "ASCII");
      BufferedReader bufferedreader = new BufferedReader(inputstreamreader);

      while(true) {
         String s = bufferedreader.readLine();
         if(s == null) {
            String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
            return astring;
         }

         arraylist.add(s);
      }
   }

   public static String readFile(File file1) throws IOException {
      FileInputStream fileinputstream = new FileInputStream(file1);
      return readInputStream(fileinputstream, "ASCII");
   }

   public static String readInputStream(InputStream inputstream) throws IOException {
      return readInputStream(inputstream, "ASCII");
   }

   public static String readInputStream(InputStream inputstream, String s) throws IOException {
      InputStreamReader inputstreamreader = new InputStreamReader(inputstream, s);
      BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
      StringBuffer stringbuffer = new StringBuffer();

      while(true) {
         String s1 = bufferedreader.readLine();
         if(s1 == null) {
            return stringbuffer.toString();
         }

         stringbuffer.append(s1);
         stringbuffer.append("\n");
      }
   }

   public static byte[] readAll(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      byte[] abyte = new byte[1024];

      while(true) {
         int i = inputstream.read(abyte);
         if(i < 0) {
            inputstream.close();
            byte[] abyte1 = bytearrayoutputstream.toByteArray();
            return abyte1;
         }

         bytearrayoutputstream.write(abyte, 0, i);
      }
   }

   public static GameSettings getGameSettings() {
      return gameSettings;
   }

   public static String getNewRelease() {
      return newRelease;
   }

   public static void setNewRelease(String s) {
      newRelease = s;
   }

   public static int compareRelease(String s, String s1) {
      String[] astring = splitRelease(s);
      String[] astring1 = splitRelease(s1);
      String s2 = astring[0];
      String s3 = astring1[0];
      if(!s2.equals(s3)) {
         return s2.compareTo(s3);
      } else {
         int i = parseInt(astring[1], -1);
         int j = parseInt(astring1[1], -1);
         if(i != j) {
            return i - j;
         } else {
            String s4 = astring[2];
            String s5 = astring1[2];
            if(!s4.equals(s5)) {
               if(s4.isEmpty()) {
                  return 1;
               }

               if(s5.isEmpty()) {
                  return -1;
               }
            }

            return s4.compareTo(s5);
         }
      }
   }

   private static String[] splitRelease(String s) {
      if(s != null && s.length() > 0) {
         Pattern pattern = Pattern.compile("([A-Z])([0-9]+)(.*)");
         Matcher matcher = pattern.matcher(s);
         if(!matcher.matches()) {
            return new String[]{"", "", ""};
         } else {
            String s1 = normalize(matcher.group(1));
            String s2 = normalize(matcher.group(2));
            String s3 = normalize(matcher.group(3));
            return new String[]{s1, s2, s3};
         }
      } else {
         return new String[]{"", "", ""};
      }
   }

   public static int intHash(int i) {
      i = i ^ 61 ^ i >> 16;
      i = i + (i << 3);
      i = i ^ i >> 4;
      i = i * 668265261;
      i = i ^ i >> 15;
      return i;
   }

   public static int getRandom(BlockPos blockpos, int i) {
      int j = intHash(i + 37);
      j = intHash(j + blockpos.getX());
      j = intHash(j + blockpos.getZ());
      j = intHash(j + blockpos.getY());
      return j;
   }

   public static WorldServer getWorldServer() {
      WorldClient worldclient = minecraft.theWorld;
      if(worldclient == null) {
         return null;
      } else if(!minecraft.isIntegratedServerRunning()) {
         return null;
      } else {
         IntegratedServer integratedserver = minecraft.getIntegratedServer();
         if(integratedserver == null) {
            return null;
         } else {
            WorldProvider worldprovider = worldclient.provider;
            if(worldprovider == null) {
               return null;
            } else {
               int i = worldprovider.getDimensionId();

               try {
                  WorldServer worldserver = integratedserver.worldServerForDimension(i);
                  return worldserver;
               } catch (NullPointerException var5) {
                  return null;
               }
            }
         }
      }
   }

   public static Entity getIntegratedServerEntity(UUID uuid) {
      WorldServer worldserver = getWorldServer();
      if(worldserver == null) {
         return null;
      } else {
         Entity entity = worldserver.getEntityFromUuid(uuid);
         return entity == null?null:entity;
      }
   }

   public static int getAvailableProcessors() {
      return availableProcessors;
   }

   public static void updateAvailableProcessors() {
      availableProcessors = Runtime.getRuntime().availableProcessors();
   }

   public static boolean isSingleProcessor() {
      return getAvailableProcessors() <= 1;
   }

   public static boolean isSmoothWorld() {
      return gameSettings.ofSmoothWorld;
   }

   public static boolean isLazyChunkLoading() {
      return gameSettings.ofLazyChunkLoading;
   }

   public static boolean isDynamicFov() {
      return gameSettings.ofDynamicFov;
   }

   public static boolean isAlternateBlocks() {
      return gameSettings.allowBlockAlternatives;
   }

   public static int getChunkViewDistance() {
      if(gameSettings == null) {
         return 10;
      } else {
         int i = gameSettings.renderDistanceChunks;
         return i;
      }
   }

   public static boolean equals(Object object, Object object1) {
      return object == object1?true:(object == null?false:object.equals(object1));
   }

   public static boolean equalsOne(Object object, Object[] aobject) {
      if(aobject == null) {
         return false;
      } else {
         for(int i = 0; i < aobject.length; ++i) {
            Object object1 = aobject[i];
            if(equals(object, object1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean equalsOne(int i, int[] aint) {
      for(int j = 0; j < aint.length; ++j) {
         if(aint[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSameOne(Object object, Object[] aobject) {
      if(aobject == null) {
         return false;
      } else {
         for(int i = 0; i < aobject.length; ++i) {
            Object object1 = aobject[i];
            if(object == object1) {
               return true;
            }
         }

         return false;
      }
   }

   public static String normalize(String s) {
      return s == null?"":s;
   }

   public static void checkDisplaySettings() {
      int i = getAntialiasingLevel();
      if(i > 0) {
         DisplayMode displaymode = Display.getDisplayMode();
         dbg("FSAA Samples: " + i);

         try {
            Display.destroy();
            Display.setDisplayMode(displaymode);
            Display.create((new PixelFormat()).withDepthBits(24).withSamples(i));
            Display.setResizable(false);
            Display.setResizable(true);
         } catch (LWJGLException lwjglexception2) {
            warn("Error setting FSAA: " + i + "x");
            lwjglexception2.printStackTrace();

            try {
               Display.setDisplayMode(displaymode);
               Display.create((new PixelFormat()).withDepthBits(24));
               Display.setResizable(false);
               Display.setResizable(true);
            } catch (LWJGLException lwjglexception1) {
               lwjglexception1.printStackTrace();

               try {
                  Display.setDisplayMode(displaymode);
                  Display.create();
                  Display.setResizable(false);
                  Display.setResizable(true);
               } catch (LWJGLException lwjglexception) {
                  lwjglexception.printStackTrace();
               }
            }
         }

         if(!Minecraft.isRunningOnMac && getDefaultResourcePack() != null) {
            InputStream inputstream = null;
            InputStream inputstream1 = null;

            try {
               inputstream = getDefaultResourcePack().getInputStreamAssets(new ResourceLocation("icons/icon_16x16.png"));
               inputstream1 = getDefaultResourcePack().getInputStreamAssets(new ResourceLocation("icons/icon_32x32.png"));
               if(inputstream != null && inputstream1 != null) {
                  Display.setIcon(new ByteBuffer[]{readIconImage(inputstream), readIconImage(inputstream1)});
               }
            } catch (IOException ioexception) {
               warn("Error setting window icon: " + ioexception.getClass().getName() + ": " + ioexception.getMessage());
            } finally {
               IOUtils.closeQuietly(inputstream);
               IOUtils.closeQuietly(inputstream1);
            }
         }
      }

   }

   private static ByteBuffer readIconImage(InputStream inputstream) throws IOException {
      BufferedImage bufferedimage = ImageIO.read(inputstream);
      int[] aint = bufferedimage.getRGB(0, 0, bufferedimage.getWidth(), bufferedimage.getHeight(), (int[])null, 0, bufferedimage.getWidth());
      ByteBuffer bytebuffer = ByteBuffer.allocate(4 * aint.length);

      for(int i : aint) {
         bytebuffer.putInt(i << 8 | i >> 24 & 255);
      }

      bytebuffer.flip();
      return bytebuffer;
   }

   public static void checkDisplayMode() {
      try {
         if(minecraft.isFullScreen()) {
            if(fullscreenModeChecked) {
               return;
            }

            fullscreenModeChecked = true;
            desktopModeChecked = false;
            DisplayMode displaymode = Display.getDisplayMode();
            Dimension dimension = getFullscreenDimension();
            if(dimension == null) {
               return;
            }

            if(displaymode.getWidth() == dimension.width && displaymode.getHeight() == dimension.height) {
               return;
            }

            DisplayMode displaymode1 = getDisplayMode(dimension);
            if(displaymode1 == null) {
               return;
            }

            Display.setDisplayMode(displaymode1);
            minecraft.displayWidth = Display.getDisplayMode().getWidth();
            minecraft.displayHeight = Display.getDisplayMode().getHeight();
            if(minecraft.displayWidth <= 0) {
               minecraft.displayWidth = 1;
            }

            if(minecraft.displayHeight <= 0) {
               minecraft.displayHeight = 1;
            }

            if(minecraft.currentScreen != null) {
               ScaledResolution scaledresolution = new ScaledResolution(minecraft);
               int i = scaledresolution.getScaledWidth();
               int j = scaledresolution.getScaledHeight();
               minecraft.currentScreen.setWorldAndResolution(minecraft, i, j);
            }

            minecraft.loadingScreen = new LoadingScreenRenderer(minecraft);
            updateFramebufferSize();
            Display.setFullscreen(true);
            minecraft.gameSettings.updateVSync();
            GlStateManager.enableTexture2D();
         } else {
            if(desktopModeChecked) {
               return;
            }

            desktopModeChecked = true;
            fullscreenModeChecked = false;
            minecraft.gameSettings.updateVSync();
            Display.update();
            GlStateManager.enableTexture2D();
            Display.setResizable(false);
            Display.setResizable(true);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         gameSettings.ofFullscreenMode = "Default";
         gameSettings.saveOfOptions();
      }

   }

   public static void updateFramebufferSize() {
      minecraft.getFramebuffer().createBindFramebuffer(minecraft.displayWidth, minecraft.displayHeight);
      if(minecraft.entityRenderer != null) {
         minecraft.entityRenderer.updateShaderGroupSize(minecraft.displayWidth, minecraft.displayHeight);
      }

   }

   public static Object[] addObjectToArray(Object[] aobject, Object object) {
      if(aobject == null) {
         throw new NullPointerException("The given array is NULL");
      } else {
         int i = aobject.length;
         int j = i + 1;
         Object[] aobject1 = (Object[])((Object[])Array.newInstance(aobject.getClass().getComponentType(), j));
         System.arraycopy(aobject, 0, aobject1, 0, i);
         aobject1[i] = object;
         return aobject1;
      }
   }

   public static Object[] addObjectToArray(Object[] aobject, Object object, int i) {
      ArrayList arraylist = new ArrayList(Arrays.asList(aobject));
      arraylist.add(i, object);
      Object[] aobject1 = (Object[])((Object[])Array.newInstance(aobject.getClass().getComponentType(), arraylist.size()));
      return arraylist.toArray(aobject1);
   }

   public static Object[] addObjectsToArray(Object[] aobject, Object[] aobject1) {
      if(aobject == null) {
         throw new NullPointerException("The given array is NULL");
      } else if(aobject1.length == 0) {
         return aobject;
      } else {
         int i = aobject.length;
         int j = i + aobject1.length;
         Object[] aobject2 = (Object[])((Object[])Array.newInstance(aobject.getClass().getComponentType(), j));
         System.arraycopy(aobject, 0, aobject2, 0, i);
         System.arraycopy(aobject1, 0, aobject2, i, aobject1.length);
         return aobject2;
      }
   }

   public static boolean isCustomItems() {
      return gameSettings.ofCustomItems;
   }

   public static void drawFps() {
      int i = Minecraft.getDebugFPS();
      String s = getUpdates(minecraft.debug);
      int j = minecraft.renderGlobal.getCountActiveRenderers();
      int k = minecraft.renderGlobal.getCountEntitiesRendered();
      int l = minecraft.renderGlobal.getCountTileEntitiesRendered();
      String s1 = "" + i + " fps, C: " + j + ", E: " + k + "+" + l + ", U: " + s;
      minecraft.fontRendererObj.drawString(s1, 2, 2, -2039584);
   }

   private static String getUpdates(String s) {
      int i = s.indexOf(40);
      if(i < 0) {
         return "";
      } else {
         int j = s.indexOf(32, i);
         return j < 0?"":s.substring(i + 1, j);
      }
   }

   public static int getBitsOs() {
      String s = System.getenv("ProgramFiles(X86)");
      return s != null?64:32;
   }

   public static int getBitsJre() {
      String[] astring = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         String s1 = System.getProperty(s);
         if(s1 != null && s1.contains("64")) {
            return 64;
         }
      }

      return 32;
   }

   public static boolean isNotify64BitJava() {
      return notify64BitJava;
   }

   public static void setNotify64BitJava(boolean flag) {
      notify64BitJava = flag;
   }

   public static boolean isConnectedModels() {
      return false;
   }

   public static void showGuiMessage(String s, String s1) {
      GuiMessage guimessage = new GuiMessage(minecraft.currentScreen, s, s1);
      minecraft.displayGuiScreen(guimessage);
   }

   public static int[] addIntToArray(int[] aint, int i) {
      return addIntsToArray(aint, new int[]{i});
   }

   public static int[] addIntsToArray(int[] aint, int[] aint1) {
      if(aint != null && aint1 != null) {
         int i = aint.length;
         int j = i + aint1.length;
         int[] aint2 = new int[j];
         System.arraycopy(aint, 0, aint2, 0, i);

         for(int k = 0; k < aint1.length; ++k) {
            aint2[k + i] = aint1[k];
         }

         return aint2;
      } else {
         throw new NullPointerException("The given array is NULL");
      }
   }

   public static DynamicTexture getMojangLogoTexture(DynamicTexture dynamictexture) {
      try {
         ResourceLocation resourcelocation = new ResourceLocation("textures/gui/title/mojang.png");
         InputStream inputstream = getResourceStream(resourcelocation);
         if(inputstream == null) {
            return dynamictexture;
         } else {
            BufferedImage bufferedimage = ImageIO.read(inputstream);
            if(bufferedimage == null) {
               return dynamictexture;
            } else {
               DynamicTexture dynamictexture1 = new DynamicTexture(bufferedimage);
               return dynamictexture1;
            }
         }
      } catch (Exception exception) {
         warn(exception.getClass().getName() + ": " + exception.getMessage());
         return dynamictexture;
      }
   }

   public static void writeFile(File file1, String s) throws IOException {
      FileOutputStream fileoutputstream = new FileOutputStream(file1);
      byte[] abyte = s.getBytes("ASCII");
      fileoutputstream.write(abyte);
      fileoutputstream.close();
   }

   public static TextureMap getTextureMap() {
      return getMinecraft().getTextureMapBlocks();
   }

   public static boolean isDynamicLights() {
      return gameSettings.ofDynamicLights != 3;
   }

   public static boolean isDynamicLightsFast() {
      return gameSettings.ofDynamicLights == 1;
   }

   public static boolean isDynamicHandLight() {
      return !isDynamicLights()?false:(isShaders()?Shaders.isDynamicHandLight():true);
   }

   public static boolean isCustomGuis() {
      return gameSettings.ofCustomGuis;
   }

   public static int[] toPrimitive(Integer[] ainteger) {
      if(ainteger == null) {
         return null;
      } else if(ainteger.length == 0) {
         return new int[0];
      } else {
         int[] aint = new int[ainteger.length];

         for(int i = 0; i < aint.length; ++i) {
            aint[i] = ainteger[i].intValue();
         }

         return aint;
      }
   }
}
