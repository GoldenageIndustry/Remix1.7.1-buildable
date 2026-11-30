package shadersmod.client;

import net.minecraft.client.gui.GuiButton;
import shadersmod.client.ShaderOption;

public class GuiButtonShaderOption extends GuiButton {
   private ShaderOption shaderOption = null;

   public GuiButtonShaderOption(int i, int j, int k, int l, int i1, ShaderOption shaderoption, String s) {
      super(i, j, k, l, i1, s);
      this.shaderOption = shaderoption;
   }

   public ShaderOption getShaderOption() {
      return this.shaderOption;
   }

   public void valueChanged() {
   }
}
