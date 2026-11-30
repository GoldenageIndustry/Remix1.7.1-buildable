package me.remix.ui.menu.altmanager;

import java.util.ArrayList;
import java.util.List;
import me.remix.alt.Alt;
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

public class AltEditState extends TextRenderState {
   private TextRenderState parentState;
   private GuiCustomTextField passwordField;
   private GuiCustomTextField emailField;
   private final AltManagerScreen altManagerScreen;
   private List<ClickRegion> clickRegions;
   private Alt alt;

   public AltEditState(AltManagerScreen dV, TextRenderState bC, Alt cOm2, float float4, float float5, float float6, float float7, int integer) {
      super(float4, float5, float6, float7, integer);
      this.altManagerScreen = dV;
      this.parentState = bC;
      this.alt = cOm2;
   }

   @Override
   public void drawCharacter(char character, int integer) {
      this.emailField.textboxKeyTyped(character, integer);
      this.passwordField.textboxKeyTyped(character, integer);
   }

   @Override
   public void reset() {
      float var1 = (this.y + this.width) / 2.0F;
      this.clickRegions = new ArrayList<>();
      this.clickRegions
         .add(
            new LabelButtonRegion(
               1,
               "Edit",
               var1 - 100.0F,
               this.height - 41.0F,
               var1 + 100.0F,
               this.height - 26.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      this.clickRegions
         .add(
            new LabelButtonRegion(
               2,
               "Cancel",
               var1 - 100.0F,
               this.height - 23.0F,
               var1 + 100.0F,
               this.height - 8.0F,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            )
         );
      this.clickRegions.add(new IconClickRegion(3, this.width + 25.0F, this.height - 15.0F, -1, new ResourceLocation("remix/gui/altmanager/Back.png"), 30, 30));
      this.emailField = new GuiCustomTextField(
         "Username/Email", (int)var1 - 100, (int)this.x + 50 + 18, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.passwordField = new GuiPasswordTextField(
         "Password", (int)var1 - 100, (int)this.x + 50 + 18 + 18, 200, 15, 0, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
      );
      this.emailField.setText(this.alt.getEmail());
      this.passwordField.setText(this.alt.getUsername());
   }

   @Override
   public void setStyle(int integer1, int integer2) {
      ProxyEditState.initRegions();
      RenderUtils.drawQuadOutline(this.width, this.x, this.y, this.height);
      Gui.drawRect(this.width, this.x + 1.0F, this.y, this.height, this.style);
      Gui.drawRect(this.width, this.x, this.y, this.x + 1.0F, RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum());

      for (ClickRegion var5 : this.clickRegions) {
         var5.setBounds(integer1, integer2);
      }

      this.emailField.drawTextBox();
      this.passwordField.drawTextBox();
      super.setStyle(integer1, integer2);
   }

   @Override
   public void initialize(int integer) {
      switch (integer) {
         case 1:
            this.alt.setEmail(this.emailField.getText());
            this.alt.setPassword(this.passwordField.getText());
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.altManager.setStatusMessage("Successfully edited an account!");
            this.parentState.reset();
            this.altManagerScreen.closeRenderState();
            break;
         case 2:
         case 3:
            this.altManagerScreen.closeRenderState();
      }
   }

   @Override
   public void drawRect(int integer1, int integer2, int integer3) {
      ProxyEditState.initRegions();

      for (ClickRegion var6 : this.clickRegions) {
         if (var6.isInside()) {
            this.initialize(var6.getEventMask());
         }
      }

      this.emailField.mouseClicked(integer1, integer2, integer3);
      this.passwordField.mouseClicked(integer1, integer2, integer3);
   }
}
