package me.remix.network;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum PacketMode implements StringSupplier {
   PRIORITY("Switch"),
   TICK("Single"),
   SWITCH("Tick"),
   MULTI("Multi"),
   SINGLE("Priority");

   private final String displayName;
   private static final PacketMode[] ENUM_VALUES = new PacketMode[]{PRIORITY, TICK, SWITCH, MULTI, SINGLE};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   PacketMode(String string3) {
      this.displayName = string3;
   }
}
