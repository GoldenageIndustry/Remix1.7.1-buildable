package me.remix.module.render;

import xyz.vladymyr.velix.util.function.StringSupplier;

enum HudDisplayStyle implements StringSupplier {
   NUMERIC("Numeric"),
   ICON("Icon");

   private final String displayName;
   private static final HudDisplayStyle[] VALUES = new HudDisplayStyle[]{NUMERIC, ICON};

   HudDisplayStyle(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
