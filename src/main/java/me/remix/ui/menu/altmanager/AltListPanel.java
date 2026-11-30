package me.remix.ui.menu.altmanager;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import me.remix.alt.AccountType;
import me.remix.alt.Alt;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.ClickRegion;
import me.remix.ui.IconClickRegion;
import me.remix.ui.clickgui.HorizontalScrollbarRegion;
import me.remix.ui.font.TextRenderState;
import me.remix.ui.menu.AltEntryClickRegion;
import me.remix.ui.menu.AltManagerScreen;
import me.remix.ui.menu.alt.AlteningPanel;
import me.remix.util.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import xyz.vladymyr.velix.util.swing.ModalTopmostFileChooser;

public class AltListPanel extends TextRenderState {
   private static final ResourceLocation THE_ALTENING_ICON = new ResourceLocation("remix/gui/altmanager/TheAltening.png");
   private int sideMargin;
   private static final ResourceLocation PROXY_ICON = new ResourceLocation("remix/gui/altmanager/Proxy.png");
   private static final ResourceLocation BACK_ICON = new ResourceLocation("remix/gui/altmanager/Back.png");
   private List<AltEntryClickRegion> altRows;
   private final AltManagerScreen altManagerScreen;
   private List<IconClickRegion> iconButtons;
   private HorizontalScrollbarRegion horizontalScrollbar;
   private static final ResourceLocation ADD_ICON = new ResourceLocation("remix/gui/altmanager/Add.png");
   private List<Alt> alts;
   private static final ResourceLocation IMPORT_ICON = new ResourceLocation("remix/gui/altmanager/Import.png");

   @Override
   public void setStyle(int integer1, int integer2) {
      RenderUtils.drawQuadOutline(this.width, this.x, this.y, this.height);
      Gui.drawRect(this.width, this.x + this.sideMargin, this.y, this.height - this.sideMargin, this.style);
      Gui.drawRect(this.width, this.x, this.y, this.x + this.sideMargin, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());
      ProxyEditState.initRegions();
      Gui.drawRect(this.width, this.height - this.sideMargin, this.y, this.height, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());
      GL11.glPushMatrix();
      GL11.glEnable(3089);
      RenderUtils.drawQuad(this.width, this.x + this.sideMargin + 1.0F, this.y, this.height - this.sideMargin);

      for (AltEntryClickRegion var5 : this.altRows) {
         var5.setMinX(var5.getMinX() - this.horizontalScrollbar.getWidth());
         var5.setMaxX(var5.getMaxY() - this.horizontalScrollbar.getWidth());
         if (var5.getMaxY() < this.height && var5.getMinX() > this.x) {
            var5.setBounds(integer1, integer2);
         }

         var5.setMinX(var5.getMinX() + this.horizontalScrollbar.getWidth());
         var5.setMaxX(var5.getMaxY() + this.horizontalScrollbar.getWidth());
      }

      GL11.glDisable(3089);
      GL11.glPopMatrix();

      for (IconClickRegion var8 : this.iconButtons) {
         var8.setBounds(integer1, integer2);
      }

      byte var7 = 5;
      int var9 = var7 + this.alts.size() * (32 + var7);
      if (var9 > this.height - this.x - this.sideMargin * 2) {
         this.horizontalScrollbar.setBounds(integer1, integer2);
      }

      super.setStyle(integer1, integer2);
   }

   @Override
   public void reset() {
      ProxyEditState.initRegions();
      byte var2 = 5;
      int var3 = this.sideMargin + var2;
      byte var4 = 32;
      this.altRows = new ArrayList<>();
      this.iconButtons = new ArrayList<>();

      for (Alt var6 : this.alts) {
         this.altRows
            .add(new AltEntryClickRegion(this.altManagerScreen, this, this.width + 5.0F, this.x + var3, this.y - 5.0F, this.x + var3 + var4, this.style, var6));
         var3 += var4 + var2;
      }

      this.iconButtons.add(new IconClickRegion(1, (this.width + this.y) / 2.0F, this.x + this.sideMargin / 2.0F, -1, THE_ALTENING_ICON, 40, 45));
      this.iconButtons.add(new IconClickRegion(420, this.y - 25.0F, this.x + this.sideMargin / 2.0F, -1, PROXY_ICON, 30, 30));
      this.iconButtons.add(new IconClickRegion(2, this.width + 25.0F, this.height - this.sideMargin / 2.0F, -1, BACK_ICON, 30, 30));
      this.iconButtons.add(new IconClickRegion(3, (this.width + this.y) / 2.0F, this.height - this.sideMargin / 2.0F, -1, ADD_ICON, 30, 30));
      this.iconButtons.add(new IconClickRegion(4, this.y - 25.0F, this.height - this.sideMargin / 2.0F, -1, IMPORT_ICON, 30, 30));
      this.horizontalScrollbar = new HorizontalScrollbarRegion(
         this.y - 3.0F,
         this.x + this.sideMargin,
         this.y - 1.0F,
         this.height - this.sideMargin,
         AltManagerScreen.PANEL_HIGHLIGHT_COLOR,
         this,
         var3 - this.sideMargin
      );
      super.reset();
   }

