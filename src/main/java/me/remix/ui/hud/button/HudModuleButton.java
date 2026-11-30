package me.remix.ui.hud.button;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ConfigElementType;
import me.remix.module.ClientModule;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.HudElementList;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.ui.hud.element.ArrayListHudElement;
import me.remix.util.enums.HudStyle;

public class HudModuleButton extends AbstractHudButton<ClientModule> {
   @Override
   public String getLabel() {
      ClientModule var1 = this.value;
      return var1.getName();
   }

   @Override
   public void handleElementAction(int integer) {
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      HudSettingButton.getSettingTypeOrdinals();
      ArrayListHudElement var3 = RemixClientBootstrap.moduleManager.hud.arrayListElement;
      ToggleableModule var4 = (ToggleableModule)this.value;
      switch (integer) {
         case 28:
            var4.toggle();
            break;
         case 203:
            var3.moduleCategoryButtons.remove(var3.moduleCategoryButtons.size() - 1);
            break;
         case 205:
            if (!var4.getSettings().isEmpty()) {
               var3.moduleCategoryButtons
                  .add(
                     new HudElementList(
                        this.themeSetting,
                        this.fontRenderer,
                        this.x + this.width + 2.0F,
                        this.y,
                        this.width + 2.0F,
                        this.height,
                        var4.getSettings(),
                        ConfigElementType.enumSelf3
                     )
                  );
            }
      }
   }

   public HudModuleButton(Setting<HudStyle> aA, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, ClientModule y, int integer) {
      super(aA, da, float3, float4, float5, float6, y, integer);
   }

   @Override
   public int getTextColor() {
      ToggleableModule var1 = (ToggleableModule)this.value;
      return var1.isVisible() ? -1 : -1761607681;
   }
}
