package shadersmod.client;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import optifine.Config;
import optifine.Lang;
import optifine.TooltipManager;
import optifine.TooltipProviderEnumShaderOptions;
import org.lwjgl.Sys;
import shadersmod.client.EnumShaderOption;
import shadersmod.client.GuiButtonEnumShaderOption;
import shadersmod.client.GuiShaderOptions;
import shadersmod.client.GuiSlotShaders;
import shadersmod.client.Shaders;
import shadersmod.client.ShadersTex;

public class GuiShaders extends GuiScreen {
   protected GuiScreen parentGui;
   protected String screenTitle = "Shaders";
   private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderEnumShaderOptions());
   private int updateTimer = -1;
   private GuiSlotShaders shaderList;
   private boolean saved = false;
   private static float[] QUALITY_MULTIPLIERS = new float[]{0.5F, 0.70710677F, 1.0F, 1.4142135F, 2.0F};
   private static String[] QUALITY_MULTIPLIER_NAMES = new String[]{"0.5x", "0.7x", "1x", "1.5x", "2x"};
   private static float[] HAND_DEPTH_VALUES = new float[]{0.0625F, 0.125F, 0.25F};
   private static String[] HAND_DEPTH_NAMES = new String[]{"0.5x", "1x", "2x"};
   public static final int EnumOS_UNKNOWN = 0;
   public static final int EnumOS_WINDOWS = 1;
   public static final int EnumOS_OSX = 2;
   public static final int EnumOS_SOLARIS = 3;
   public static final int EnumOS_LINUX = 4;

   public GuiShaders(GuiScreen guiscreen, GameSettings var2) {
      this.parentGui = guiscreen;
   }

   public void initGui() {
      this.screenTitle = I18n.format("of.options.shadersTitle", new Object[0]);
      if(Shaders.shadersConfig == null) {
         Shaders.loadConfig();
      }

      byte b0 = 120;
      byte b1 = 20;
      int i = this.width - b0 - 10;
      byte b2 = 30;
      byte b3 = 20;
      int j = this.width - b0 - 20;
      this.shaderList = new GuiSlotShaders(this, j, this.height, b2, this.height - 50, 16);
      this.shaderList.registerScrollButtons(7, 8);
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.ANTIALIASING, i, 0 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.NORMAL_MAP, i, 1 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.SPECULAR_MAP, i, 2 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.RENDER_RES_MUL, i, 3 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.SHADOW_RES_MUL, i, 4 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.HAND_DEPTH_MUL, i, 5 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_HAND_LIGHT, i, 6 * b3 + b2, b0, b1));
      this.buttonList.add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_LIGHTING, i, 7 * b3 + b2, b0, b1));
      int k = Math.min(150, j / 2 - 10);
      this.buttonList.add(new GuiButton(201, j / 4 - k / 2, this.height - 25, k, b1, Lang.get("of.options.shaders.shadersFolder")));
      this.buttonList.add(new GuiButton(202, j / 4 * 3 - k / 2, this.height - 25, k, b1, I18n.format("gui.done", new Object[0])));
      this.buttonList.add(new GuiButton(203, i, this.height - 25, b0, b1, Lang.get("of.options.shaders.shaderOptions")));
      this.updateButtons();
   }

   public void updateButtons() {
      boolean flag = Config.isShaders();

      for(GuiButton guibutton : this.buttonList) {
         if(guibutton.id != 201 && guibutton.id != 202 && guibutton.id != EnumShaderOption.ANTIALIASING.ordinal()) {
            guibutton.enabled = flag;
         }
      }

   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      this.shaderList.handleMouseInput();
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton instanceof GuiButtonEnumShaderOption) {
            GuiButtonEnumShaderOption guibuttonenumshaderoption = (GuiButtonEnumShaderOption)guibutton;
            switch(guibuttonenumshaderoption.getEnumShaderOption()) {
            case ANTIALIASING:
               Shaders.nextAntialiasingLevel();
               Shaders.uninit();
               break;
            case NORMAL_MAP:
               Shaders.configNormalMap = !Shaders.configNormalMap;
               Shaders.uninit();
               this.mc.scheduleResourcesRefresh();
               break;
            case SPECULAR_MAP:
               Shaders.configSpecularMap = !Shaders.configSpecularMap;
               Shaders.uninit();
               this.mc.scheduleResourcesRefresh();
               break;
            case RENDER_RES_MUL:
               float f2 = Shaders.configRenderResMul;
               float[] afloat2 = QUALITY_MULTIPLIERS;
               String[] astring2 = QUALITY_MULTIPLIER_NAMES;
               int k = getValueIndex(f2, afloat2);
               if(isShiftKeyDown()) {
                  --k;
                  if(k < 0) {
                     k = afloat2.length - 1;
                  }
               } else {
                  ++k;
                  if(k >= afloat2.length) {
                     k = 0;
                  }
               }

               Shaders.configRenderResMul = afloat2[k];
               Shaders.uninit();
               Shaders.scheduleResize();
               break;
            case SHADOW_RES_MUL:
               float f1 = Shaders.configShadowResMul;
               float[] afloat1 = QUALITY_MULTIPLIERS;
               String[] astring1 = QUALITY_MULTIPLIER_NAMES;
               int j = getValueIndex(f1, afloat1);
               if(isShiftKeyDown()) {
                  --j;
                  if(j < 0) {
                     j = afloat1.length - 1;
                  }
               } else {
                  ++j;
                  if(j >= afloat1.length) {
                     j = 0;
                  }
               }

               Shaders.configShadowResMul = afloat1[j];
               Shaders.uninit();
               Shaders.scheduleResizeShadow();
               break;
            case HAND_DEPTH_MUL:
               float f = Shaders.configHandDepthMul;
               float[] afloat = HAND_DEPTH_VALUES;
               String[] astring = HAND_DEPTH_NAMES;
               int i = getValueIndex(f, afloat);
               if(isShiftKeyDown()) {
                  --i;
                  if(i < 0) {
                     i = afloat.length - 1;
                  }
               } else {
                  ++i;
                  if(i >= afloat.length) {
                     i = 0;
                  }
               }

               Shaders.configHandDepthMul = afloat[i];
               Shaders.uninit();
               break;
            case OLD_HAND_LIGHT:
               Shaders.configOldHandLight.nextValue();
               Shaders.uninit();
               break;
            case OLD_LIGHTING:
               Shaders.configOldLighting.nextValue();
               Shaders.updateBlockLightLevel();
               Shaders.uninit();
               this.mc.scheduleResourcesRefresh();
               break;
            case TWEAK_BLOCK_DAMAGE:
               Shaders.configTweakBlockDamage = !Shaders.configTweakBlockDamage;
               break;
            case CLOUD_SHADOW:
               Shaders.configCloudShadow = !Shaders.configCloudShadow;
               break;
            case TEX_MIN_FIL_B:
               Shaders.configTexMinFilB = (Shaders.configTexMinFilB + 1) % 3;
               Shaders.configTexMinFilN = Shaders.configTexMinFilS = Shaders.configTexMinFilB;
               guibutton.displayString = "Tex Min: " + Shaders.texMinFilDesc[Shaders.configTexMinFilB];
               ShadersTex.updateTextureMinMagFilter();
               break;
            case TEX_MAG_FIL_N:
               Shaders.configTexMagFilN = (Shaders.configTexMagFilN + 1) % 2;
               guibutton.displayString = "Tex_n Mag: " + Shaders.texMagFilDesc[Shaders.configTexMagFilN];
               ShadersTex.updateTextureMinMagFilter();
               break;
            case TEX_MAG_FIL_S:
               Shaders.configTexMagFilS = (Shaders.configTexMagFilS + 1) % 2;
               guibutton.displayString = "Tex_s Mag: " + Shaders.texMagFilDesc[Shaders.configTexMagFilS];
               ShadersTex.updateTextureMinMagFilter();
               break;
            case SHADOW_CLIP_FRUSTRUM:
               Shaders.configShadowClipFrustrum = !Shaders.configShadowClipFrustrum;
               guibutton.displayString = "ShadowClipFrustrum: " + toStringOnOff(Shaders.configShadowClipFrustrum);
               ShadersTex.updateTextureMinMagFilter();
            }

            guibuttonenumshaderoption.updateButtonText();
         } else {
            switch(guibutton.id) {
            case 201:
               switch(getOSType()) {
               case 1:
                  String s = String.format("cmd.exe /C start \"Open file\" \"%s\"", new Object[]{Shaders.shaderpacksdir.getAbsolutePath()});

                  try {
                     Runtime.getRuntime().exec(s);
                     return;
                  } catch (IOException ioexception) {
                     ioexception.printStackTrace();
                     break;
                  }
               case 2:
                  try {
                     Runtime.getRuntime().exec(new String[]{"/usr/bin/open", Shaders.shaderpacksdir.getAbsolutePath()});
                     return;
                  } catch (IOException ioexception1) {
                     ioexception1.printStackTrace();
                  }
               }

               boolean flag = false;

               try {
                  Class oclass = Class.forName("java.awt.Desktop");
                  Object object = oclass.getMethod("getDesktop", new Class[0]).invoke((Object)null, new Object[0]);
                  oclass.getMethod("browse", new Class[]{URI.class}).invoke(object, new Object[]{(new File(this.mc.mcDataDir, Shaders.shaderpacksdirname)).toURI()});
               } catch (Throwable throwable) {
                  throwable.printStackTrace();
                  flag = true;
               }

               if(flag) {
                  Config.dbg("Opening via system class!");
                  Sys.openURL("file://" + Shaders.shaderpacksdir.getAbsolutePath());
               }
               break;
            case 202:
               new File(Shaders.shadersdir, "current.cfg");
               Shaders.storeConfig();
               this.saved = true;
               this.mc.displayGuiScreen(this.parentGui);
               break;
            case 203:
               GuiShaderOptions guishaderoptions = new GuiShaderOptions(this, Config.getGameSettings());
               Config.getMinecraft().displayGuiScreen(guishaderoptions);
               break;
            default:
               this.shaderList.actionPerformed(guibutton);
            }

         }
      }
   }

   public void onGuiClosed() {
      super.onGuiClosed();
      if(!this.saved) {
         Shaders.storeConfig();
      }

   }

   public void drawScreen(int i, int j, float f) {
      this.drawDefaultBackground();
      this.shaderList.drawScreen(i, j, f);
      if(this.updateTimer <= 0) {
         this.shaderList.updateList();
         this.updateTimer += 20;
      }

      this.drawCenteredString(this.fontRendererObj, this.screenTitle + " ", this.width / 2, 15, 16777215);
      String s = "OpenGL: " + Shaders.glVersionString + ", " + Shaders.glVendorString + ", " + Shaders.glRendererString;
      int k = this.fontRendererObj.getStringWidth(s);
      if(k < this.width - 5) {
         this.drawCenteredString(this.fontRendererObj, s, this.width / 2, this.height - 40, 8421504);
      } else {
         this.drawString(this.fontRendererObj, s, 5, this.height - 40, 8421504);
      }

      super.drawScreen(i, j, f);
      this.tooltipManager.drawTooltips(i, j, this.buttonList);
   }

   public void updateScreen() {
      super.updateScreen();
      --this.updateTimer;
   }

   public Minecraft getMc() {
      return this.mc;
   }

   public void drawCenteredString(String s, int i, int j, int k) {
      this.drawCenteredString(this.fontRendererObj, s, i, j, k);
   }

   public static String toStringOnOff(boolean flag) {
      String s = Lang.getOn();
      String s1 = Lang.getOff();
      return flag?s:s1;
   }

   public static String toStringAa(int i) {
      return i == 2?"FXAA 2x":(i == 4?"FXAA 4x":Lang.getOff());
   }

   public static String toStringValue(float f, float[] afloat, String[] astring) {
      int i = getValueIndex(f, afloat);
      return astring[i];
   }

   public static int getValueIndex(float f, float[] afloat) {
      for(int i = 0; i < afloat.length; ++i) {
         float f1 = afloat[i];
         if(f1 >= f) {
            return i;
         }
      }

      return afloat.length - 1;
   }

   public static String toStringQuality(float f) {
      return toStringValue(f, QUALITY_MULTIPLIERS, QUALITY_MULTIPLIER_NAMES);
   }

   public static String toStringHandDepth(float f) {
      return toStringValue(f, HAND_DEPTH_VALUES, HAND_DEPTH_NAMES);
   }

   public static int getOSType() {
      String s = System.getProperty("os.name").toLowerCase();
      return s.contains("win")?1:(s.contains("mac")?2:(s.contains("solaris")?3:(s.contains("sunos")?3:(s.contains("linux")?4:(s.contains("unix")?4:0)))));
   }
}
