package me.remix.util.enumval;

import me.remix.event.EventPhase;
import me.remix.module.world.HoleFillRotationMode;

public class EnumOrdinalMap {
   public static int[] RANDOM_ROTATE_ORDINALS;
   public static final int[] PRE_POST_ORDINALS = new int[EventPhase.values().length];

   static {
      try {
         PRE_POST_ORDINALS[EventPhase.ENUM_VALUES.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         PRE_POST_ORDINALS[EventPhase.POST.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      RANDOM_ROTATE_ORDINALS = new int[HoleFillRotationMode.values().length];

      try {
         RANDOM_ROTATE_ORDINALS[HoleFillRotationMode.RANDOM.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         RANDOM_ROTATE_ORDINALS[HoleFillRotationMode.ROTATE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
