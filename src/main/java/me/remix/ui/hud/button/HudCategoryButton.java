package me.remix.ui.hud.button;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ConfigElementType;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ModuleManager;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.HudElementList;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.ui.hud.element.ArrayListHudElement;
import me.remix.util.RenderUtils;
import me.remix.util.enums.HudStyle;
import net.minecraft.util.ResourceLocation;

public class HudCategoryButton extends AbstractHudButton<ClientModuleCategory> {
   public HudCategoryButton(
      Setting<HudStyle> aA, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, ClientModuleCategory eM, int integer
   ) {
      super(aA, da, float3, float4, float5, float6, eM, integer);
   }

   @Override
   public String getLabel() {
      ClientModuleCategory var1 = this.value;
      return var1.getDisplayName();
   }

   @Override
   public void renderLabel() {
      super.renderLabel();
      if (this.themeSetting.getModeValue() == HudStyle.REMIX) {
         ClientModuleCategory var1 = this.value;
         RenderUtils.drawTexturedQuad(
            new ResourceLocation("remix/gui/hud/" + var1.getDisplayName() + ".png"),
            this.x + this.width - 8.5F,
            this.y + this.height / 2.0F + 0.5F,
            20.0F,
            20.0F,
            new int[]{0, 0, 0, 255}
         );
         RenderUtils.drawTexturedQuad(
            new ResourceLocation("remix/gui/hud/" + var1.getDisplayName() + ".png"),
            this.x + this.width - 9.0F,
            this.y + this.height / 2.0F,
            20.0F,
            20.0F,
            new int[]{255, 255, 255, 255}
         );
      }
   }

   @Override
   public void handleElementAction(int integer) {
      if (integer == 205) {
         ClientModuleCategory var2 = this.value;
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         ArrayListHudElement var3 = RemixClientBootstrap.moduleManager.hud.arrayListElement;
         var3.moduleCategoryButtons
            .add(
               new HudElementList(
                  this.themeSetting,
                  this.fontRenderer,
                  this.x + this.width + 2.0F,
                  this.y,
                  this.width + 2.0F,
                  this.height,
                  ModuleManager.getModulesByCategory(var2),
                  ConfigElementType.enumSelf2
               )
            );
      }
   }

   @Override
   public int getTextColor() {
      return -1;
   }
}
