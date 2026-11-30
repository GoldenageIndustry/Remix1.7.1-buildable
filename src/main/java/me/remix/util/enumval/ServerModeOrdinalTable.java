package me.remix.util.enumval;

import me.remix.util.enums.ChatBypassMode;

public class ServerModeOrdinalTable {
   public static final int[] ORDINAL_LOOKUP = new int[ChatBypassMode.values().length];

   static {
      try {
         ORDINAL_LOOKUP[ChatBypassMode.NCP.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[ChatBypassMode.HYPIXEL.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[ChatBypassMode.LEMON.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
