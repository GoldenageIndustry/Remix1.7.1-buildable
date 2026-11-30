package me.remix.ui.menu;

import java.util.ArrayList;
import java.util.List;
import me.remix.alt.Alt;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.ClickRegion;
import me.remix.ui.IconClickRegion;
import me.remix.ui.font.TextRenderState;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.menu.altmanager.AltEditState;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;

public final class AltEntryClickRegion extends ClickRegion {
   private List<IconClickRegion> iconRegions = new ArrayList<>();
   private static final ResourceLocation REMOVE_ICON = new ResourceLocation("remix/gui/altmanager/Remove.png");
   private Alt alt;
   private TextRenderState textRenderState;
   private static final ResourceLocation EDIT_ICON = new ResourceLocation("remix/gui/altmanager/Edit.png");
   private final AltManagerScreen altManagerScreen;

   @Override
   public void render(int integer1, int integer2, int integer3) {
      boolean var5 = this == AltManagerScreen.selectedAlt;
      boolean var6 = false;
      if (var5) {
         for (IconClickRegion var8 : this.iconRegions) {
            if (var8.isInside()) {
               var6 = true;
               this.handleAction(var8.getEventMask());
            }
         }

         if (!var6 && this.isInside()) {
            this.handleAction(this.eventMask);
         }
      }
   }

   public AltEntryClickRegion(AltManagerScreen dV, TextRenderState bC, float float3, float float4, float float5, float float6, int integer, Alt cOm2) {
      super(-1, float3, float4, float5, float6, integer);
      this.textRenderState = bC;
      this.alt = cOm2;
      this.iconRegions.add(new IconClickRegion(1, float5 - 15.0F, (float4 + float6) / 2.0F, -1, REMOVE_ICON, 33, 33));
      this.iconRegions.add(new IconClickRegion(2, float5 - 40.0F, (float4 + float6) / 2.0F, -1, EDIT_ICON, 33, 33));
      this.altManagerScreen = dV;
   }

   private void handleAction(int integer) {
      switch (integer) {
         case -1:
            RemixClientBootstrap var3 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.altManager.loginAlt(this.alt);
         case 0:
         default:
            break;
         case 1:
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.altManager.removeAlt(this.alt);
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.altManager
               .setStatusMessage(
                  String.format("Successfully removed the account \"%s\"!", this.alt.getPassword().isEmpty() ? this.alt.getEmail() : this.alt.getPassword())
               );
            this.textRenderState.reset();
            break;
         case 2:
            this.altManagerScreen
               .switchRenderState(
                  new AltEditState(
                     this.altManagerScreen,
                     this.textRenderState,
                     this.alt,
                     this.textRenderState.width,
                     this.textRenderState.x,
                     this.textRenderState.y,
                     this.textRenderState.height,
                     this.flags
                  )
               );
      }
   }

   @Override
   public void setBounds(int integer1, int integer2) {
      boolean var4 = this == AltManagerScreen.selectedAlt;
      String var5 = !this.alt.getPassword().isEmpty() ? this.alt.getPassword() : this.alt.getEmail();
      UnicodeFontRenderer var6 = RemixClientSecurityBootstrap.fontManager.comfortaa18;
      UnicodeFontRenderer var7 = RemixClientSecurityBootstrap.fontManager.comfortaa16;
      RenderUtils.drawPartialArc(this.minX, this.minY, this.maxX, this.maxY, 0.1F);
      Gui.drawRect(this.minX, this.minY, this.maxX, this.maxY, var4 ? -14935012 : this.flags);
      var6.drawCenteredString(var5, (this.maxX - this.minX) / 2.0F + this.minX, (int)((this.minY + this.maxY) / 2.0F - var6.getFontHeight() / 2.0F - 5.0F), -1);
      var7.drawCenteredString(
         this.alt.getEmail(), (this.maxX - this.minX) / 2.0F + this.minX, (int)((this.minY + this.maxY) / 2.0F - var7.getFontHeight() / 2.0F + 6.0F), -1
      );
      if (var4) {
         for (IconClickRegion var9 : this.iconRegions) {
            var9.setMinX((this.minY + this.maxY) / 2.0F);
            var9.setBounds(integer1, integer2);
         }
      }

      this.setInside(integer1 >= this.minX && integer2 >= this.minY && integer1 <= this.maxX && integer2 <= this.maxY);
   }

   public Alt getAlt() {
      return this.alt;
   }
}
