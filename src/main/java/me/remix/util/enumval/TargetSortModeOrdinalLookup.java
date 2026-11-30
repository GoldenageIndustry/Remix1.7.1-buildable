package me.remix.util.enumval;

import me.remix.util.enums.TargetSortMode;

public class TargetSortModeOrdinalLookup {
   public static final int[] ORDINAL_LOOKUP = new int[TargetSortMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[TargetSortMode.UUID.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         ORDINAL_LOOKUP[TargetSortMode.DISTANCE.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         ORDINAL_LOOKUP[TargetSortMode.HYPIXEL.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         ORDINAL_LOOKUP[TargetSortMode.TABLIST.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ORDINAL_LOOKUP[TargetSortMode.MINEPLEX.ordinal()] = 5;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[TargetSortMode.ADVANCED.ordinal()] = 6;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[TargetSortMode.HYPIXELCN.ordinal()] = 7;
      } catch (NoSuchFieldError var1) {
      }
   }
}
