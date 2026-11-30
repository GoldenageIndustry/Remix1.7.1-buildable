package net.minecraft.client.gui;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import me.remix.alt.AccountType;
import me.remix.alt.Alt;
import me.remix.alt.AlteningServiceManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.menu.GuiRemixMainMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.GuiConnecting;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiShareToLan;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;

public class GuiIngameMenu extends GuiScreen {
   private int field_146445_a;
   private int field_146444_f;

   public void initGui() {
      this.field_146445_a = 0;
      this.buttonList.clear();
      byte b0 = -16;
      boolean flag = true;
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + b0, I18n.format("menu.returnToMenu", new Object[0])));
      if(!this.mc.isIntegratedServerRunning()) {
         ((GuiButton)this.buttonList.get(0)).displayString = I18n.format("menu.disconnect", new Object[0]);
      }

      this.buttonList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24 + b0, I18n.format("menu.returnToGame", new Object[0])));
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + b0, 98, 20, I18n.format("menu.options", new Object[0])));
      RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.buttonList.add(new GuiButton(69, this.width / 2 - 100, this.height / 4 + 96 - 24 + b0, 200, 20, RemixClientBootstrap.alteningServiceManager.getServiceName().equalsIgnoreCase("TheAltening") ? "Generate Account" : "Clipboard Login"));
      GuiButton guibutton;
      this.buttonList.add(guibutton = new GuiButton(7, this.width / 2 + 2, this.height / 4 + 96 + b0, 98, 20, I18n.format("menu.shareToLan", new Object[0])));
      this.buttonList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 48 + b0, 98, 20, I18n.format("gui.achievements", new Object[0])));
      this.buttonList.add(new GuiButton(6, this.width / 2 + 2, this.height / 4 + 48 + b0, 98, 20, I18n.format("gui.stats", new Object[0])));
      guibutton.enabled = this.mc.isSingleplayer() && !this.mc.getIntegratedServer().getPublic();
   }

   protected void actionPerformed(GuiButton button) throws IOException {
      switch(button.id) {
      case 0:
         this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
         break;
      case 1:
         boolean flag = this.mc.isIntegratedServerRunning();
         boolean flag1 = this.mc.func_181540_al();
         button.enabled = false;
         this.mc.theWorld.sendQuittingDisconnectingPacket();
         this.mc.loadWorld((WorldClient)null);
         if(flag) {
            this.mc.displayGuiScreen(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE));
         } else if(flag1) {
            RealmsBridge realmsbridge = new RealmsBridge();
            realmsbridge.switchToRealms(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE));
         } else {
            this.mc.displayGuiScreen(new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)));
         }
      case 2:
      case 3:
      default:
         break;
      case 4:
         this.mc.displayGuiScreen((GuiScreen)null);
         this.mc.setIngameFocus();
         break;
      case 5:
         this.mc.displayGuiScreen(new GuiAchievements(this, this.mc.thePlayer.getStatFileWriter()));
         break;
      case 6:
         this.mc.displayGuiScreen(new GuiStats(this, this.mc.thePlayer.getStatFileWriter()));
         break;
      case 7:
         this.mc.displayGuiScreen(new GuiShareToLan(this));
         break;
      case 69:
         boolean _sp = this.mc.isIntegratedServerRunning();
         button.enabled = false;
         this.mc.theWorld.sendQuittingDisconnectingPacket();
         this.mc.loadWorld(null);
         if (_sp) {
            this.mc.displayGuiScreen(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE));
         } else {
            this.mc.displayGuiScreen(new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)));
         }
         RemixClientSecurityBootstrap.INSTANCE.getTuple();
         if (RemixClientBootstrap.alteningServiceManager.getServiceName().equalsIgnoreCase("TheAltening")) {
            AlteningServiceManager _asm = RemixClientBootstrap.alteningServiceManager;
            String _tok = _asm.getAlteningApi().b();
            if (_tok != null) {
               RemixClientBootstrap.altManager.loginWithCredentials(_tok, "a");
            }
         } else {
            try {
               String _clip = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
               if (_clip != null && !_clip.isEmpty()) {
                  String[] _p = _clip.split(":");
                  Alt _alt = _p.length >= 2 ? new Alt(_p[0], "", _p[1], AccountType.PREMIUM) : new Alt(_p[0], _p[0], "", AccountType.CRACKED);
                  RemixClientBootstrap.altManager.loginAlt(_alt);
               }
            } catch (Exception ignored) {}
            if (!this.mc.isSingleplayer() && GuiConnecting.asd != null) {
               Minecraft.getMinecraft().displayGuiScreen(new GuiConnecting(new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)), Minecraft.getMinecraft(), GuiConnecting.asd));
            }
         }
      }

   }

   public void updateScreen() {
      super.updateScreen();
      ++this.field_146444_f;
   }

   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.format("menu.game", new Object[0]), this.width / 2, 40, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }
}
