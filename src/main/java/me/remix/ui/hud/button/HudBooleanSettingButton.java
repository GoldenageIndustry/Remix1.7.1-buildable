package me.remix.ui.hud.button;

import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.util.enums.HudStyle;

public class HudBooleanSettingButton extends AbstractHudButton<Setting> {
   @Override
   public int getTextColor() {
      return this.value.getBooleanValue() ? -1 : -1761607681;
   }

   public HudBooleanSettingButton(
      Setting<HudStyle> aA1, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, Setting aA7, int integer
   ) {
      super(aA1, da, float3, float4, float5, float6, aA7, integer);
   }

   @Override
   public void handleElementAction(int integer) {
      Setting var2 = this.value;
      switch (integer) {
         case 28:
            var2.setDebugFlag(!var2.getBooleanValue());
      }
   }

   @Override
   public String getLabel() {
      String var2 = this.value.getBooleanValue() ? "On" : "Off";
      return this.value.getName() + ": " + var2;
   }
}
