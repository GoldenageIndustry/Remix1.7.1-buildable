package optifine;

import java.awt.Rectangle;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import optifine.GuiScreenOF;
import optifine.TooltipProvider;

public class TooltipManager {
   private GuiScreen guiScreen;
   private TooltipProvider tooltipProvider;
   private int lastMouseX = 0;
   private int lastMouseY = 0;
   private long mouseStillTime = 0L;

   public TooltipManager(GuiScreen guiscreen, TooltipProvider tooltipprovider) {
      this.guiScreen = guiscreen;
      this.tooltipProvider = tooltipprovider;
   }

   public void drawTooltips(int i, int j, List list) {
      if(Math.abs(i - this.lastMouseX) <= 5 && Math.abs(j - this.lastMouseY) <= 5) {
         short short1 = 700;
         if(System.currentTimeMillis() >= this.mouseStillTime + (long)short1) {
            GuiButton guibutton = GuiScreenOF.getSelectedButton(i, j, list);
            if(guibutton != null) {
               Rectangle rectangle = this.tooltipProvider.getTooltipBounds(this.guiScreen, i, j);
               String[] astring = this.tooltipProvider.getTooltipLines(guibutton, rectangle.width);
               if(astring != null) {
                  if(this.tooltipProvider.isRenderBorder()) {
                     int k = -528449408;
                     this.drawRectBorder(rectangle.x, rectangle.y, rectangle.x + rectangle.width, rectangle.y + rectangle.height, k);
                  }

                  Gui.drawRect(rectangle.x, rectangle.y, rectangle.x + rectangle.width, rectangle.y + rectangle.height, -536870912);

                  for(int i1 = 0; i1 < astring.length; ++i1) {
                     String s = astring[i1];
                     int l = 14540253;
                     if(s.endsWith("!")) {
                        l = 16719904;
                     }

                     FontRenderer fontrenderer = Minecraft.getMinecraft().fontRendererObj;
                     fontrenderer.drawStringWithShadow(s, (float)(rectangle.x + 5), (float)(rectangle.y + 5 + i1 * 11), l);
                  }

               }
            }
         }
      } else {
         this.lastMouseX = i;
         this.lastMouseY = j;
         this.mouseStillTime = System.currentTimeMillis();
      }
   }

   private void drawRectBorder(int i, int j, int k, int l, int i1) {
      Gui.drawRect(i, j - 1, k, j, i1);
      Gui.drawRect(i, l, k, l + 1, i1);
      Gui.drawRect(i - 1, j, i, l, i1);
      Gui.drawRect(k, j, k + 1, l, i1);
   }
}
