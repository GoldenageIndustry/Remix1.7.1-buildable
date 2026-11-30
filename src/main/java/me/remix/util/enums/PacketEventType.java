package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum PacketEventType implements StringSupplier {
   lastValue("Lag"),
   lag("Command");

   private final String displayName;
   private static final PacketEventType[] ENUM_VALUES = new PacketEventType[]{lastValue, lag};
   private static int eventId;

   PacketEventType(String string3) {
      this.displayName = string3;
   }

   public static void setEventId(int integer) {
      eventId = integer;
   }

   public static int getEventId() {
      return eventId;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public static int getDefaultEventId() {
      return 49;
   }

   static {
      setEventId(0);
   }
}
