package me.remix.util.block;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum BlockSearchMode implements StringSupplier {
   SCAN("RayTrace"),
   RAYTRACE("Scan");

   private final String displayName;
   private static final BlockSearchMode[] VALUES = new BlockSearchMode[]{SCAN, RAYTRACE};

   BlockSearchMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
