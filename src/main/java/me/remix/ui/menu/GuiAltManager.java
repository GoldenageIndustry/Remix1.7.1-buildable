package me.remix.ui.menu;

import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import javax.swing.LookAndFeel;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import me.remix.alt.AccountType;
import me.remix.alt.Alt;
import me.remix.alt.AltFileHandler;
import me.remix.alt.AltManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.FilteredGuiSlot;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiIconButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.optifine.gui.GuiTextFieldCustomFont;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.util.swing.ModalTopmostFileChooser2;

public final class GuiAltManager extends GuiScreen {
   private boolean initialized;
   private final String ACCOUNTS_TITLE = "Accounts";
   private static final ResourceLocation ALTENING_ICON = new ResourceLocation("remix/gui/altmanager/TheAltening.png");
   public GuiScreen parentScreen;
   public static final int DARK_ACCENT_COLOR = -14671840;
   private static final ResourceLocation PROXY_ICON = new ResourceLocation("remix/gui/altmanager/Proxy.png");
   public String emailFieldValue;
   public static final int PANEL_COLOR = -14145496;
   public FilteredGuiSlot altListSlot;
   public List<GuiTextField> textFields;
   public int selectedAltIndex;
   private static final ResourceLocation IMPORT_ICON = new ResourceLocation("remix/gui/altmanager/Import.png");
   public HashMap<Integer, String> buttonDescriptions;
   protected static final UnicodeFontRenderer TITLE_FONT_RENDERER = RemixClientSecurityBootstrap.fontManager.roboto19;
   public static final int BRIGHT_ACCENT_COLOR = new Color(-14935012).brighter().getRGB();
   private final AltManager altManager;
   public String lastEmail = "";

