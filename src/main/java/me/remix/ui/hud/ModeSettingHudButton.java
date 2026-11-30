package me.remix.ui.hud;

import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.util.enums.HudStyle;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.function.StringSupplier;

public class ModeSettingHudButton extends AbstractHudButton<Setting> {
   private static Entity[] modeConstants;

   public static Entity[] getModeConstants() {
      return modeConstants;
   }

   public static void setModeConstants(Entity[] arr) {
      modeConstants = arr;
   }

   public ModeSettingHudButton(Setting<HudStyle> aA1, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, Setting aA7, int integer) {
      super(aA1, da, float3, float4, float5, float6, aA7, integer);
   }

   @Override
   public String getLabel() {
      getModeConstants();
      Setting var2 = this.value;
      return this.value.getName() + ": " + ((StringSupplier)this.value.getModeValue()).getDisplayName();
   }

   @Override
   public void handleElementAction(int integer) {
      Setting var3 = this.value;
      getModeConstants();
      int var4 = var3.getSelectedModeIndex();
      switch (integer) {
         case 28:
            this.hovered = !this.hovered;
            break;
         case 200:
            if (--var4 < 0) {
               var4 = var3.getModeConstants().length - 1;
            }

            var3.setValue(var3.getModeConstants()[var4]);
            break;
         case 208:
            if (++var4 > var3.getModeConstants().length - 1) {
               var4 = 0;
            }

            var3.setValue(var3.getModeConstants()[var4]);
      }
   }

   @Override
   public int getTextColor() {
      return this.hovered ? -1 : -1761607681;
   }
}
