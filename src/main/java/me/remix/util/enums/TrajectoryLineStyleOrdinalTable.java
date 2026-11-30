package me.remix.util.enums;

public class TrajectoryLineStyleOrdinalTable {
   public static final int[] STYLE_ORDINALS = new int[TrajectoryLineStyle.values().length];

   static {
      try {
         STYLE_ORDINALS[TrajectoryLineStyle.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         STYLE_ORDINALS[TrajectoryLineStyle.ENUM_LOOKUP.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
