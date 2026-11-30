package shadersmod.client;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import optifine.Config;
import optifine.GuiScreenOF;
import optifine.Lang;
import optifine.TooltipManager;
import optifine.TooltipProviderShaderOptions;
import shadersmod.client.GuiButtonShaderOption;
import shadersmod.client.GuiSliderShaderOption;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderOptionProfile;
import shadersmod.client.ShaderOptionScreen;
import shadersmod.client.Shaders;

public class GuiShaderOptions extends GuiScreenOF {
   private GuiScreen prevScreen;
   protected String title;
   private GameSettings settings;
   private TooltipManager tooltipManager;
   private String screenName;
   private String screenText;
   private boolean changed;
   public static final String OPTION_PROFILE = "<profile>";
   public static final String OPTION_EMPTY = "<empty>";
   public static final String OPTION_REST = "*";

   public GuiShaderOptions(GuiScreen guiscreen, GameSettings gamesettings) {
      this.tooltipManager = new TooltipManager(this, new TooltipProviderShaderOptions());
      this.screenName = null;
      this.screenText = null;
      this.changed = false;
      this.title = "Shader Options";
      this.prevScreen = guiscreen;
      this.settings = gamesettings;
   }

   public GuiShaderOptions(GuiScreen guiscreen, GameSettings gamesettings, String s) {
      this(guiscreen, gamesettings);
      this.screenName = s;
      if(s != null) {
         this.screenText = Shaders.translate("screen." + s, s);
      }

   }

   public void initGui() {
      this.title = I18n.format("of.options.shaderOptionsTitle", new Object[0]);
      byte b0 = 100;
      int i = 0;
      byte b1 = 30;
      byte b2 = 20;
      byte b3 = 120;
      byte b4 = 20;
      int j = Shaders.getShaderPackColumns(this.screenName, 2);
      ShaderOption[] ashaderoption = Shaders.getShaderPackOptions(this.screenName);
      if(ashaderoption != null) {
         int k = MathHelper.ceiling_double_int((double)ashaderoption.length / 9.0D);
         if(j < k) {
            j = k;
         }

         for(int l = 0; l < ashaderoption.length; ++l) {
            ShaderOption shaderoption = ashaderoption[l];
            if(shaderoption != null && shaderoption.isVisible()) {
               int i1 = l % j;
               int j1 = l / j;
               int k1 = Math.min(this.width / j, 200);
               i = (this.width - k1 * j) / 2;
               int l1 = i1 * k1 + 5 + i;
               int i2 = b1 + j1 * b2;
               int j2 = k1 - 10;
               String s = getButtonText(shaderoption, j2);
               Object object;
               if(Shaders.isShaderPackOptionSlider(shaderoption.getName())) {
                  object = new GuiSliderShaderOption(b0 + l, l1, i2, j2, b4, shaderoption, s);
               } else {
                  object = new GuiButtonShaderOption(b0 + l, l1, i2, j2, b4, shaderoption, s);
               }

               ((GuiButtonShaderOption)object).enabled = shaderoption.isEnabled();
               this.buttonList.add((GuiButton)object);
            }
         }
      }

      this.buttonList.add(new GuiButton(201, this.width / 2 - b3 - 20, this.height / 6 + 168 + 11, b3, b4, I18n.format("controls.reset", new Object[0])));
      this.buttonList.add(new GuiButton(200, this.width / 2 + 20, this.height / 6 + 168 + 11, b3, b4, I18n.format("gui.done", new Object[0])));
   }

   public static String getButtonText(ShaderOption shaderoption, int i) {
      String s = shaderoption.getNameText();
      if(shaderoption instanceof ShaderOptionScreen) {
         ShaderOptionScreen shaderoptionscreen = (ShaderOptionScreen)shaderoption;
         return s + "...";
      } else {
         FontRenderer fontrenderer = Config.getMinecraft().fontRendererObj;

         for(int j = fontrenderer.getStringWidth(": " + Lang.getOff()) + 5; fontrenderer.getStringWidth(s) + j >= i && s.length() > 0; s = s.substring(0, s.length() - 1)) {
            ;
         }

         String s1 = shaderoption.isChanged()?shaderoption.getValueColor(shaderoption.getValue()):"";
         String s2 = shaderoption.getValueText(shaderoption.getValue());
         return s + ": " + s1 + s2;
      }
   }

   protected void actionPerformed(GuiButton guibutton) {
      if(guibutton.enabled) {
         if(guibutton.id < 200 && guibutton instanceof GuiButtonShaderOption) {
            GuiButtonShaderOption guibuttonshaderoption = (GuiButtonShaderOption)guibutton;
            ShaderOption shaderoption = guibuttonshaderoption.getShaderOption();
            if(shaderoption instanceof ShaderOptionScreen) {
               String s = shaderoption.getName();
               GuiShaderOptions guishaderoptions = new GuiShaderOptions(this, this.settings, s);
               this.mc.displayGuiScreen(guishaderoptions);
               return;
            }

            if(isShiftKeyDown()) {
               shaderoption.resetValue();
            } else {
               shaderoption.nextValue();
            }

            this.updateAllButtons();
            this.changed = true;
         }

         if(guibutton.id == 201) {
            ShaderOption[] ashaderoption = Shaders.getChangedOptions(Shaders.getShaderPackOptions());

            for(int i = 0; i < ashaderoption.length; ++i) {
               ShaderOption shaderoption1 = ashaderoption[i];
               shaderoption1.resetValue();
               this.changed = true;
            }

            this.updateAllButtons();
         }

         if(guibutton.id == 200) {
            if(this.changed) {
               Shaders.saveShaderPackOptions();
               this.changed = false;
               Shaders.uninit();
            }

            this.mc.displayGuiScreen(this.prevScreen);
         }

      }
   }

   protected void actionPerformedRightClick(GuiButton guibutton) {
      if(guibutton instanceof GuiButtonShaderOption) {
         GuiButtonShaderOption guibuttonshaderoption = (GuiButtonShaderOption)guibutton;
         ShaderOption shaderoption = guibuttonshaderoption.getShaderOption();
         if(isShiftKeyDown()) {
            shaderoption.resetValue();
         } else {
            shaderoption.prevValue();
         }

         this.updateAllButtons();
         this.changed = true;
      }

   }

   public void onGuiClosed() {
      super.onGuiClosed();
      if(this.changed) {
         Shaders.saveShaderPackOptions();
         this.changed = false;
         Shaders.uninit();
      }

   }

   private void updateAllButtons() {
      for(GuiButton guibutton : this.buttonList) {
         if(guibutton instanceof GuiButtonShaderOption) {
            GuiButtonShaderOption guibuttonshaderoption = (GuiButtonShaderOption)guibutton;
            ShaderOption shaderoption = guibuttonshaderoption.getShaderOption();
            if(shaderoption instanceof ShaderOptionProfile) {
               ShaderOptionProfile shaderoptionprofile = (ShaderOptionProfile)shaderoption;
               shaderoptionprofile.updateProfile();
            }

            guibuttonshaderoption.displayString = getButtonText(shaderoption, guibuttonshaderoption.getButtonWidth());
            guibuttonshaderoption.valueChanged();
         }
      }

   }

   public void drawScreen(int i, int j, float f) {
      this.drawDefaultBackground();
      if(this.screenText != null) {
         this.drawCenteredString(this.fontRendererObj, this.screenText, this.width / 2, 15, 16777215);
      } else {
         this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
      }

      super.drawScreen(i, j, f);
      this.tooltipManager.drawTooltips(i, j, this.buttonList);
   }
}
