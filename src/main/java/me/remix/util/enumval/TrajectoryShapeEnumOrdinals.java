package me.remix.util.enumval;

import me.remix.util.enums.TrajectoryShapeMode;

public class TrajectoryShapeEnumOrdinals {
   public static final int[] ESP_SHAPE_ORDINALS = new int[TrajectoryShapeMode.values().length];

   static {
      try {
         ESP_SHAPE_ORDINALS[TrajectoryShapeMode.TWO_D.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ESP_SHAPE_ORDINALS[TrajectoryShapeMode.CYLINDER.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
