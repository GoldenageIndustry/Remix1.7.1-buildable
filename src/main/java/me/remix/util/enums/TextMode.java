package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum TextMode implements StringSupplier {
   NUMBERS("InvisChar"),
   INVISCHAR("Numbers");

   private static final TextMode[] VALUES = new TextMode[]{NUMBERS, INVISCHAR};
   private final String displayName;

   TextMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
