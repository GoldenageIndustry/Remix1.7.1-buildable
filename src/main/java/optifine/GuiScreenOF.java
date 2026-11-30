package optifine;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiVideoSettings;

public class GuiScreenOF extends GuiScreen {
   protected void actionPerformedRightClick(GuiButton var1) throws IOException {
   }

   protected void mouseClicked(int i, int j, int k) throws IOException {
      super.mouseClicked(i, j, k);
      if(k == 1) {
         GuiButton guibutton = getSelectedButton(i, j, this.buttonList);
         if(guibutton != null && guibutton.enabled) {
            guibutton.playPressSound(this.mc.getSoundHandler());
            this.actionPerformedRightClick(guibutton);
         }
      }

   }

   public static GuiButton getSelectedButton(int i, int j, List<GuiButton> list) {
      for(int k = 0; k < list.size(); ++k) {
         GuiButton guibutton = (GuiButton)list.get(k);
         if(guibutton.visible) {
            int l = GuiVideoSettings.getButtonWidth(guibutton);
            int i1 = GuiVideoSettings.getButtonHeight(guibutton);
            if(i >= guibutton.xPosition && j >= guibutton.yPosition && i < guibutton.xPosition + l && j < guibutton.yPosition + i1) {
               return guibutton;
            }
         }
      }

      return null;
   }
}
