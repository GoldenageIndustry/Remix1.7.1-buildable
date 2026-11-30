package me.remix.util;

import me.remix.util.render.RenderPriority;

public class PriorityOrdinalMap {
   public static final int[] ORDINAL_LOOKUP = new int[RenderPriority.values().length];

   static {
      try {
         ORDINAL_LOOKUP[RenderPriority.HIGH.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[RenderPriority.NORMAL.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[RenderPriority.LOW.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
