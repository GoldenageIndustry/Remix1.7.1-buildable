package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum AnticheatMode implements StringSupplier {
   VANILLA("Vanilla"),
   NCP("NCP");

   private static final AnticheatMode[] VALUES = new AnticheatMode[]{VANILLA, NCP};
   private final String displayName;

   AnticheatMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
