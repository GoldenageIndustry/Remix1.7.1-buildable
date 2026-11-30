package me.remix.util;

import me.remix.event.impl.PacketEventTargetType;
import me.remix.util.enums.TextMode;

public class EnumTypeLookup {
   public static final int[] CHAT_TYPE_LOOKUP = new int[TextMode.values().length];
   public static int[] ENTITY_TYPE_LOOKUP;

   static {
      try {
         CHAT_TYPE_LOOKUP[TextMode.INVISCHAR.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         CHAT_TYPE_LOOKUP[TextMode.NUMBERS.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      ENTITY_TYPE_LOOKUP = new int[PacketEventTargetType.values().length];

      try {
         ENTITY_TYPE_LOOKUP[PacketEventTargetType.LOADED_ENTITY.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ENTITY_TYPE_LOOKUP[PacketEventTargetType.TAB_LIST.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ENTITY_TYPE_LOOKUP[PacketEventTargetType.TABCOMPLETE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
