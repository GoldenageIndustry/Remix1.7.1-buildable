package me.remix.ui.clickgui;

import me.remix.config.ConfigElementType;
import me.remix.util.enums.HudStyle;

class ClickGuiEnumSwitchTable {
   static int[] CLICKGUI_THEME_TABLE;
   static final int[] CLICKGUI_TARGET_TABLE = new int[ConfigElementType.values().length];

   static {
      try {
         CLICKGUI_TARGET_TABLE[ConfigElementType.enumSelf1.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         CLICKGUI_TARGET_TABLE[ConfigElementType.enumSelf2.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         CLICKGUI_TARGET_TABLE[ConfigElementType.enumSelf3.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      CLICKGUI_THEME_TABLE = new int[HudStyle.values().length];

      try {
         CLICKGUI_THEME_TABLE[HudStyle.AMBER.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         CLICKGUI_THEME_TABLE[HudStyle.REMIX.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
