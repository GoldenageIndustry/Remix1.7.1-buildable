package me.remix.ui.hud.button;

import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.ModeSettingHudButton;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.util.MathUtils;
import me.remix.util.enums.HudStyle;

public class HudNumberSettingButton extends AbstractHudButton<Setting> {
   @Override
   public String getLabel() {
      Setting var1 = this.value;
      return var1.getName() + ": " + MathUtils.formatDouble(var1.getNumberValue());
   }

   @Override
   public void handleElementAction(int integer) {
      ModeSettingHudButton.getModeConstants();
      Setting var3 = this.value;
      switch (integer) {
         case 28:
            this.hovered = !this.hovered;
            break;
         case 200:
            if (var3.getNumberValue() + var3.getMinValue() <= var3.getMinimum()) {
               var3.setNumberValue(MathUtils.round(var3.getNumberValue() + var3.getMinValue(), 3));
            }
            break;
         case 208:
            if (var3.getNumberValue() - var3.getMinValue() >= var3.getMaxValue()) {
               var3.setNumberValue(MathUtils.round(var3.getNumberValue() - var3.getMinValue(), 3));
            }
      }
   }

   public HudNumberSettingButton(
      Setting<HudStyle> aA1, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, Setting aA7, int integer
   ) {
      super(aA1, da, float3, float4, float5, float6, aA7, integer);
   }

   @Override
   public int getTextColor() {
      return this.hovered ? -1 : -1761607681;
   }
}
