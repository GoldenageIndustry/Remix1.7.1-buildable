package me.remix.module.render;

import me.remix.module.render.enums.HudTheme;
import me.remix.util.enums.HudPosition;

public class HudEnumSwitchTable {
   public static int[] HUD_POSITION_TABLE;
   public static final int[] HUD_STYLE_TABLE = new int[HudTheme.values().length];

   static {
      try {
         HUD_STYLE_TABLE[HudTheme.SIDEBAR.ordinal()] = 1;
      } catch (NoSuchFieldError var10) {
      }

      try {
         HUD_STYLE_TABLE[HudTheme.TRANSPARENT.ordinal()] = 2;
      } catch (NoSuchFieldError var9) {
      }

      try {
         HUD_STYLE_TABLE[HudTheme.DARK.ordinal()] = 3;
      } catch (NoSuchFieldError var8) {
      }

      try {
         HUD_STYLE_TABLE[HudTheme.WHITE.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      try {
         HUD_STYLE_TABLE[HudTheme.FLAT.ordinal()] = 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         HUD_STYLE_TABLE[HudTheme.SIMPLE.ordinal()] = 6;
      } catch (NoSuchFieldError var5) {
      }

      HUD_POSITION_TABLE = new int[HudPosition.values().length];

      try {
         HUD_POSITION_TABLE[HudPosition.bottomRight.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         HUD_POSITION_TABLE[HudPosition.bottomLeft.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         HUD_POSITION_TABLE[HudPosition.topLeft.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         HUD_POSITION_TABLE[HudPosition.topRight.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