   @Override
   public void drawRect(int integer1, int integer2, int integer3) {
      ProxyEditState.initRegions();

      for (ClickRegion var6 : this.iconButtons) {
         if (var6.isInside()) {
            this.initialize(var6.getEventMask());
         }
      }

      for (AltEntryClickRegion var8 : this.altRows) {
         if (var8.isInside()) {
            if (var8 == AltManagerScreen.selectedAlt) {
               var8.render(integer1, integer2, integer3);
            } else {
               AltManagerScreen.selectedAlt = var8;
            }
         }
      }

      if (this.horizontalScrollbar.isInside()) {
         this.horizontalScrollbar.render(integer1, integer2, integer3);
      }
   }

   @Override
   public void mouseClicked(int integer1, int integer2) {
      this.horizontalScrollbar.disable();
      super.mouseClicked(integer1, integer2);
   }

   public AltListPanel(AltManagerScreen dV, float float2, float float3, float float4, float float5, int integer6, int integer7, List<Alt> list) {
      super(float2, float3, float4, float5, integer6);
      this.altManagerScreen = dV;
      this.sideMargin = integer7;
      this.alts = list;
   }

   @Override
   public void initialize(int integer) {
      ProxyEditState.initRegions();
      Minecraft var3 = Minecraft.getMinecraft();
      switch (integer) {
         case 1:
            this.altManagerScreen.switchRenderState(new AlteningPanel(this.altManagerScreen, this.width, this.x, this.y, this.height, this.style));
            break;
         case 2:
            var3.displayGuiScreen(this.altManagerScreen.getParentScreen());
            break;
         case 3:
            this.altManagerScreen.switchRenderState(new AddAltPanel(this.altManagerScreen, this.width, this.x, this.y, this.height, this.style));
            break;
         case 4:
            ModalTopmostFileChooser var4 = new ModalTopmostFileChooser(this, FileSystemView.getFileSystemView().getHomeDirectory());
            var4.setFocusable(true);
            var4.grabFocus();
            var4.requestFocus();
            var4.transferFocus();
            var4.setMultiSelectionEnabled(false);
            var4.setFileSelectionMode(0);
            var4.addChoosableFileFilter(new FileNameExtensionFilter("TXT files", "txt"));
            if (var4.isFocusable()) {
               var4.requestFocus();
            }

            int var5 = var4.showOpenDialog(null);
            if (var5 != 0) {
               break;
            }

            File var6 = var4.getSelectedFile();

            String var9;
            try (BufferedReader var7 = new BufferedReader(new FileReader(var6))) {
               while ((var9 = var7.readLine()) != null) {
                  String[] var10 = var9.split(":");
                  AccountType var14 = AccountType.CRACKED;
                  String var13 = "";
                  String var12 = "";
                  String var11 = "";
                  switch (var10.length) {
                     case 1:
                        String var15 = var10[0];
                        if (var15.contains("@")) {
                           return;
                        }

                        var11 = var10[0];
                        break;
                     case 2:
                        var12 = var10[0];
                        var13 = var10[1];
                        var14 = AccountType.PREMIUM;
                        break;
                     case 3:
                        var12 = var10[0];
                        var13 = var10[1];
                        var11 = var10[2];
                        var14 = AccountType.PREMIUM;
                  }

                  this.altManagerScreen.altManager.addAlt(new Alt(var12, var11, var13, var14));
                  this.reset();
               }
            } catch (IOException var28) {
               var28.printStackTrace();
            }
            break;
         case 420:
            this.altManagerScreen.switchRenderState(new ProxyEditState(this.altManagerScreen, this.width, this.x, this.y, this.height, this.style));
      }
   }
}
