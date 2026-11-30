package me.remix.module.movement;

import me.remix.event.EventPhase;
import me.remix.util.enums.ServerCompatibilityMode;

public class ScaffoldEnumLookups {
   public static final int[] PHASE_LOOKUP = new int[EventPhase.values().length];
   public static int[] MODE_LOOKUP;

   static {
      try {
         PHASE_LOOKUP[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         PHASE_LOOKUP[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      MODE_LOOKUP = new int[ServerCompatibilityMode.values().length];

      try {
         MODE_LOOKUP[ServerCompatibilityMode.OLD.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         MODE_LOOKUP[ServerCompatibilityMode.VANILLA.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         MODE_LOOKUP[ServerCompatibilityMode.MMC.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         MODE_LOOKUP[ServerCompatibilityMode.NCP.ordinal()] = 4;
      } catch (NoSuchFieldError var3) {
      }

      try {
         MODE_LOOKUP[ServerCompatibilityMode.LEGIT.ordinal()] = 5;
      } catch (NoSuchFieldError var2) {
      }

      try {
         MODE_LOOKUP[ServerCompatibilityMode.HYPIXEL.ordinal()] = 6;
      } catch (NoSuchFieldError var1) {
      }
   }
}
