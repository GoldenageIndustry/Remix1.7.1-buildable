package me.remix.ui.menu;

import java.io.IOException;
import me.remix.util.SessionUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.util.Session;
import net.minecraft.util.Session.Type;

public final class GuiNameProtect extends GuiScreen {
   protected GuiTextField fakeNickField;
   protected GuiTextField realNickField;
   protected GuiScreen parentScreen;
   public static Minecraft MINECRAFT = Minecraft.getMinecraft();
   protected GuiTextField fakeIpField;

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      if (integer == 1) {
         MINECRAFT.displayGuiScreen(this.parentScreen);
      } else {
         if (integer == 15) {
            if (this.realNickField.isFocused()) {
               this.realNickField.setFocused(false);
               this.fakeNickField.setFocused(true);
            } else if (this.fakeNickField.isFocused()) {
               this.fakeNickField.setFocused(false);
               this.fakeIpField.setFocused(true);
            } else if (this.fakeIpField.isFocused()) {
               this.fakeIpField.setFocused(false);
               this.realNickField.setFocused(true);
            }
         }

         if (this.fakeIpField.isFocused()) {
            this.fakeIpField.textboxKeyTyped(character, integer);
         }

         if (this.fakeNickField.isFocused()) {
            this.fakeNickField.textboxKeyTyped(character, integer);
         }

         if (this.realNickField.isFocused()) {
            this.realNickField.textboxKeyTyped(character, integer);
         }
      }
   }

   public GuiNameProtect(GuiScreen nE) {
      this.parentScreen = nE;
   }

   @Override
   public void actionPerformed(GuiButton ok) throws IOException {
      if (ok.id == 1) {
         Session var3 = MINECRAFT.getSession();
         SessionUtils.setSession(new Session(this.realNickField.getText(), var3.getPlayerID(), var3.getToken(), Type.LEGACY.name()));
         SessionUtils.noop(this.fakeNickField.getText());
         SessionUtils.init(this.fakeIpField.getText());
         MINECRAFT.displayGuiScreen(this.parentScreen);
         if (MINECRAFT.getCurrentServerData() != null && MINECRAFT.theWorld != null) {
            ServerData var4 = MINECRAFT.getCurrentServerData();
            MINECRAFT.theWorld.sendQuittingDisconnectingPacket();
            MINECRAFT.loadWorld(null);
            MINECRAFT.displayGuiScreen(new GuiConnecting(this.parentScreen, MINECRAFT, var4));
         } else {
            MINECRAFT.displayGuiScreen(this.parentScreen);
         }
      } else if (ok.id == 2) {
         MINECRAFT.displayGuiScreen(this.parentScreen);
      } else if (ok.id == 3) {
         ok.displayString = this.getSpoofToggleText();
      }
   }

   @Override
   public void initGui() {
      short var1 = 200;
      byte var2 = 20;
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 95, var1, var2, "Save"));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 95 + var2 + 4, var1, var2, "Cancel"));
      this.buttonList.add(new GuiButton(3, this.width / 2 - 100, this.height / 4 + 95 + var2 + 28, var1, var2, this.getSpoofToggleText()));
      this.realNickField = new GuiTextField(2, this.fontRendererObj, this.width / 2 - 100, this.height / 5, var1, var2);
      this.fakeNickField = new GuiTextField(1, this.fontRendererObj, this.width / 2 - 100, this.height / 5 + 40, var1, var2);
      this.fakeIpField = new GuiTextField(0, this.fontRendererObj, this.width / 2 - 100, this.height / 5 + 80, var1, var2);
      this.fakeIpField.setText(SessionUtils.getEmpty());
      this.fakeNickField.setText(SessionUtils.getVersion());
      this.realNickField.setText(MINECRAFT.getSession().getUsername());
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) throws IOException {
      this.fakeIpField.mouseClicked(integer1, integer2, integer3);
      this.fakeNickField.mouseClicked(integer1, integer2, integer3);
      this.realNickField.mouseClicked(integer1, integer2, integer3);
      super.mouseClicked(integer1, integer2, integer3);
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, "Real nick", this.width / 2, this.realNickField.yPosition - 15, 16777215);
      this.drawCenteredString(this.fontRendererObj, "Fake nick", this.width / 2, this.fakeNickField.yPosition - 15, 16777215);
      this.drawCenteredString(this.fontRendererObj, "Fake IP", this.width / 2, this.fakeIpField.yPosition - 15, 16777215);
      this.fakeIpField.drawTextBox();
      this.fakeNickField.drawTextBox();
      this.realNickField.drawTextBox();
      super.drawScreen(integer1, integer2, float3);
   }

   private String getSpoofToggleText() {
      return "§4Disabled";
   }

   @Override
   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
   }
}
