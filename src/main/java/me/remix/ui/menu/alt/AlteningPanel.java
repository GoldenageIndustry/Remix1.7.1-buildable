package me.remix.ui.menu.alt;

import com.thealtening.api.TheAltening;
import java.util.ArrayList;
import java.util.List;
import me.remix.alt.AlteningServiceManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.ClickRegion;
import me.remix.ui.IconClickRegion;
import me.remix.ui.clickgui.LabelButtonRegion;
import me.remix.ui.font.TextRenderState;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.menu.AltManagerScreen;
import me.remix.ui.menu.GuiPasswordTextField;
import me.remix.ui.menu.altmanager.ProxyEditState;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;

public class AlteningPanel extends TextRenderState {
   private GuiPasswordTextField apiKeyField;
   private static final ResourceLocation ALTENING_LOGO_TEXTURE = new ResourceLocation("remix/gui/altmanager/TheAlteningColored.png");
   private final AltManagerScreen altManagerScreen;
   private LabelButtonRegion serviceButton;
   private List<ClickRegion> clickRegions;
   private int accentColor = -13782665;

   @Override
   public void initialize(int integer) {
      ProxyEditState.initRegions();
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      AlteningServiceManager var3 = RemixClientBootstrap.alteningServiceManager;
      switch (integer) {
         case 1:
            if (!var3.getCurrentService().isEmpty()) {
               var3.getAlteningApi();
               String var5 = TheAltening.b();
               if (var5 != null) {
                  this.altManagerScreen.altManager.loginWithCredentials(var5, "RemixOP");
               } else {
                  this.altManagerScreen.altManager.setStatusMessage("Failed getting alt token!");
               }
            } else {
               this.altManagerScreen.altManager.setStatusMessage("Please set your token!");
            }
            break;
         case 2:
            var3.cycleService();
            this.serviceButton.setLabel("Service: " + var3.getServiceName());
            break;
         case 3:
            String var4 = this.apiKeyField.text;
            new Thread(() -> this.setAlteningApiKey(var3, var4)).start();
            break;
         case 4:
            this.altManagerScreen.closeRenderState();
      }
   }

   @Override
   public void setStyle(int integer1, int integer2) {
      ProxyEditState.initRegions();
      RenderUtils.drawQuadOutline(this.width, this.x, this.y, this.height);
      Gui.drawRect(this.width, this.x + 1.0F, this.y, this.height, this.style);
      Gui.drawRect(this.width, this.x, this.y, this.x + 1.0F, this.accentColor);

      for (ClickRegion var5 : this.clickRegions) {
         var5.setBounds(integer1, integer2);
      }

      UnicodeFontRenderer var7 = RemixClientSecurityBootstrap.fontManager.roboto32;
      float var8 = (this.y + this.width) / 2.0F;
      float var6 = var7.getTextWidth("The Altening") / 2;
      RenderUtils.drawTexturedQuad(ALTENING_LOGO_TEXTURE, (double)(var8 - 17.0F), (double)(this.x + 20.0F), 74.0F, 84.0F, new int[]{0, 0, 0, 30});
      RenderUtils.drawTexturedQuad(ALTENING_LOGO_TEXTURE, (double)(var8 - 18.5F), (double)(this.x + 19.0F), 74.0F, 84.0F, new int[]{255, 255, 255, 255});
      var7.drawStringAt("The ", var8 - var6, this.x + 65.0F, -1);
      var7.drawStringAt("Altening", var8 - var6 + var7.getTextWidth("The "), this.x + 65.0F, this.accentColor);
      Gui.drawRect(var8 - 30.0F, this.x + 91.0F, var8 + 30.0F, this.x + 92.0F, this.accentColor);
      this.serviceButton.setBounds(integer1, integer2);
      this.apiKeyField.drawTextBox();
      super.setStyle(integer1, integer2);
   }

   @Override
   public void drawCharacter(char character, int integer) {
      this.apiKeyField.textboxKeyTyped(character, integer);
   }

   public AlteningPanel(AltManagerScreen dV, float float2, float float3, float float4, float float5, int integer) {
      super(float2, float3, float4, float5, integer);
      this.altManagerScreen = dV;
   }

   @Override
   public void drawRect(int integer1, int integer2, int integer3) {
      ProxyEditState.initRegions();

      for (ClickRegion var6 : this.clickRegions) {
         if (var6.isInside()) {
            this.initialize(var6.getEventMask());
         }
      }

      if (this.serviceButton.isInside()) {
         this.initialize(this.serviceButton.eventMask);
      }

      this.apiKeyField.mouseClicked(integer1, integer2, integer3);
   }

   private void setAlteningApiKey(AlteningServiceManager coM2, String string) {
      ProxyEditState.initRegions();
      this.altManagerScreen.altManager.setStatusMessage("Trying to set token...");
      if (coM2.getAlteningApi() == null) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.alteningServiceManager.setAlteningApi(new TheAltening(string));
      } else {
         coM2.getAlteningApi().a = string;
      }

      this.altManagerScreen.altManager.setStatusMessage("Successfully set the token!");
      coM2.setServiceName(string);
   }

   @Override
   public void reset() {
      float var1 = (this.y + this.width) / 2.0F;
      this.clickRegions = new ArrayList<>();
      this.clickRegions.add(new LabelButtonRegion(1, "Generate", var1 - 100.0F, this.height - 59.0F, var1 + 100.0F, this.height - 44.0F, this.accentColor));
      StringBuilder var10004 = new StringBuilder().append("Service: ");
      RemixClientBootstrap var10005 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.serviceButton = new LabelButtonRegion(
         2,
         var10004.append(RemixClientBootstrap.alteningServiceManager.getServiceName()).toString(),
         var1 - 100.0F,
         this.height - 41.0F,
         var1 + 100.0F,
         this.height - 26.0F,
         this.accentColor
      );
      this.clickRegions.add(new LabelButtonRegion(3, "Set API Key", var1 - 100.0F, this.height - 23.0F, var1 + 100.0F, this.height - 8.0F, this.accentColor));
      this.clickRegions.add(new IconClickRegion(4, this.width + 25.0F, this.height - 15.0F, -1, new ResourceLocation("remix/gui/altmanager/Back.png"), 30, 30));
      this.apiKeyField = new GuiPasswordTextField("API Key", (int)var1 - 100, (int)this.x + 50 + 18 + 18 + 25, 200, 15, 0, this.accentColor);
   }
}
