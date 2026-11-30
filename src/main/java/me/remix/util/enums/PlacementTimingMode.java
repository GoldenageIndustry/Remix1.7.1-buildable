package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum PlacementTimingMode implements StringSupplier {
   CUSTOM("Custom"),
   AFTER("After");

   private static final PlacementTimingMode[] VALUES = new PlacementTimingMode[]{CUSTOM, AFTER};
   private final String displayName;

   PlacementTimingMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
