package net.minecraft.client.gui;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.util.RenderUtils;

public class GuiCustomTextField extends GuiTextField {
   public String placeholderText;
   public int backgroundColor;
   public int borderColor;

   @Override
   public void mouseClicked(int integer1, int integer2, int integer3) {
      boolean var4 = integer1 >= this.xPosition
         && integer1 < this.xPosition + this.width
         && integer2 >= this.yPosition
         && integer2 < this.yPosition + this.height;
      if (this.getVisible()) {
         this.setFocused(var4);
      }
   }

   @Override
   public void drawTextBox() {
      if (this.getVisible()) {
         if (this.getEnableBackgroundDrawing()) {
            RenderUtils.drawRoundedRectWithSegments(
               this.xPosition, this.yPosition, this.xPosition + this.width, this.yPosition + this.height, 0.5, this.backgroundColor, this.borderColor
            );
         }

         int var2 = this.isEnabled ? this.enabledColor : this.disabledColor;
         int var3 = this.cursorPosition - this.lineScrollOffset;
         int var4 = this.selectionEnd - this.lineScrollOffset;
         String var5 = this.text;
         if (!this.isFocused() && this.getText().length() == 0) {
            var5 = this.placeholderText;
         }

         String var6 = var5;
         boolean var7 = var3 >= 0 && var3 <= var6.length();
         boolean var8 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && var7;
         int var9 = this.enableBackgroundDrawing ? this.xPosition + 4 : this.xPosition;
         int var10 = this.enableBackgroundDrawing ? this.yPosition + (this.height - 8) / 2 : this.yPosition;
         int var11 = var9;
         if (var4 > var6.length()) {
            var4 = var6.length();
         }

         if (var6.length() > 0) {
            String var12 = var7 ? var6.substring(0, var3) : var6;
            var11 = (int)RemixClientSecurityBootstrap.fontManager.roboto18.drawStringAt(var12, var9, var10 + 1, var2);
         }

         boolean var15 = this.cursorPosition < this.text.length() || this.text.length() >= this.getMaxStringLength();
         int var13 = var11;
         if (!var7) {
            var13 = var3 > 0 ? var9 + this.width : var9;
         } else if (var15) {
            var13 = var11 - 1;
            var11--;
         }

         if (var6.length() > 0 && var7 && var3 < var6.length()) {
            RemixClientSecurityBootstrap.fontManager.roboto18.drawStringAt(var6.substring(var3), var11, var10 + 1, var2);
         }

         if (var8) {
            if (var15) {
               Gui.drawRect(var13, var10 - 1, var13 + 1, var10 + 1 + RemixClientSecurityBootstrap.fontManager.roboto18.measureStringWidth("_"), -3092272);
            } else {
               RemixClientSecurityBootstrap.fontManager.roboto18.drawStringAt("_", var13, var10 + 1, var2);
            }
         }

         if (var4 != var3) {
            float var14 = var9 + RemixClientSecurityBootstrap.fontManager.roboto18.getTextWidth(var6.substring(0, var4));
            this.drawCursorVertical(
               var13, var10 - 1, (int)var14 - 1, var10 + 1 + (int)RemixClientSecurityBootstrap.fontManager.roboto18.measureStringWidth(var6)
            );
         }
      }
   }

   public GuiCustomTextField(String string, int integer2, int integer3, int integer4, int integer5, int integer6, int integer7) {
      super(-1, null, integer2, integer3, integer4, integer5);
      this.placeholderText = string;
      this.backgroundColor = integer6;
      this.borderColor = integer7;
      this.setMaxStringLength(255);
   }
}
