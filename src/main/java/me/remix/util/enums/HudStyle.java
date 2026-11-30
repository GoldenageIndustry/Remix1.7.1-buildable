package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HudStyle implements StringSupplier {
   AMBER("Remix"),
   REMIX("Amber");

   private final String displayName;
   private static final HudStyle[] VALUES = new HudStyle[]{AMBER, REMIX};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public static boolean isAmberTheme() {
      return false;
   }

   HudStyle(String string3) {
      this.displayName = string3;
   }
}
