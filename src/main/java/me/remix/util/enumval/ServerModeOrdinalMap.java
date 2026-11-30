package me.remix.util.enumval;

import me.remix.util.enums.ServerType;

public class ServerModeOrdinalMap {
   public static final int[] ORDINALS = new int[ServerType.values().length];

   static {
      try {
         ORDINALS[ServerType.MCC.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINALS[ServerType.CUBECRAFT.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
