package me.remix.ui.hud.button;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.setting.Setting;
import me.remix.setting.SettingTypeSwitchTable;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.ModeSettingHudButton;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.ui.hud.element.ArrayListHudElement;
import me.remix.util.enums.HudStyle;

public class HudSettingButton extends AbstractHudButton {
   private static int[] settingTypeOrdinals;
   private AbstractHudButton settingValueButton;

   @Override
   public int getTextColor() {
      return this.settingValueButton.getTextColor();
   }

   @Override
   public String getLabel() {
      return this.settingValueButton.getLabel();
   }

   public static void setSettingTypeOrdinals(int[] arr) {
      settingTypeOrdinals = arr;
   }

   public void createValueButton() {
      getSettingTypeOrdinals();
      Setting var2 = (Setting)this.value;
      switch (SettingTypeSwitchTable.SETTING_TYPE_TABLE[var2.getSettingType().ordinal()]) {
         case 1:
            this.settingValueButton = new HudBooleanSettingButton(
               this.themeSetting, this.fontRenderer, this.x, this.y, this.width, this.height, var2, this.elementType
            );
            break;
         case 2:
            this.settingValueButton = new HudNumberSettingButton(
               this.themeSetting, this.fontRenderer, this.x, this.y, this.width, this.height, var2, this.elementType
            );
            break;
         case 3:
            this.settingValueButton = new ModeSettingHudButton(
               this.themeSetting, this.fontRenderer, this.x, this.y, this.width, this.height, var2, this.elementType
            );
      }
   }

   public static int[] getSettingTypeOrdinals() {
      return settingTypeOrdinals;
   }

   public HudSettingButton(Setting<HudStyle> aA1, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, Setting aA7, int integer) {
      super(aA1, da, float3, float4, float5, float6, aA7, integer);
      this.createValueButton();
   }

   @Override
   public void handleElementAction(int integer) {
      if (integer == 203) {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ArrayListHudElement var3 = RemixClientBootstrap.moduleManager.hud.arrayListElement;
         var3.moduleCategoryButtons.remove(var3.moduleCategoryButtons.size() - 1);
      } else {
         this.settingValueButton.handleElementAction(integer);
      }

      this.hovered = this.settingValueButton.hovered;
   }
}
