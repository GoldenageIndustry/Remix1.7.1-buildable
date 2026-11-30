package optifine;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import optifine.Config;

public class GuiMessage extends GuiScreen {
   private GuiScreen parentScreen;
   private String messageLine1;
   private String messageLine2;
   private final List listLines2 = Lists.newArrayList();
   protected String confirmButtonText;
   private int ticksUntilEnable;

   public GuiMessage(GuiScreen guiscreen, String s, String s1) {
      this.parentScreen = guiscreen;
      this.messageLine1 = s;
      this.messageLine2 = s1;
      this.confirmButtonText = I18n.format("gui.done", new Object[0]);
   }

   public void initGui() {
      this.buttonList.add(new GuiOptionButton(0, this.width / 2 - 74, this.height / 6 + 96, this.confirmButtonText));
      this.listLines2.clear();
      this.listLines2.addAll(this.fontRendererObj.listFormattedStringToWidth(this.messageLine2, this.width - 50));
   }

   protected void actionPerformed(GuiButton var1) throws IOException {
      Config.getMinecraft().displayGuiScreen(this.parentScreen);
   }

   public void drawScreen(int i, int j, float f) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.messageLine1, this.width / 2, 70, 16777215);
      int k = 90;

      for(String s : (Iterable<String>)(Iterable<?>)this.listLines2) {
         this.drawCenteredString(this.fontRendererObj, s, this.width / 2, k, 16777215);
         k += this.fontRendererObj.FONT_HEIGHT;
      }

      super.drawScreen(i, j, f);
   }

   public void setButtonDelay(int i) {
      this.ticksUntilEnable = i;

      for(GuiButton guibutton : this.buttonList) {
         guibutton.enabled = false;
      }

   }

   public void updateScreen() {
      super.updateScreen();
      if(--this.ticksUntilEnable == 0) {
         for(GuiButton guibutton : this.buttonList) {
            guibutton.enabled = true;
         }
      }

   }
}
