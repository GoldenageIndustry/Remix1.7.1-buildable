package me.remix.ui.menu;

import com.thealtening.api.TheAltening;
import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.remix.alt.AltManager;
import me.remix.alt.AlteningServiceManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.FilteredGuiSlot;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.optifine.gui.GuiTextFieldCustomFont;
import org.lwjgl.input.Keyboard;

public final class GuiTheAltening extends GuiScreen {
   public static final int ACCENT_COLOR = new Color(-14935012).brighter().getRGB();
   public List<GuiTextField> textFields;
   public HashMap<Integer, String> placeholders;
   public GuiScreen parentScreen;
   public static final int BACKGROUND_COLOR = -14145496;
   protected static final UnicodeFontRenderer textFontRenderer = RemixClientSecurityBootstrap.fontManager.roboto19;
   private final String title = "§fThe " + EnumChatFormatting.RESET + "Altening";
   protected static final UnicodeFontRenderer titleFontRenderer = RemixClientSecurityBootstrap.fontManager.roboto32;
   private static final ResourceLocation ALTENING_ICON = new ResourceLocation("remix/gui/altmanager/TheAlteningColored.png");

   @Override
   public void actionPerformed(GuiButton ok) throws IOException {
      if (ok.enabled) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         AlteningServiceManager var3 = RemixClientBootstrap.alteningServiceManager;
         var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         AltManager var4 = RemixClientBootstrap.altManager;
         switch (ok.id) {
            case 0:
               if (!var3.getCurrentService().isEmpty()) {
                  var3.getAlteningApi();
                  String var6 = TheAltening.b();
                  if (var6 != null) {
                     var4.loginWithCredentials(var6, "RemixOP");
                  } else {
                     var4.setStatusMessage("§4Failed§f getting alt token!");
                  }
               } else {
                  var4.setStatusMessage("§fPlease set your" + EnumChatFormatting.RESET + " token§f!");
               }
            case 1:
            default:
               break;
            case 2:
               this.mc.displayGuiScreen(this.parentScreen);
               break;
            case 3:
               String var5 = this.textFields.get(0).getText();
               new Thread(() -> setApiKey(var4, var3, var5)).start();
         }
      }
   }

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      FilteredGuiSlot.getFilterText();

      for (GuiTextField var5 : this.textFields) {
         var5.textboxKeyTyped(character, integer);
      }

      if (this.textFields.get(0).isFocused() && (integer == 28 || integer == 156)) {
         this.actionPerformed(this.buttonList.get(2));
      }

      super.keyTyped(character, integer);
   }

   @Override
   public void updateScreen() {
      FilteredGuiSlot.getFilterText();

      for (GuiTextField var3 : this.textFields) {
         var3.updateCursorCounter();
      }

      super.updateScreen();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.textFields.clear();
      int var1 = this.height / 2 + 5;
      this.buttonList.add(new AccentAnimatedMenuButton(0, this.width / 2 - 100, var1, "Generate"));
      var1 += 23;
      this.buttonList.add(new AccentAnimatedMenuButton(3, this.width / 2 + 10, var1, 90, 20, "Set API key"));
      this.textFields.add(new GuiTextFieldCustomFont(0, this.fontRendererObj, this.width / 2 - 100, var1, 100, 16));
      var1 += 23;
      this.buttonList.add(new AccentAnimatedMenuButton(2, this.width / 2 - 100, var1, "Back"));
      this.textFields.get(0).setFocused(true);
      this.placeholders.put(0, "API key");
   }

   public GuiTheAltening(GuiScreen nE) {
      this.textFields = new ArrayList<>();
      this.placeholders = new HashMap<>();
      this.parentScreen = nE;
   }

   private static void setApiKey(AltManager cOm2, AlteningServiceManager coM2, String string) {
      FilteredGuiSlot.getFilterText();
      cOm2.setStatusMessage("§eTrying to set token...");
      if (coM2.getAlteningApi() == null) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.alteningServiceManager.setAlteningApi(new TheAltening(string));
      } else {
         coM2.getAlteningApi().a = string;
      }

      cOm2.setStatusMessage("Successfully§f set the token!");
      coM2.setServiceName(string);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) throws IOException {
      super.mouseClicked(integer1, integer2, integer3);
      FilteredGuiSlot.getFilterText();

      for (GuiTextField var6 : this.textFields) {
         var6.mouseClicked(integer1, integer2, integer3);
      }
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      Gui.drawRect(0.0, 0.0, this.width, this.height, -14145496);
      int var5 = this.width / 2;
      int var6 = this.height / 2 - 94;
      int var7 = new Color(-14671840).darker().getRGB();
      Gui.drawRect(this.width / 2 - 110, var6 + 15, this.width / 2 + 108, this.height / 2 + 82 - 2, var7);
      RenderUtils.drawPartialArc(this.width / 2 - 110 - 2, var6 + 15 - 2, this.width / 2 + 108 + 2, this.height / 2 + 82, 0.2F);
      FilteredGuiSlot.getFilterText();
      RenderUtils.drawRoundedRectFilled(this.width / 2 - 110 - 2, var6 + 15 - 2, this.width / 2 + 108 + 2, this.height / 2 + 82, 1.0, -14671840);
      RenderUtils.drawTexturedQuad(ALTENING_ICON, var5 - 17, var6 + 20, 74.0F, 84.0F, new int[]{0, 0, 0, 30});
      RenderUtils.drawTexturedQuad(ALTENING_ICON, var5 - 18.5F, var6 + 19, 74.0F, 84.0F, new int[]{255, 255, 255, 255});
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AltManager var8 = RemixClientBootstrap.altManager;
      int var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum();
      titleFontRenderer.drawCenteredString(this.title, this.width / 2, var6 + 63, -12465804);
      Gui.drawRect(this.width / 2 - 26, var6 + 82, this.width / 2 + 26, var6 + 82 + 1.2, -12465804);
      textFontRenderer.drawCenteredString(var8.getStatusMessage(), this.width / 2, var6 + 86, var9);

      for (GuiTextField var11 : this.textFields) {
         var11.drawTextBox();
         if (var11.getText().length() == 0 && !var11.isFocused()) {
            textFontRenderer.renderString(
               this.placeholders.get(var11.getId()),
               var11.xPosition + 4,
               var11.yPosition + var11.height / 3.4F,
               RenderUtils.interpolateColor(16777215, -16777216, 0.5F)
            );
         }
      }

      super.drawScreen(integer1, integer2, float3);
   }
}
