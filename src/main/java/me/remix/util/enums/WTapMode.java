package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum WTapMode implements StringSupplier {
   GENERIC("Generic"),
   W_TAP("W-Tap"),
   FAITHFUL("Faithful");

   private static final WTapMode[] VALUES = new WTapMode[]{GENERIC, W_TAP, FAITHFUL};
   private final String displayName;

   WTapMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
