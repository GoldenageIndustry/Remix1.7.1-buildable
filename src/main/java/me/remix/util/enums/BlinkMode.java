package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum BlinkMode implements StringSupplier {
   LASTPOS("LastPos"),
   FLAG("Flag");

   private final String displayName;
   private static final BlinkMode[] VALUES = new BlinkMode[]{LASTPOS, FLAG};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   BlinkMode(String string3) {
      this.displayName = string3;
   }
}
