package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum NoSlowProfile implements StringSupplier {
   EDIT("Edit"),
   PACKET("Hypixel"),
   HYPIXEL("Packet");

   private static final NoSlowProfile[] DISPLAY_ORDER = new NoSlowProfile[]{EDIT, PACKET, HYPIXEL};
   private final String displayName;

   NoSlowProfile(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
