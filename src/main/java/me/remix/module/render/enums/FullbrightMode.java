package me.remix.module.render.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum FullbrightMode implements StringSupplier {
   WORLD("World"),
   NIGHT_VISION("Night Vision");

   private static final FullbrightMode[] VALUES = new FullbrightMode[]{WORLD, NIGHT_VISION};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   FullbrightMode(String string3) {
      this.displayName = string3;
   }
}
