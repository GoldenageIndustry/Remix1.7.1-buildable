package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum InventoryMoveMode implements StringSupplier {
   edit("Edit"),
   packet("Packet");

   private static final InventoryMoveMode[] VALUES = new InventoryMoveMode[]{edit, packet};
   private final String displayName;

   InventoryMoveMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
