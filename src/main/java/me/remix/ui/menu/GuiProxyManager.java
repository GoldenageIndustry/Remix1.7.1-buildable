package me.remix.ui.menu;

import java.awt.Color;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.remix.alt.ProxyConnectionInfo;
import me.remix.alt.ProxyManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.RenderUtils;
import me.remix.util.enumval.ProxyServiceOrdinalMap;
import net.minecraft.client.gui.FilteredGuiSlot;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.optifine.gui.GuiTextFieldCustomFont;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.http.ProxyType;

public final class GuiProxyManager extends GuiScreen {
   private static final ResourceLocation CONNECTION_ICON = new ResourceLocation("remix/gui/altmanager/Connection.png");
   public HashMap<Integer, String> placeholders;
   public static final int BACKGROUND_COLOR = -14145496;
   private String statusMessage;
   private GuiTextField usernameField;
   public static final int ACCENT_COLOR = new Color(-14935012).brighter().getRGB();
   public List<GuiTextField> textFields;
   private GuiTextField addressField;
   protected static final UnicodeFontRenderer titleFontRenderer = RemixClientSecurityBootstrap.fontManager.roboto19;
   private final String title = "Proxy " + EnumChatFormatting.RESET + "Manager";
   public GuiScreen parentScreen;
   protected static final UnicodeFontRenderer textFontRenderer = RemixClientSecurityBootstrap.fontManager.roboto32;
   private GuiTextField passwordField;

   public String getStatusMessage() {
      return this.statusMessage;
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      Gui.drawRect(0.0, 0.0, this.width, this.height, -14145496);
      int var5 = this.width / 2;
      int var6 = this.height / 2 - 100;
      int var7 = new Color(-14671840).darker().getRGB();
      Gui.drawRect(this.width / 2 - 110 - 10, var6 + 15, this.width / 2 + 108 + 10, this.height / 2 + 82 - 2, var7);
      RenderUtils.drawPartialArc(this.width / 2 - 110 - 10, var6 + 15 - 2, this.width / 2 + 108 + 10, this.height / 2 + 82, 0.2F);
      RenderUtils.drawRoundedRectFilled(this.width / 2 - 110 - 12, var6 + 15 - 2, this.width / 2 + 108 + 12, this.height / 2 + 82, 1.0, -14671840);
      FilteredGuiSlot.getFilterText();
      RenderUtils.drawTexturedQuad(CONNECTION_ICON, var5 - 17, var6 + 20, 64.0F, 64.0F, new int[]{0, 0, 0, 30});
      RenderUtils.drawTexturedQuad(CONNECTION_ICON, var5 - 18.5F, var6 + 19, 64.0F, 64.0F, new int[]{255, 255, 255, 255});
      int var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum();
      textFontRenderer.drawCenteredString(this.title, this.width / 2, var6 + 55, -12465804);
      titleFontRenderer.drawCenteredString(this.getStatusMessage(), this.width / 2, var6 + 74, var8);

      for (GuiTextField var10 : this.textFields) {
         var10.drawTextBox();
         if (var10.getText().length() == 0 && !var10.isFocused()) {
            titleFontRenderer.renderString(
               this.placeholders.get(var10.getId()),
               var10.xPosition + 4,
               var10.yPosition + var10.height / 3.4F,
               RenderUtils.interpolateColor(16777215, -16777216, 0.5F)
            );
         }
      }

      super.drawScreen(integer1, integer2, float3);
   }

