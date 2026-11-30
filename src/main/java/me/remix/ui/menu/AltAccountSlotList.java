package me.remix.ui.menu;

import java.awt.Color;
import me.remix.alt.Alt;
import me.remix.alt.AltManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FilteredGuiSlot;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;

public final class AltAccountSlotList extends FilteredGuiSlot {
   private final AltManager altManager;
   protected static final UnicodeFontRenderer emailFont = RemixClientSecurityBootstrap.fontManager.roboto18;
   protected static final UnicodeFontRenderer passwordFont = RemixClientSecurityBootstrap.fontManager.roboto21;

   @Override
   protected void drawBackground() {
      RenderUtils.drawBoxEdges(0.0, 0.0, this.width, this.height, 1426063360, 1426063360, 1.0);
   }

   @Override
   protected void drawSlot(int integer1, int integer2, int integer3, int integer4, int integer5, int integer6) {
      if (integer1 >= 0 && integer1 < this.altManager.getAlts().size()) {
         boolean var8 = this.isSelected(integer1);
         int var9 = var8 ? -14671840 : new Color(-14671840).darker().getRGB();
         Gui.drawRect(integer2, integer3, integer2 + 200, integer3 + integer4, var9);
         me.remix.util.RenderUtils.drawPartialArc(integer2, integer3, integer2 + 200, integer3 + integer4, 0.1F);
         Alt var10 = this.altManager.getAlts().get(integer1);
         if (this.mc.getSession().getUsername().equalsIgnoreCase(var10.getPassword())) {
            Gui.drawRect(integer2 - 12, integer3, integer2 - 8, integer3 + integer4, new Color(46, 204, 113).getRGB());
            Gui.drawRect(integer2 - 14, integer3, integer2 - 10, integer3 + integer4, new Color(39, 174, 96).getRGB());
         }

         String var11 = var10.getEmail();
         String var12 = var10.getPassword();
         UnicodeFontRenderer var13 = emailFont;
         int var14 = (int)var13.getFontHeight();
         int var15 = (int)passwordFont.getFontHeight();
         int var16 = var8 ? new Color(-14671840).darker().getRGB() : -14671840;
         Gui.drawRect(integer2 + 2, integer3 + integer4 / 2 - 14, integer2 + 4 + 26, integer3 + integer4 / 2 - 12 + 26, var16);
         passwordFont.drawStringAt(
            var12, integer2 - 2 + this.getListWidth() / 2 - passwordFont.getTextWidth(var12) / 2, integer3 + integer4 / 2 - var15 - var15 / 4, 16777215
         );
         var13.drawStringAt(var11, integer2 - 2 + this.getListWidth() / 2 - var13.getTextWidth(var11) / 2, integer3 + integer4 / 2 + var14 / 4 + 2, 16777215);
         this.mc.getTextureManager().bindTexture(var10.headTexture == null ? Alt.DEFAULT_HEAD_TEXTURE : var10.headTexture);
         GuiScreen.drawModalRectWithCustomSizedTexture(integer2 + 4, integer3 + integer4 / 2 - 12, 0.0F, 0.0F, 24.0F, 24.0F, 24.0F, 24.0F, 24.0F, 24.0F);
         if (var10.favorite) {
            RenderUtils.drawGradientPolygon(integer2, integer3, integer2 + this.getListWidth() - 4, integer3 + integer4, -1.1576279E9F, -1157627904, 0);
            var13.drawStringAt(
               "Authenticating...",
               integer2 - 2 + this.getListWidth() / 2 - var13.getTextWidth("Authenticating...") / 2,
               integer3 + integer4 / 2 - var14 / 2,
               -1401332
            );
         }
      } else {
         emailFont.drawStringAt(
            "§cFailed to load account.",
            integer2 - 2 + this.getListWidth() / 2 - this.mc.fontRendererObj.getStringWidth("§cFailed to load account.") / 2,
            integer3 + integer4 / 2 - this.mc.fontRendererObj.FONT_HEIGHT / 2,
            16777215
         );
      }
   }

   @Override
   public void drawScreen(int integer1, int integer2, float float3) {
      super.drawScreen(integer1, integer2, float3);
   }

   @Override
   protected int getContentHeight() {
      return this.getSize() * this.slotHeight;
   }

   @Override
   public boolean isSelected(int integer) {
      return this.mc.currentScreen instanceof GuiAltManager && integer == ((GuiAltManager)this.mc.currentScreen).selectedAltIndex;
   }

   @Override
   protected void elementClicked(int integer1, boolean boolean2, int integer3, int integer4) {
      if (this.mc.currentScreen instanceof GuiAltManager) {
         GuiAltManager var5 = (GuiAltManager)this.mc.currentScreen;
         var5.selectedAltIndex = integer1;
         boolean var6 = var5.selectedAltIndex >= 0 && var5.selectedAltIndex < this.getSize();
         if (boolean2 && var6) {
            this.altManager.loginAlt(this.altManager.getAlts().get(integer1));
         }
      }
   }

   @Override
   public int getSize() {
      return this.altManager.getAlts().size();
   }

   public AltAccountSlotList(Minecraft mT, int integer2, int integer3, int integer4, int integer5, int integer6) {
      super(mT, integer2, integer3, integer4, integer5, integer6);
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.altManager = RemixClientBootstrap.altManager;
   }
}
