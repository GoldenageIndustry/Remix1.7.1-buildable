package me.remix.module.render.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HudTheme implements StringSupplier {
   SIDEBAR("Simple"),
   TRANSPARENT("White"),
   DARK("Dark"),
   WHITE("Flat"),
   FLAT("Transparent"),
   SIMPLE("Sidebar");

   private static final HudTheme[] VALUES = new HudTheme[]{SIDEBAR, TRANSPARENT, DARK, WHITE, FLAT, SIMPLE};
   private final String displayName;

   HudTheme(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
