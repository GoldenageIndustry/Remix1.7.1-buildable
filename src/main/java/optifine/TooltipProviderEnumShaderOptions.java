package optifine;

import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import optifine.TooltipProvider;
import optifine.TooltipProviderOptions;
import shadersmod.client.EnumShaderOption;
import shadersmod.client.GuiButtonEnumShaderOption;

public class TooltipProviderEnumShaderOptions implements TooltipProvider {
   public Rectangle getTooltipBounds(GuiScreen guiscreen, int var2, int i) {
      int j = guiscreen.width - 450;
      int k = 35;
      if(j < 10) {
         j = 10;
      }

      if(i <= k + 94) {
         k += 100;
      }

      int l = j + 150 + 150;
      int i1 = k + 84 + 10;
      return new Rectangle(j, k, l - j, i1 - k);
   }

   public boolean isRenderBorder() {
      return true;
   }

   public String[] getTooltipLines(GuiButton guibutton, int var2) {
      if(!(guibutton instanceof GuiButtonEnumShaderOption)) {
         return null;
      } else {
         GuiButtonEnumShaderOption guibuttonenumshaderoption = (GuiButtonEnumShaderOption)guibutton;
         EnumShaderOption enumshaderoption = guibuttonenumshaderoption.getEnumShaderOption();
         String[] astring = this.getTooltipLines(enumshaderoption);
         return astring;
      }
   }

   private String[] getTooltipLines(EnumShaderOption enumshaderoption) {
      return TooltipProviderOptions.getTooltipLines(enumshaderoption.getResourceKey());
   }
}
