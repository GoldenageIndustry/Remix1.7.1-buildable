package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum FreecamMode implements StringSupplier {
   INVISIBLE("Invisible"),
   WURST("Wurst");

   private static final FreecamMode[] VALUES = new FreecamMode[]{INVISIBLE, WURST};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   FreecamMode(String string3) {
      this.displayName = string3;
   }
}
