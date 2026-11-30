package me.remix.module.movement;

import me.remix.event.EventPhase;
import me.remix.module.combat.CriticalsMode;
import me.remix.util.enums.NoSlowMode;
import me.remix.util.enums.ServerMode;

class MovementEnumLookups {
   static int[] MODE_LOOKUP;
   static int[] SPEED_MODE_LOOKUP;
   static int[] PHASE_LOOKUP;
   static final int[] ANTICHEAT_LOOKUP = new int[CriticalsMode.values().length];

   static {
      try {
         ANTICHEAT_LOOKUP[CriticalsMode.RANDOMIZED.ordinal()] = 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         ANTICHEAT_LOOKUP[CriticalsMode.HYPIXEL.ordinal()] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         ANTICHEAT_LOOKUP[CriticalsMode.VANILLA.ordinal()] = 3;
      } catch (NoSuchFieldError var13) {
      }

      PHASE_LOOKUP = new int[EventPhase.values().length];

      try {
         PHASE_LOOKUP[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var12) {
      }

      try {
         PHASE_LOOKUP[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var11) {
      }

      MODE_LOOKUP = new int[NoSlowMode.values().length];

      try {
         MODE_LOOKUP[NoSlowMode.ncp1.ordinal()] = 1;
      } catch (NoSuchFieldError var10) {
      }

      try {
         MODE_LOOKUP[NoSlowMode.ncp2.ordinal()] = 2;
      } catch (NoSuchFieldError var9) {
      }

      try {
         MODE_LOOKUP[NoSlowMode.ncp3.ordinal()] = 3;
      } catch (NoSuchFieldError var8) {
      }

      SPEED_MODE_LOOKUP = new int[ServerMode.values().length];

      try {
         SPEED_MODE_LOOKUP[ServerMode.CUBECRAFT.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         SPEED_MODE_LOOKUP[ServerMode.HYPIXEL.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         SPEED_MODE_LOOKUP[ServerMode.HYPIXELCOMBO.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         SPEED_MODE_LOOKUP[ServerMode.MCCENTRAL.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         SPEED_MODE_LOOKUP[ServerMode.CUBECRAFT3.ordinal()] = 5;
      } catch (NoSuchFieldError var3) {
      }

      try {
         SPEED_MODE_LOOKUP[ServerMode.CUBECRAFT2.ordinal()] = 6;
      } catch (NoSuchFieldError var2) {
      }

      try {
         SPEED_MODE_LOOKUP[ServerMode.VANILLA.ordinal()] = 7;
      } catch (NoSuchFieldError var1) {
      }
   }
}
