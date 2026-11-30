package shadersmod.client;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import shadersmod.client.EnumShaderOption;
import shadersmod.client.GuiShaders;
import shadersmod.client.Shaders;

public class GuiButtonEnumShaderOption extends GuiButton {
   private EnumShaderOption enumShaderOption = null;

   public GuiButtonEnumShaderOption(EnumShaderOption enumshaderoption, int i, int j, int k, int l) {
      super(enumshaderoption.ordinal(), i, j, k, l, getButtonText(enumshaderoption));
      this.enumShaderOption = enumshaderoption;
   }

   public EnumShaderOption getEnumShaderOption() {
      return this.enumShaderOption;
   }

   private static String getButtonText(EnumShaderOption enumshaderoption) {
      String s = I18n.format(enumshaderoption.getResourceKey(), new Object[0]) + ": ";
      switch(enumshaderoption) {
      case ANTIALIASING:
         return s + GuiShaders.toStringAa(Shaders.configAntialiasingLevel);
      case NORMAL_MAP:
         return s + GuiShaders.toStringOnOff(Shaders.configNormalMap);
      case SPECULAR_MAP:
         return s + GuiShaders.toStringOnOff(Shaders.configSpecularMap);
      case RENDER_RES_MUL:
         return s + GuiShaders.toStringQuality(Shaders.configRenderResMul);
      case SHADOW_RES_MUL:
         return s + GuiShaders.toStringQuality(Shaders.configShadowResMul);
      case HAND_DEPTH_MUL:
         return s + GuiShaders.toStringHandDepth(Shaders.configHandDepthMul);
      case CLOUD_SHADOW:
         return s + GuiShaders.toStringOnOff(Shaders.configCloudShadow);
      case OLD_HAND_LIGHT:
         return s + Shaders.configOldHandLight.getUserValue();
      case OLD_LIGHTING:
         return s + Shaders.configOldLighting.getUserValue();
      case SHADOW_CLIP_FRUSTRUM:
         return s + GuiShaders.toStringOnOff(Shaders.configShadowClipFrustrum);
      case TWEAK_BLOCK_DAMAGE:
         return s + GuiShaders.toStringOnOff(Shaders.configTweakBlockDamage);
      default:
         return s + Shaders.getEnumShaderOption(enumshaderoption);
      }
   }

   public void updateButtonText() {
      this.displayString = getButtonText(this.enumShaderOption);
   }
}