   @Override
   public void actionPerformed(GuiButton ok) throws IOException {
      if (ok.enabled) {
         String[] var3 = this.addressField.text.split(":");
         switch (ok.id) {
            case 1:
               ProxyConnectionInfo var4 = null;
               RemixClientBootstrap var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2 && this.addressField.text.isEmpty()) {
                  this.setStatusMessage("Proxy successfully reset!");
               } else {
                  int[] var9 = ProxyServiceOrdinalMap.ORDINALS;
                  RemixClientBootstrap var13 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                  switch (var9[RemixClientBootstrap.proxyManager.getProxyType().ordinal()]) {
                     case 1:
                        var4 = new ProxyConnectionInfo(var3[0], var3[1], this.usernameField.getText(), this.passwordField.getText(), ProxyType.enumSelf1);
                        break;
                     case 2:
                        var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                        String var5 = RemixClientBootstrap.proxyManager.fetchNordVpnHost();
                        var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                        ProxyManager var6 = RemixClientBootstrap.proxyManager;
                        if (!this.usernameField.getText().isEmpty() && !this.passwordField.getText().isEmpty()) {
                           var6.username = this.usernameField.getText();
                           var6.password = this.passwordField.getText();
                        }

                        var4 = new ProxyConnectionInfo(var5, "1080", var6.username, var6.password, ProxyType.enumSelf2);
                        break;
                     default:
                        String var15 = var3[0];
                        String var10003 = var3[1];
                        RemixClientBootstrap var10004 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                        var4 = new ProxyConnectionInfo(var15, var10003, RemixClientBootstrap.proxyManager.getProxyType());
                  }

                  String var14 = "§fSet " + EnumChatFormatting.RESET + "'%s' §fas %s " + EnumChatFormatting.RESET + "Proxy§f!";
                  Object[] var16 = new Object[]{this.addressField.text, null};
                  RemixClientBootstrap var10005 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                  var16[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
                  this.setStatusMessage(String.format(var14, var16));
                  String var7 = var4.getPassword() + ":" + var4.getPort();
                  new Thread(() -> this.pingProxy(var3, this.addressField.text)).start();
               }

               var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.proxyManager.setActiveProxy(var4);
               break;
            case 2:
               RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.proxyManager.cycleProxyType();
               StringBuilder var10001 = new StringBuilder().append("Type§f set to ").append(EnumChatFormatting.RESET);
               RemixClientBootstrap var10002 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               this.setStatusMessage(var10001.append(RemixClientBootstrap.proxyManager.getProxyType().getDisplayName()).append("§f!").toString());
               break;
            case 3:
               this.mc.displayGuiScreen(this.parentScreen);
         }
      }
   }

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      FilteredGuiSlot.getFilterText();

      for (GuiTextField var5 : this.textFields) {
         var5.textboxKeyTyped(character, integer);
      }

      super.keyTyped(character, integer);
   }

   public void setStatusMessage(String string) {
      this.statusMessage = string;
   }

   public GuiProxyManager(GuiScreen nE) {
      this.statusMessage = "§eWaiting...";
      this.textFields = new ArrayList<>();
      this.placeholders = new HashMap<>();
      this.parentScreen = nE;
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.textFields.clear();
      int var1 = this.height / 2 - 13;
      this.buttonList.add(new AccentAnimatedMenuButton(1, this.width / 2 + 10, var1, 90, 20, "Set proxy"));
      this.textFields.add(this.addressField = new GuiTextFieldCustomFont(0, this.fontRendererObj, this.width / 2 - 100, var1, 100, 16));
      var1 += 23;
      this.textFields.add(this.usernameField = new GuiTextFieldCustomFont(1, this.fontRendererObj, this.width / 2 - 102, var1, 100, 16));
      this.textFields.add(this.passwordField = new GuiTextFieldCustomFont(2, this.fontRendererObj, this.width / 2 + 2, var1, 100, 16));
      var1 += 23;
      this.buttonList.add(new AccentAnimatedMenuButton(2, this.width / 2 - 100, var1, "Change type"));
      var1 += 23;
      this.buttonList.add(new AccentAnimatedMenuButton(3, this.width / 2 - 100, var1, "Cancel"));
      this.textFields.get(0).setFocused(true);
      this.placeholders.put(0, "IP:Port");
      this.placeholders.put(1, "Username");
      this.placeholders.put(2, "Password");
   }

   private void pingProxy(String[] arr, String string) {
      try {
         long var4 = System.currentTimeMillis();
         InetAddress var6 = InetAddress.getByName(arr[0]);
         if (var6.isReachable(5000)) {
            String var8 = "§fSet " + EnumChatFormatting.RESET + "'%s' §fas %s " + EnumChatFormatting.RESET + "Proxy§f! (%s ms)";
            Object[] var10 = new Object[]{string, null, null};
            RemixClientBootstrap var12 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            var10[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
            var10[2] = System.currentTimeMillis() - var4;
            this.setStatusMessage(String.format(var8, var10));
         } else {
            String var9 = "§fSet " + EnumChatFormatting.RESET + "'%s' §fas %s " + EnumChatFormatting.RESET + "Proxy§f! (§45000§f ms <)";
            Object[] var11 = new Object[]{string, null};
            RemixClientBootstrap var13 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            var11[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
            this.setStatusMessage(String.format(var9, var11));
         }
      } catch (IOException var7) {
         String var10001 = "§fSet " + EnumChatFormatting.RESET + "'%s' §fas %s " + EnumChatFormatting.RESET + "Proxy§f! (§4Failed§f Pinging)";
         Object[] var10002 = new Object[]{string, null};
         RemixClientBootstrap var10005 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         var10002[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
         this.setStatusMessage(String.format(var10001, var10002));
         var7.printStackTrace();
      }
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
   public void mouseClicked(int integer1, int integer2, int integer3) throws IOException {
      super.mouseClicked(integer1, integer2, integer3);
      FilteredGuiSlot.getFilterText();

      for (GuiTextField var6 : this.textFields) {
         var6.mouseClicked(integer1, integer2, integer3);
      }
   }
}
