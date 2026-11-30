package me.remix.ui.clickgui;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.BoundingArea;

public class SettingComponentArea extends BoundingArea {
   public static final UnicodeFontRenderer FONT_RENDERER = RemixClientSecurityBootstrap.fontManager.roboto16Alt;
   public Setting setting;

   public SettingComponentArea(Setting aA, double double2, double double3, double double4, double double5) {
      super(double2, double3, double4, double5);
      this.setting = aA;
   }
}
