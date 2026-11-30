package optifine;

import java.awt.Rectangle;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.GameSettings;
import optifine.IOptionControl;
import optifine.Lang;
import optifine.TooltipProvider;

public class TooltipProviderOptions implements TooltipProvider {
   public Rectangle getTooltipBounds(GuiScreen guiscreen, int var2, int i) {
      int j = guiscreen.width / 2 - 150;
      int k = guiscreen.height / 6 - 7;
      if(i <= k + 98) {
         k += 105;
      }

      int l = j + 150 + 150;
      int i1 = k + 84 + 10;
      return new Rectangle(j, k, l - j, i1 - k);
   }

   public boolean isRenderBorder() {
      return false;
   }

   public String[] getTooltipLines(GuiButton guibutton, int var2) {
      if(!(guibutton instanceof IOptionControl)) {
         return null;
      } else {
         IOptionControl ioptioncontrol = (IOptionControl)guibutton;
         GameSettings.Options gamesettings$options = ioptioncontrol.getOption();
         String[] astring = getTooltipLines(gamesettings$options.getEnumString());
         return astring;
      }
   }

   public static String[] getTooltipLines(String s) {
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < 10; ++i) {
         String s1 = s + ".tooltip." + (i + 1);
         String s2 = Lang.get(s1, (String)null);
         if(s2 == null) {
            break;
         }

         arraylist.add(s2);
      }

      if(arraylist.size() <= 0) {
         return null;
      } else {
         String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
         return astring;
      }
   }
}
