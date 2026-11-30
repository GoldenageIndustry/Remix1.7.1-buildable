package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HudTheme implements StringSupplier {
   COLORFUL("Colorful"),
   SIMPLE("Dark"),
   DARK("Simple");

   private final String displayName;
   private static final HudTheme[] VALUES = new HudTheme[]{COLORFUL, SIMPLE, DARK};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   HudTheme(String string3) {
      this.displayName = string3;
   }
}
