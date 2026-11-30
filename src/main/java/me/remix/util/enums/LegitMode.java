package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum LegitMode implements StringSupplier {
   LEGIT("NCP"),
   NCP("Legit");

   private final String displayName;
   private static final LegitMode[] VALUES = new LegitMode[]{LEGIT, NCP};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   LegitMode(String string3) {
      this.displayName = string3;
   }
}
