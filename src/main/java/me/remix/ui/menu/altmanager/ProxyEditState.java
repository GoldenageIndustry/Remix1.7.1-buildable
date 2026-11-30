package me.remix.ui.menu.altmanager;

import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import me.remix.alt.AltManager;
import me.remix.alt.ProxyConnectionInfo;
import me.remix.alt.ProxyManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.ClickRegion;
import me.remix.ui.IconClickRegion;
import me.remix.ui.clickgui.LabelButtonRegion;
import me.remix.ui.font.TextRenderState;
import me.remix.ui.menu.AltManagerScreen;
import me.remix.ui.menu.GuiPasswordTextField;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiCustomTextField;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import xyz.vladymyr.velix.http.ProxyType;
import xyz.vladymyr.velix.http.ProxyTypeOrdinalMap;

public class ProxyEditState extends TextRenderState {
   private final AltManagerScreen altManagerScreen;
   private static Entity[] DECRYPTION_ENTITIES;
   private List<LabelButtonRegion> buttonRegions;
   private TextRenderState parentState;
   private GuiCustomTextField addressField;
   private GuiPasswordTextField passwordField;
   private IconClickRegion backRegion;
   private GuiCustomTextField usernameField;

   private static void pingProxyHost(String[] arr, String string) {
      try {
         long var3 = System.currentTimeMillis();
         InetAddress var5 = InetAddress.getByName(arr[0]);
         if (var5.isReachable(5000)) {
            RemixClientBootstrap var8 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            AltManager var9 = RemixClientBootstrap.altManager;
            Object[] var12 = new Object[]{string, null, null};
            RemixClientBootstrap var14 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            var12[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
            var12[2] = System.currentTimeMillis() - var3;
            var9.setStatusMessage(String.format("Successfully set '%s' as %s Proxy! (%s ms)", var12));
         } else {
            RemixClientBootstrap var10 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            AltManager var11 = RemixClientBootstrap.altManager;
            Object[] var13 = new Object[]{string, null};
            RemixClientBootstrap var15 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            var13[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
            var11.setStatusMessage(String.format("Successfully set '%s' as %s Proxy! (5000 ms <)", var13));
         }
      } catch (IOException var6) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         AltManager var7 = RemixClientBootstrap.altManager;
         Object[] var10002 = new Object[]{string, null};
         RemixClientBootstrap var10005 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         var10002[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
         var7.setStatusMessage(String.format("Successfully set '%s' as %s Proxy! (Failed Pinging)", var10002));
         var6.printStackTrace();
      }
   }

   @Override
   public void initialize(int integer) {
      initRegions();
      String[] var3 = this.addressField.text.split(":");
      switch (integer) {
         case 1:
            ProxyConnectionInfo var4 = null;
            RemixClientBootstrap var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2 && this.addressField.text.isEmpty()) {
               var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.altManager.setStatusMessage("Proxy successfully reset!");
            } else {
               int[] var10 = ProxyTypeOrdinalMap.ORDINALS;
               RemixClientBootstrap var17 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               switch (var10[RemixClientBootstrap.proxyManager.getProxyType().ordinal()]) {
                  case 1:
                     var4 = new ProxyConnectionInfo(var3[0], var3[1], this.usernameField.getText(), this.passwordField.getText(), ProxyType.enumSelf1);
                     break;
                  case 2:
                     var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                     String var5 = RemixClientBootstrap.proxyManager.fetchNordVpnHost();
                     var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                     ProxyManager var6 = RemixClientBootstrap.proxyManager;
                     if (!this.usernameField.getText().isEmpty() && !this.passwordField.getText().isEmpty()) {
                        var6.username = this.usernameField.getText();
                        var6.password = this.passwordField.getText();
                     }

                     var4 = new ProxyConnectionInfo(var5, "1080", var6.username, var6.password, ProxyType.enumSelf2);
                     break;
                  default:
                     String var18 = var3[0];
                     String var10003 = var3[1];
                     RemixClientBootstrap var10004 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                     var4 = new ProxyConnectionInfo(var18, var10003, RemixClientBootstrap.proxyManager.getProxyType());
               }

               var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               AltManager var14 = RemixClientBootstrap.altManager;
               Object[] var19 = new Object[]{this.addressField.text, null};
               RemixClientBootstrap var10005 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               var19[1] = RemixClientBootstrap.proxyManager.getProxyType().getDisplayName();
               var14.setStatusMessage(String.format("Successfully set '%s' as %s Proxy!", var19));
               String var7 = var4.getPassword() + ":" + var4.getPort();
               new Thread(() -> pingProxyHost(var3, var7)).start();
            }

            var9 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.proxyManager.setActiveProxy(var4);
            break;
         case 2:
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.proxyManager.cycleProxyType();
            LabelButtonRegion var8 = this.buttonRegions.get(2);
            StringBuilder var10001 = new StringBuilder().append("Type: ");
            RemixClientBootstrap var10002 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            var8.setLabel(var10001.append(RemixClientBootstrap.proxyManager.getProxyType().getDisplayName()).toString());
            break;
         case 3:
         case 4:
            this.altManagerScreen.closeRenderState();
      }
   }

   @Override
   public void drawCharacter(char character, int integer) {
      this.addressField.textboxKeyTyped(character, integer);
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf1) {
         var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2) {
            return;
         }
      }

