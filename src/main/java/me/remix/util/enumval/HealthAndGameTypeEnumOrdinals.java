package me.remix.util.enumval;

import me.remix.util.enums.HealthDisplayMode;
import net.minecraft.world.WorldSettings.GameType;

public class HealthAndGameTypeEnumOrdinals {
   public static int[] GAME_TYPE_ORDINALS;
   public static final int[] HUD_FORMAT_ORDINALS = new int[HealthDisplayMode.values().length];

   static {
      try {
         HUD_FORMAT_ORDINALS[HealthDisplayMode.PERCENTAGE.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         HUD_FORMAT_ORDINALS[HealthDisplayMode.HEALTH_BAR.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      GAME_TYPE_ORDINALS = new int[GameType.values().length];

      try {
         GAME_TYPE_ORDINALS[GameType.SURVIVAL.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         GAME_TYPE_ORDINALS[GameType.CREATIVE.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         GAME_TYPE_ORDINALS[GameType.ADVENTURE.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         GAME_TYPE_ORDINALS[GameType.SPECTATOR.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