   @Override
   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      this.altListSlot.handleMouseInput();
   }

   public GuiAltManager(GuiScreen nE) {
      this.emailFieldValue = "";
      this.textFields = new ArrayList<>();
      this.buttonDescriptions = new HashMap<>();
      this.parentScreen = nE;
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.altManager = RemixClientBootstrap.altManager;
   }

   @Override
   public void actionPerformed(GuiButton ok) throws IOException {
      if (ok.enabled) {
         switch (ok.id) {
            case 0:
               String var3 = this.textFields.get(0).getText();
               String var4 = this.textFields.get(1).getText();
               var3 = var3.trim();
               if (!var3.isEmpty() && var3.contains(":")) {
                  String[] var36 = var3.split(":");
                  var3 = var36[0];
                  var4 = var36[1];
               }

               if (var3.contains("@alt.com") && var4.isEmpty()) {
                  var4 = "_";
               }

               this.altManager.addCredentialsAlt(var3, var4);
               RemixClientBootstrap var44 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.configConsumerRegistry.reloadByClass(AltFileHandler.class);
               break;
            case 1:
               if (!this.altManager.getAlts().get(this.selectedAltIndex).favorite) {
                  this.altManager.loginAlt(this.altManager.getAlts().get(this.selectedAltIndex));
                  this.lastEmail = this.altManager.getAlts().get(this.selectedAltIndex).getUsername();
                  this.emailFieldValue = this.altManager.getAlts().get(this.selectedAltIndex).getEmail();
               }
               break;
            case 2:
               this.altManager.getAlts().remove(this.altManager.getAlts().get(this.selectedAltIndex));
               RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.configConsumerRegistry.reloadByClass(AltFileHandler.class);
               break;
            case 3:
               if (this.emailFieldValue != null && !this.emailFieldValue.isEmpty()) {
                  this.altManager.loginWithCredentials(this.emailFieldValue, this.lastEmail);
               } else {
                  this.altManager.setStatusMessage("§eLogin in the first place");
               }
               break;
            case 4:
               boolean var5 = false;
               String var6 = this.textFields.get(0).getText();
               String var7 = this.textFields.get(1).getText();
               var6 = var6.trim();
               if (!var6.isEmpty() && var6.contains(":")) {
                  String[] var41 = var6.split(":");
                  var6 = var41[0];
                  var7 = var41[1];
               } else if (var6.isEmpty() && var7.isEmpty()) {
                  try {
                     String var39 = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                     var39 = var39.trim();
                     if (var39.contains(":") && !var39.contains(" ") && !var39.contains("\n")) {
                        String[] var43 = var39.split(":");
                        var6 = var43[0];
                        var7 = var43[1];
                     } else {
                        var5 = true;
                     }
                  } catch (Exception var31) {
                     var31.printStackTrace();
                  }
               }

               if (var6.contains("@alt.com")) {
                  var7 = "_";
               }

               if (!var6.isEmpty()) {
                  this.altManager.loginWithCredentials(var6, var7);
                  this.lastEmail = var6;
                  this.emailFieldValue = var7;
               } else if (var5) {
                  this.altManager.setStatusMessage("§4Invalid§f clipboard content!");
               } else {
                  this.altManager.setStatusMessage("§eClipboard and text box only");
               }
               break;
            case 5:
               this.mc.displayGuiScreen(this.parentScreen);
               break;
            case 6:
               if (!this.altManager.getAlts().isEmpty()) {
                  Random var38 = new Random();
                  Alt var42 = this.altManager.getAlts().get(var38.nextInt(this.altManager.getAlts().size()));
                  if (!var42.favorite) {
                     this.altManager.loginAlt(var42);
                  }
               }
               break;
            case 7:
               this.mc.displayGuiScreen(new GuiTheAltening(this));
               break;
            case 8:
               ModalTopmostFileChooser2 var8 = new ModalTopmostFileChooser2(this, FileSystemView.getFileSystemView().getHomeDirectory());
               var8.setFocusable(true);
               var8.grabFocus();
               var8.requestFocus();
               var8.transferFocus();
               var8.setMultiSelectionEnabled(false);
               var8.setFileSelectionMode(0);
               var8.addChoosableFileFilter(new FileNameExtensionFilter("TXT files", "txt"));
               if (var8.isFocusable()) {
                  var8.requestFocus();
               }

               int var9 = var8.showOpenDialog(null);
               if (var9 != 0) {
                  break;
               }

               File var10 = var8.getSelectedFile();

               String var13;
               try (BufferedReader var11 = new BufferedReader(new FileReader(var10))) {
                  while ((var13 = var11.readLine()) != null) {
                     String[] var14 = var13.split(":");
                     AccountType var18 = AccountType.CRACKED;
                     String var17 = "";
                     String var16 = "";
                     String var15 = "";
                     switch (var14.length) {
                        case 1:
                           String var19 = var14[0];
                           if (var19.contains("@")) {
                              return;
                           }

                           var15 = var14[0];
                           break;
                        case 2:
                           var16 = var14[0];
                           var17 = var14[1];
                           var18 = AccountType.PREMIUM;
                           break;
                        case 3:
                           var16 = var14[0];
                           var17 = var14[1];
                           var15 = var14[2];
                           var18 = AccountType.PREMIUM;
                     }

                     this.altManager.addAlt(new Alt(var16, var15, var17, var18));
                  }
               } catch (IOException var34) {
                  var34.printStackTrace();
               }
               break;
            case 9:
               this.mc.displayGuiScreen(new GuiProxyManager(this));
         }
      }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void updateScreen() {
      if (this.selectedAltIndex < -1 || this.selectedAltIndex >= this.altListSlot.getSize()) {
         this.selectedAltIndex = -1;
      }

      this.buttonList.get(0).enabled = this.textFields.get(0).getText().length() != 0;
      this.buttonList.get(1).enabled = this.selectedAltIndex != -1;
      this.buttonList.get(2).enabled = this.selectedAltIndex != -1;

      for (GuiTextField var3 : this.textFields) {
         var3.updateCursorCounter();
      }

      super.updateScreen();
   }

   @Override
   public void keyTyped(char character, int integer) throws IOException {
      FilteredGuiSlot.getFilterText();

      for (GuiTextField var5 : this.textFields) {
         var5.textboxKeyTyped(character, integer);
      }

      boolean var9 = this.textFields.get(0).isFocused() || this.textFields.get(1).isFocused();
      if (this.altListSlot.getSize() > 0) {
         List var10 = this.altManager.getAlts();
         boolean var6 = integer == 200 && this.selectedAltIndex > 0;
         boolean var7 = integer == 208 && this.selectedAltIndex < this.altListSlot.getSize() - 1;
         if (!var10.isEmpty() && this.selectedAltIndex >= 0 && this.selectedAltIndex <= var10.size() - 1) {
            Alt var8 = (Alt)var10.get(this.selectedAltIndex);
            if (Keyboard.isKeyDown(42)) {
               if (var6) {
                  var10.remove(this.selectedAltIndex);
                  var10.add(this.selectedAltIndex - 1, var8);
               } else if (var7) {
                  var10.remove(this.selectedAltIndex);
                  var10.add(this.selectedAltIndex + 1, var8);
               }

               if (var6 || var7) {
                  RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                  RemixClientBootstrap.configConsumerRegistry.reloadByClass(AltFileHandler.class);
               }
            }

            if (integer == 28 || integer == 156) {
               this.altManager.loginAlt(var8);
            }

            if (!var9 && (integer == 14 || integer == 211)) {
               var10.remove(var8);
            }
         }

         this.selectedAltIndex += var7 ? 1 : (var6 ? -1 : 0);
      }

      if (var9) {
         if (integer == 15) {
            this.textFields.get(0).setFocused(!this.textFields.get(0).isFocused());
            this.textFields.get(1).setFocused(!this.textFields.get(1).isFocused());
         }

         if (integer == 28 || integer == 156) {
            this.actionPerformed(this.buttonList.get(0));
         }
      }

      super.keyTyped(character, integer);
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      FilteredGuiSlot.getFilterText();
      Gui.drawRect(0.0, 0.0, this.width, this.height, -14145496);
      this.altListSlot.drawScreen(integer1, integer2, float3);
      Gui.drawRect(0.0, this.height, this.width, this.height - 48, -14145496);
      Gui.drawRect(0.0, 0.0, this.width, 27.0, -14145496);
      int var5 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum();
      TITLE_FONT_RENDERER.drawCenteredString("Accounts", this.width / 2, 12 - this.fontRendererObj.FONT_HEIGHT, 16777215);
      TITLE_FONT_RENDERER.drawCenteredString(this.altManager.getStatusMessage(), this.width / 2, 16.0F, var5);
      String var6 = this.textFields.get(1).getText();

      for (GuiTextField var8 : this.textFields) {
         var8.drawTextBox();
         if (var8.getText().length() == 0 && !var8.isFocused()) {
            TITLE_FONT_RENDERER.renderString(
               this.buttonDescriptions.get(var8.getId()),
               var8.xPosition + 4,
               var8.yPosition + var8.height / 3.4F,
               RenderUtils.interpolateColor(16777215, -16777216, 0.5F)
            );
         }
      }

      this.textFields.get(1).setText(var6);
      TITLE_FONT_RENDERER.renderString(
         "§7Current account: " + EnumChatFormatting.RESET + this.mc.getSession().getUsername(),
         this.width / 2 - 205,
         12 - this.fontRendererObj.FONT_HEIGHT,
         var5
      );
      TITLE_FONT_RENDERER.renderString("§7Accounts: " + EnumChatFormatting.RESET + this.altManager.getAlts().size(), this.width / 2 - 205, 16.0F, var5);
      super.drawScreen(integer1, integer2, float3);
   }

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) throws IOException {
      FilteredGuiSlot.getFilterText();
      super.mouseClicked(integer1, integer2, integer3);

      for (GuiTextField var6 : this.textFields) {
         var6.mouseClicked(integer1, integer2, integer3);
      }
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      FilteredGuiSlot.getFilterText();
      this.selectedAltIndex = -1;
      this.altListSlot = new AltAccountSlotList(this.mc, this.width, this.height, 28, this.height - 48, 36);
      this.altListSlot.registerScrollButtons(4, 5);
      this.buttonList.clear();
      this.textFields.clear();
      int var2 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum();
      this.buttonList.add(new AccentAnimatedMenuButton(0, this.width / 2 - 40, this.height - 46, 80, 20, "Add"));
      this.buttonList.add(new AccentAnimatedMenuButton(1, this.width / 2 - 40, this.height - 22, 80, 20, "Login"));
      this.buttonList.add(new AccentAnimatedMenuButton(2, this.width / 2 + 128, this.height - 46, 80, 20, "Delete"));
      this.buttonList.add(new AccentAnimatedMenuButton(3, this.width / 2 + 44, this.height - 46, 80, 20, "Relog"));
      this.buttonList.add(new AccentAnimatedMenuButton(4, this.width / 2 + 44, this.height - 22, 80, 20, "Direct"));
      this.buttonList.add(new AccentAnimatedMenuButton(5, this.width / 2 + 128, this.height - 22, 80, 20, "Back"));
      int var3 = this.width / 2 + 116;
      this.buttonList.add(new GuiIconButton(7, this.width / 2 + 116, 4, 20, 20, 40, 45, ALTENING_ICON));
      var3 += 30;
      this.buttonList.add(new GuiIconButton(8, var3, 2, 20, 20, 30, 30, IMPORT_ICON));
      var3 += 30;
      this.buttonList.add(new GuiIconButton(9, var3, 2, 20, 20, 30, 30, PROXY_ICON));
      this.textFields.add(new GuiTextFieldCustomFont(0, this.fontRendererObj, this.width / 2 - 46 - 156, this.height - 48 + 2, 156, 16));
      this.textFields.add(new GuiTextFieldCustomFont(1, this.fontRendererObj, this.width / 2 - 46 - 156, this.height - 22, 156, 16));
      this.textFields.get(0).setFocused(true);
      this.buttonDescriptions.put(0, "Email/Username");
      this.buttonDescriptions.put(1, "Password");
      this.buttonList.get(1).enabled = false;
      this.buttonList.get(2).enabled = false;
   }

   static {
      LookAndFeel var7 = UIManager.getLookAndFeel();

      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Throwable var9) {
         var7 = null;
      }
   }
}
