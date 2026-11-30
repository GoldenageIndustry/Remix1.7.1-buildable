package me.remix.ui.menu;

import com.thealtening.api.TheAltening;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.io.IOException;
import java.util.List;
import me.remix.alt.AlteningServiceManager;
import me.remix.alt.ProxyManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;
import xyz.vladymyr.velix.http.ProxyType;

public class GuiSessionError extends GuiScreen {
   private List<String> wrappedMessageLines;
   private final GuiScreen parentScreen;
   private int messageHeight;
   private String title;
   private IChatComponent errorMessage;

   private void importProxyAndReconnect() {
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      ProxyManager var2 = RemixClientBootstrap.proxyManager;
      if ((isShiftKeyDown() || var2.getProxyConnections().isEmpty()) && var2.getProxyType() != ProxyType.enumSelf2) {
         var2.loadProxies(var2.getProxyType());
      } else {
         var2.rotateProxy();
      }
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      this.wrappedMessageLines = this.fontRendererObj.listFormattedStringToWidth(this.errorMessage.getFormattedText(), this.width - 50);
      this.messageHeight = this.wrappedMessageLines.size() * this.fontRendererObj.FONT_HEIGHT;
      this.buttonList
         .add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT, I18n.format("gui.toMenu")));
      this.buttonList
         .add(new GuiButton(1, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 22, 98, 20, "New Alt"));
      List var10000 = this.buttonList;
      int var10004 = this.width / 2 - 100 + 102;
      int var10005 = this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 22;
      StringBuilder var10008 = new StringBuilder().append("Alt: ");
      RemixClientBootstrap var10009 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      var10000.add(new GuiButton(2, var10004, var10005, 98, 20, var10008.append(RemixClientBootstrap.alteningServiceManager.getServiceName()).toString()));
      this.buttonList
         .add(new GuiButton(3, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 44, 98, 20, "New Proxy"));
      var10000 = this.buttonList;
      var10004 = this.width / 2 - 100 + 102;
      var10005 = this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 44;
      var10008 = new StringBuilder().append("Proxy: ");
      var10009 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      var10000.add(new GuiButton(4, var10004, var10005, 98, 20, var10008.append(RemixClientBootstrap.proxyManager.getProxyType().getDisplayName()).toString()));
      this.buttonList
         .add(new GuiButton(5, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 66, 98, 20, "Combined"));
      this.buttonList
         .add(
            new GuiButton(6, this.width / 2 - 100 + 102, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 66, 98, 20, "Reconnect")
         );
   }

   private void importAltAndReconnect() {
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      if (RemixClientBootstrap.alteningServiceManager.getServiceName().equalsIgnoreCase("TheAltening")) {
         try {
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            AlteningServiceManager var2 = RemixClientBootstrap.alteningServiceManager;
            var2.getAlteningApi();
            String var3 = TheAltening.b();
            if (var3 != null) {
               String var4 = var3;
               var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.altManager.loginWithCredentials(var4, "a");
            }
         } catch (Exception var71) {
         }
      } else {
         try {
            String var7 = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
            if (var7.equalsIgnoreCase("")) {
               return;
            }

            String[] var8 = var7.split(":");
            if (var8.length >= 2) {
               RemixClientBootstrap var10 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.altManager.loginWithCredentials(var8[0], var8[1]);
            } else {
               RemixClientBootstrap var11 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.altManager.loginWithCredentials(var8[0], "");
            }
         } catch (Exception var6) {
         }
      }
   }

   public GuiSessionError(GuiScreen nE, String string, IChatComponent wB) {
      this.parentScreen = nE;
      this.title = I18n.format(string);
      this.errorMessage = wB;
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      int var5;
      this.drawDefaultBackground();
      this.drawCenteredString(
         this.fontRendererObj, this.title, this.width / 2, this.height / 2 - this.messageHeight / 2 - this.fontRendererObj.FONT_HEIGHT * 2, 11184810
      );
      var5 = this.height / 2 - this.messageHeight / 2;
      label25:
      if (this.buttonList.size() > 1) {
         if (!isShiftKeyDown()) {
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            if (!RemixClientBootstrap.proxyManager.getProxyConnections().isEmpty()) {
               this.buttonList.get(3).setDisplayString("New Proxy");
               break label25;
            }
         }

         this.buttonList.get(3).setDisplayString("Import Proxies...");
      }

      if (this.wrappedMessageLines != null) {
         for (String var7 : this.wrappedMessageLines) {
            this.drawCenteredString(this.fontRendererObj, var7, this.width / 2, var5, 16777215);
            var5 += this.fontRendererObj.FONT_HEIGHT;
         }
      }

      super.drawScreen(integer1, integer2, float3);
   }

   @Override
   public void actionPerformed(GuiButton ok) throws IOException {
      switch (ok.id) {
         case 0:
            this.mc.displayGuiScreen(this.parentScreen);
            break;
         case 1:
            this.importAltAndReconnect();
            Minecraft.getMinecraft()
               .displayGuiScreen(
                  new GuiConnecting(
                     new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)), Minecraft.getMinecraft(), GuiConnecting.asd
                  )
               );
            break;
         case 2:
            RemixClientBootstrap var5 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            AlteningServiceManager var3 = RemixClientBootstrap.alteningServiceManager;
            var3.cycleService();
            this.buttonList.get(2).setDisplayString("Alt: " + var3.getServiceName());
            break;
         case 3:
            this.importProxyAndReconnect();
            Minecraft.getMinecraft()
               .displayGuiScreen(
                  new GuiConnecting(
                     new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)), Minecraft.getMinecraft(), GuiConnecting.asd
                  )
               );
            break;
         case 4:
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.proxyManager.cycleProxyType();
            GuiButton var4 = this.buttonList.get(4);
            StringBuilder var10001 = new StringBuilder().append("Proxy: ");
            RemixClientBootstrap var10002 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            var4.setDisplayString(var10001.append(RemixClientBootstrap.proxyManager.getProxyType().getDisplayName()).toString());
            break;
         case 5:
            this.importAltAndReconnect();
            this.importProxyAndReconnect();
            Minecraft.getMinecraft()
               .displayGuiScreen(
                  new GuiConnecting(
                     new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)), Minecraft.getMinecraft(), GuiConnecting.asd
                  )
               );
            break;
         case 6:
            this.mc.displayGuiScreen(new GuiConnecting(this, this.mc, GuiConnecting.asd));
      }
   }

   @Override
   public void keyTyped(char character, int integer) throws IOException {
   }
}
