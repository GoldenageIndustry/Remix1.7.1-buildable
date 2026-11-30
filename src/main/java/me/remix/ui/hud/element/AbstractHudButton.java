package me.remix.ui.hud.element;

import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.enums.HudStyle;

public abstract class AbstractHudButton<T> {
   public float y;
   public T value;
   public float height;
   public Setting<HudStyle> themeSetting;
   public float x;
   public UnicodeFontRenderer fontRenderer;
   public boolean hovered;
   public float width;
   public int elementType;

   public static int getDefaultHeight() {
      return 116;
   }

   public abstract int getTextColor();

   public abstract String getLabel();

   public AbstractHudButton(Setting<HudStyle> aA, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, T object, int integer) {
      getDefaultHeight();
      this.themeSetting = aA;
      this.fontRenderer = da;
      this.x = float3;
      this.y = float4;
      this.width = float5;
      this.height = float6;
      this.value = object;
      this.elementType = integer;
   }

   public abstract void handleElementAction(int var1);

   public void renderLabel() {
      getDefaultHeight();
      this.fontRenderer
         .renderString(this.getLabel(), this.x + 5.0F, this.y + this.height / 2.0F - this.fontRenderer.getFontHeight() / 2.0F + 0.5F, this.getTextColor());
   }
}
