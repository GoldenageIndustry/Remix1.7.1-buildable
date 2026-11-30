package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum VelocityMode implements StringSupplier {
   FAITHFUL("NCP"),
   NCP("Faithful");

   private static final VelocityMode[] DISPLAY_ORDER = new VelocityMode[]{FAITHFUL, NCP};
   private final String displayName;

   VelocityMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
