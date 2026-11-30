package net.optifine.gui;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.ui.font.UnicodeFontRenderer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiTextField;

public final class GuiTextFieldCustomFont extends GuiTextField {
   public int placeholderColor;
   private UnicodeFontRenderer fontRenderer = RemixClientSecurityBootstrap.fontManager.roboto21;

   @Override
   public void drawTextBox() {
      if (this.getVisible()) {
         if (this.isFocused) {
            drawRect(
               this.xPosition - 1,
               this.yPosition + this.height + 3,
               this.xPosition + this.width + 1,
               this.yPosition + this.height + 2,
               RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum()
            );
         } else {
            drawRect(this.xPosition - 1, this.yPosition + this.height + 3, this.xPosition + this.width + 1, this.yPosition + this.height + 2, -6250336);
         }

         int var2 = this.isEnabled ? this.enabledColor : this.disabledColor;
         int var3 = this.cursorPosition - this.lineScrollOffset;
         int var4 = this.selectionEnd - this.lineScrollOffset;
         String var5 = this.fontRenderer.trimString(this.text.substring(this.lineScrollOffset), this.getWidth());
         boolean var6 = var3 >= 0 && var3 <= var5.length();
         boolean var7 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && var6;
         int var8 = this.enableBackgroundDrawing ? this.xPosition + 4 : this.xPosition;
         int var9 = this.enableBackgroundDrawing ? this.yPosition + (this.height - 8) / 2 : this.yPosition;
         int var10 = var8;
         if (var4 > var5.length()) {
            var4 = var5.length();
         }

         if (var5.length() > 0) {
            String var11 = var6 ? var5.substring(0, var3) : var5;
            var10 = (int)this.fontRenderer.drawStringAt(var11, var8, var9, var2);
         }

         boolean var15 = this.cursorPosition < this.text.length() || this.text.length() >= this.getMaxStringLength();
         int var12 = var10;
         if (!var6) {
            var12 = var3 > 0 ? var8 + this.width : var8;
         } else if (var15) {
            var12 = var10 - 1;
            var10--;
         }

         if (var5.length() > 0 && var6 && var3 < var5.length()) {
            var10 = (int)this.fontRenderer.drawStringAt(var5.substring(var3), var10, var9, var2);
         }

         if (var7) {
            if (var15) {
               Gui.drawRect(var12, var9 - 1, var12 + 1, var9 + 1 + this.fontRenderer.getFontHeight(), -3092272);
            } else {
               this.fontRenderer.drawStringAt("_", var12, var9, var2);
            }
         }

         if (var4 != var3) {
            int var13 = var8 + this.fontRenderer.getTextWidth(var5.substring(0, var4));
            this.drawCursorVertical(var12, var9 - 1, var13 - 1, var9 + 1 + this.fontRendererInstance.FONT_HEIGHT);
         }
      }
   }

   public GuiTextFieldCustomFont(int integer1, FontRenderer oi, int integer3, int integer4, int integer5, int integer6) {
      super(integer1, oi, integer3, integer4, integer5, integer6);
      this.placeholderColor = 0;
   }
}
