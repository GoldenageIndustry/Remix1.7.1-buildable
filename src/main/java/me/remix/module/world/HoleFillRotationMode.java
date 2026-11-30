package me.remix.module.world;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HoleFillRotationMode implements StringSupplier {
   RANDOM("Random"),
   ROTATE("Rotate");

   private final String displayName;
   private static final HoleFillRotationMode[] VALUES = new HoleFillRotationMode[]{RANDOM, ROTATE};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   HoleFillRotationMode(String string3) {
      this.displayName = string3;
   }
}
