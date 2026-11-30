package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum TrajectoryLineStyle implements StringSupplier {
   ENUM_VALUES("Lines"),
   ENUM_LOOKUP("Dots");

   private final String displayName;
   private static final TrajectoryLineStyle[] VALUES = new TrajectoryLineStyle[]{ENUM_VALUES, ENUM_LOOKUP};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   TrajectoryLineStyle(String string3) {
      this.displayName = string3;
   }
}
