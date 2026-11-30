package optifine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.settings.GameSettings;
import optifine.Config;
import optifine.Lang;
import optifine.StrUtils;
import optifine.TooltipProviderOptions;
import shadersmod.client.GuiButtonShaderOption;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderOptionProfile;

public class TooltipProviderShaderOptions extends TooltipProviderOptions {
   public String[] getTooltipLines(GuiButton guibutton, int i) {
      if(!(guibutton instanceof GuiButtonShaderOption)) {
         return null;
      } else {
         GuiButtonShaderOption guibuttonshaderoption = (GuiButtonShaderOption)guibutton;
         ShaderOption shaderoption = guibuttonshaderoption.getShaderOption();
         String[] astring = this.makeTooltipLines(shaderoption, i);
         return astring;
      }
   }

   private String[] makeTooltipLines(ShaderOption shaderoption, int i) {
      if(shaderoption instanceof ShaderOptionProfile) {
         return null;
      } else {
         String s = shaderoption.getNameText();
         String s1 = Config.normalize(shaderoption.getDescriptionText()).trim();
         String[] astring = this.splitDescription(s1);
         GameSettings gamesettings = Config.getGameSettings();
         String s2 = null;
         if(!s.equals(shaderoption.getName()) && gamesettings.advancedItemTooltips) {
            s2 = "\u00a78" + Lang.get("of.general.id") + ": " + shaderoption.getName();
         }

         String s3 = null;
         if(shaderoption.getPaths() != null && gamesettings.advancedItemTooltips) {
            s3 = "\u00a78" + Lang.get("of.general.from") + ": " + Config.arrayToString((Object[])shaderoption.getPaths());
         }

         String s4 = null;
         if(shaderoption.getValueDefault() != null && gamesettings.advancedItemTooltips) {
            String s5 = shaderoption.isEnabled()?shaderoption.getValueText(shaderoption.getValueDefault()):Lang.get("of.general.ambiguous");
            s4 = "\u00a78" + Lang.getDefault() + ": " + s5;
         }

         ArrayList arraylist = new ArrayList();
         arraylist.add(s);
         arraylist.addAll(Arrays.asList(astring));
         if(s2 != null) {
            arraylist.add(s2);
         }

         if(s3 != null) {
            arraylist.add(s3);
         }

         if(s4 != null) {
            arraylist.add(s4);
         }

         String[] astring1 = this.makeTooltipLines(i, arraylist);
         return astring1;
      }
   }

   private String[] splitDescription(String s) {
      if(s.length() <= 0) {
         return new String[0];
      } else {
         s = StrUtils.removePrefix(s, "//");
         String[] astring = s.split("\\. ");

         for(int i = 0; i < astring.length; ++i) {
            astring[i] = "- " + astring[i].trim();
            astring[i] = StrUtils.removeSuffix(astring[i], ".");
         }

         return astring;
      }
   }

   private String[] makeTooltipLines(int i, List<String> list) {
      FontRenderer fontrenderer = Config.getMinecraft().fontRendererObj;
      ArrayList arraylist = new ArrayList();

      for(int j = 0; j < list.size(); ++j) {
         String s = (String)list.get(j);
         if(s != null && s.length() > 0) {
            for(String s1 : fontrenderer.listFormattedStringToWidth(s, i)) {
               arraylist.add(s1);
            }
         }
      }

      String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      return astring;
   }
}