      this.usernameField.textboxKeyTyped(character, integer);
      this.passwordField.textboxKeyTyped(character, integer);
   }

   public static Entity[] initRegions() {
      return DECRYPTION_ENTITIES;
   }

   public static void setDecryptionEntities(Entity[] arr) {
      DECRYPTION_ENTITIES = arr;
   }

   public ProxyEditState(AltManagerScreen dV, float float2, float float3, float float4, float float5, int integer) {
      super(float2, float3, float4, float5, integer);
      this.altManagerScreen = dV;
   }

   @Override
   public void setStyle(int integer1, int integer2) {
      RenderUtils.drawQuadOutline(this.width, this.x, this.y, this.height);
      initRegions();
      Gui.drawRect(this.width, this.x + 1.0F, this.y, this.height, this.style);
      Gui.drawRect(this.width, this.x, this.y, this.x + 1.0F, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());

      for (ClickRegion var5 : this.buttonRegions) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2 || var5 == this.buttonRegions.get(0)) {
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            if (RemixClientBootstrap.proxyManager.getProxyType() == ProxyType.enumSelf2 || var5 == this.buttonRegions.get(1)) {
               continue;
            }
         }

         var5.setBounds(integer1, integer2);
      }

      RemixClientBootstrap var7 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2) {
         this.addressField.drawTextBox();
      }

      label23: {
         var7 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf1) {
            var7 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2) {
               break label23;
            }
         }

         this.usernameField.drawTextBox();
         this.passwordField.drawTextBox();
      }

      this.backRegion.setBounds(integer1, integer2);
      super.setStyle(integer1, integer2);
   }

   @Override
   public void drawRect(int integer1, int integer2, int integer3) {
      initRegions();

      for (ClickRegion var6 : this.buttonRegions) {
         if (var6.isInside()) {
            this.initialize(var6.getEventMask());
         }
      }

      if (this.backRegion.isInside()) {
         this.initialize(this.backRegion.getEventMask());
      }

      label21: {
         this.addressField.mouseClicked(integer1, integer2, integer3);
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf1) {
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            if (RemixClientBootstrap.proxyManager.getProxyType() != ProxyType.enumSelf2) {
               break label21;
            }
         }

         this.usernameField.mouseClicked(integer1, integer2, integer3);
         this.passwordField.mouseClicked(integer1, integer2, integer3);
      }

      this.backRegion.render(integer1, integer2, integer3);
   }

   @Override
   public void reset() {
      float var2 = (this.y + this.width) / 2.0F;
      this.buttonRegions = new ArrayList<>();
      this.buttonRegions
         .add(
            new LabelButtonRegion(
               1,
               "Set Proxy",
               var2 - 100.0F,
               this.height - 59.0F,
               var2 + 100.0F,
               this.height - 44.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      this.buttonRegions
         .add(
            new LabelButtonRegion(
               1,
               "Generate Proxy",
               var2 - 100.0F,
               this.height - 59.0F,
               var2 + 100.0F,
               this.height - 44.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      List var10000 = this.buttonRegions;
      StringBuilder var10004 = new StringBuilder().append("Type: ");
      RemixClientBootstrap var10005 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      var10000.add(
         new LabelButtonRegion(
            2,
            var10004.append(RemixClientBootstrap.proxyManager.getProxyType().getDisplayName()).toString(),
            var2 - 100.0F,
            this.height - 41.0F,
            var2 + 100.0F,
            this.height - 26.0F,
            RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
         )
      );
      this.buttonRegions
         .add(
            new LabelButtonRegion(
               3,
               "Cancel",
               var2 - 100.0F,
               this.height - 23.0F,
               var2 + 100.0F,
               this.height - 8.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      initRegions();
      this.backRegion = new IconClickRegion(4, this.width + 25.0F, this.height - 15.0F, -1, new ResourceLocation("remix/gui/altmanager/Back.png"), 30, 30);
      this.addressField = new GuiCustomTextField(
         "IP:Port", (int)var2 - 100, (int)this.x + 68, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.usernameField = new GuiCustomTextField(
         "Username", (int)var2 - 100, (int)this.x + 86, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.passwordField = new GuiPasswordTextField(
         "Password", (int)var2 - 100, (int)this.x + 104, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
   }

   static {
      setDecryptionEntities(new Entity[3]);
   }
}
