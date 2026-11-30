package me.remix.module.movement;

import me.remix.util.enums.ScaffoldBlockChangeMode;

public class ScaffoldModeOrdinalMap {
   public static final int[] ENUM_SCOREBOARD_MODES = new int[ScaffoldBlockChangeMode.values().length];

   static {
      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.PACKET2.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.JUMP.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.HOVER.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.DOWN.ordinal()] = 4;
      } catch (NoSuchFieldError var5) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.EXPERIMENTAL.ordinal()] = 5;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.EDIT.ordinal()] = 6;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.PACKET.ordinal()] = 7;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ENUM_SCOREBOARD_MODES[ScaffoldBlockChangeMode.NOGROUND.ordinal()] = 8;
      } catch (NoSuchFieldError var1) {
      }
   }
}
