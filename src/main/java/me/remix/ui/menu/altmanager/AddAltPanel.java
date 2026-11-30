package me.remix.ui.menu.altmanager;

import java.util.ArrayList;
import java.util.List;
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
import net.minecraft.util.ResourceLocation;

public class AddAltPanel extends TextRenderState {
   private GuiCustomTextField passwordField;
   private GuiCustomTextField usernameField;
   private final AltManagerScreen altManagerScreen;
   private List<ClickRegion> buttons;
   private GuiCustomTextField emailPasswordField;

   @Override
   public void reset() {
      float var1 = (this.y + this.width) / 2.0F;
      this.buttons = new ArrayList<>();
      this.buttons
         .add(
            new LabelButtonRegion(
               1,
               "Add",
               var1 - 100.0F,
               this.height - 23.0F,
               var1 + 100.0F,
               this.height - 8.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      this.buttons
         .add(
            new LabelButtonRegion(
               2,
               "Login",
               var1 - 100.0F,
               this.height - 41.0F,
               var1 + 100.0F,
               this.height - 26.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      this.buttons.add(new IconClickRegion(3, this.width + 25.0F, this.height - 15.0F, -1, new ResourceLocation("remix/gui/altmanager/Back.png"), 30, 30));
      this.emailPasswordField = new GuiCustomTextField(
         "Email:Password", (int)var1 - 100, (int)this.x + 50, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.usernameField = new GuiCustomTextField(
         "Username", (int)var1 - 100, (int)this.x + 50 + 18, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.passwordField = new GuiPasswordTextField(
         "Password", (int)var1 - 100, (int)this.x + 50 + 18 + 18, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.usernameField.setMaxStringLength(999);
      this.passwordField.setMaxStringLength(999);
   }

   @Override
   public void drawRect(int integer1, int integer2, int integer3) {
      ProxyEditState.initRegions();

      for (ClickRegion var6 : this.buttons) {
         if (var6.isInside()) {
            this.initialize(var6.getEventMask());
         }
      }

      this.emailPasswordField.mouseClicked(integer1, integer2, integer3);
      this.usernameField.mouseClicked(integer1, integer2, integer3);
      this.passwordField.mouseClicked(integer1, integer2, integer3);
   }

   @Override
   public void setStyle(int integer1, int integer2) {
      ProxyEditState.initRegions();
      RenderUtils.drawQuadOutline(this.width, this.x, this.y, this.height);
      Gui.drawRect(this.width, this.x + 1.0F, this.y, this.height, this.style);
      Gui.drawRect(this.width, this.x, this.y, this.x + 1.0F, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());

      for (ClickRegion var5 : this.buttons) {
         var5.setBounds(integer1, integer2);
      }

      this.emailPasswordField.drawTextBox();
      this.usernameField.drawTextBox();
      this.passwordField.drawTextBox();
      super.setStyle(integer1, integer2);
   }

   public AddAltPanel(AltManagerScreen dV, float float2, float float3, float float4, float float5, int integer) {
      super(float2, float3, float4, float5, integer);
      this.altManagerScreen = dV;
   }

   @Override
   public void initialize(int integer) {
      ProxyEditState.initRegions();
      String var3 = this.emailPasswordField.getText();
      String var4 = this.usernameField.getText();
      String var5 = this.passwordField.getText();
      switch (integer) {
         case 1:
            if (var3.isEmpty()) {
               if (!var4.isEmpty()) {
                  this.altManagerScreen.altManager.addCredentialsAlt(var4, var5);
                  this.altManagerScreen.altManager.setStatusMessage(String.format("Successfully added the alt \"%s\"!", var4));
                  this.altManagerScreen.closeRenderState();
                  RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                  RemixClientBootstrap.configConsumerRegistry.reloadAll();
               } else {
                  this.altManagerScreen.altManager.setStatusMessage("Please enter an Username/Email");
               }
            } else {
               String[] var7 = var3.split(":");
               if (var7.length == 1) {
                  this.altManagerScreen.altManager.addCredentialsAlt(var7[0], "");
               } else if (var7.length == 2) {
                  this.altManagerScreen.altManager.addCredentialsAlt(var7[0], var7[1]);
               }

               this.altManagerScreen.altManager.setStatusMessage(String.format("Successfully added the alt \"%s\"!", var7[0]));
               this.altManagerScreen.closeRenderState();
            }
            break;
         case 2:
            if (var3.isEmpty()) {
               this.altManagerScreen.altManager.loginWithCredentials(var4, var5);
            } else {
               String[] var6 = this.emailPasswordField.getText().split(":");
               if (var6.length == 1) {
                  this.altManagerScreen.altManager.loginWithCredentials(var6[0], "");
               } else if (var6.length == 2) {
                  this.altManagerScreen.altManager.loginWithCredentials(var6[0], var6[1]);
               }
            }
            break;
         case 3:
            this.altManagerScreen.closeRenderState();
      }
   }

   @Override
   public void drawCharacter(char character, int integer) {
      this.emailPasswordField.textboxKeyTyped(character, integer);
      this.usernameField.textboxKeyTyped(character, integer);
      this.passwordField.textboxKeyTyped(character, integer);
   }
}
