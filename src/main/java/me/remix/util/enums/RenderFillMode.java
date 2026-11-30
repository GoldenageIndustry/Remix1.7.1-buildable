package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum RenderFillMode implements StringSupplier {
   SOLID("Solid"),
   LINES("Lines");

   private static final RenderFillMode[] VALUES = new RenderFillMode[]{SOLID, LINES};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   RenderFillMode(String string3) {
      this.displayName = string3;
   }
}
