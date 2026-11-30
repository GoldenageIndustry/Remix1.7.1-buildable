package me.remix.config;

import me.remix.util.enums.BlockUpdateStrategy;

public class EnumConfigModeLookup {
   public static final int[] CONFIG_MODE_LOOKUP = new int[BlockUpdateStrategy.values().length];

   static {
      try {
         CONFIG_MODE_LOOKUP[BlockUpdateStrategy.UPDATE.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         CONFIG_MODE_LOOKUP[BlockUpdateStrategy.DISABLE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
