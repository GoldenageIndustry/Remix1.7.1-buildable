package me.remix.ui.menu;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.util.RenderUtils;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiCustomTextField;

public class GuiPasswordTextField extends GuiCustomTextField {
   public GuiPasswordTextField(String string, int integer2, int integer3, int integer4, int integer5, int integer6, int integer7) {
      super(string, integer2, integer3, integer4, integer5, integer6, integer7);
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
         StringBuilder var6 = new StringBuilder();

         for (int var7 = 0; var7 < var5.length(); var7++) {
            var6.append("*");
         }

         var5 = var6.toString();
         if (!this.isFocused() && var5.isEmpty()) {
            var5 = this.placeholderText;
         }

         boolean var16 = var3 >= 0 && var3 <= var5.length();
         boolean var8 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && var16;
         int var9 = this.enableBackgroundDrawing ? this.xPosition + 4 : this.xPosition;
         int var10 = this.enableBackgroundDrawing ? this.yPosition + (this.height - 8) / 2 : this.yPosition;
         int var11 = var9;
         if (var4 > var5.length()) {
            var4 = var5.length();
         }

         if (var5.length() > 0) {
            String var12 = var16 ? var5.substring(0, var3) : var5;
            var11 = (int)RemixClientSecurityBootstrap.fontManager.roboto18.drawStringAt(var12, var9, var10 + 1, var2);
         }

         boolean var17 = this.cursorPosition < this.text.length() || this.text.length() >= this.getMaxStringLength();
         int var13 = var11;
         if (!var16) {
            var13 = var3 > 0 ? var9 + this.width : var9;
         } else if (var17) {
            var13 = var11 - 1;
            var11--;
         }

         if (var5.length() > 0 && var16 && var3 < var5.length()) {
            RemixClientSecurityBootstrap.fontManager.roboto18.drawStringAt(var5.substring(var3), var11, var10 + 1, var2);
         }

         if (var8) {
            if (var17) {
               Gui.drawRect(var13, var10 - 1, var13 + 1, var10 + 1 + RemixClientSecurityBootstrap.fontManager.roboto18.measureStringWidth("A"), -3092272);
            } else {
               RemixClientSecurityBootstrap.fontManager.roboto18.drawStringAt("_", var13, var10 + 1, var2);
            }
         }

         if (var4 != var3) {
            float var14 = var9 + RemixClientSecurityBootstrap.fontManager.roboto18.getTextWidth(var5.substring(0, var4));
            this.drawCursorVertical(
               var13, var10 - 1, (int)var14 - 1, var10 + 1 + (int)RemixClientSecurityBootstrap.fontManager.roboto18.measureStringWidth("A")
            );
         }
      }
   }
}
