package me.remix.event.impl;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum PacketEventTargetType implements StringSupplier {
   LOADED_ENTITY("LoadedEntity"),
   TAB_LIST("TabComplete"),
   TABCOMPLETE("TabList");

   private static final PacketEventTargetType[] VALUES = new PacketEventTargetType[]{LOADED_ENTITY, TAB_LIST, TABCOMPLETE};
   private final String displayName;

   PacketEventTargetType(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
