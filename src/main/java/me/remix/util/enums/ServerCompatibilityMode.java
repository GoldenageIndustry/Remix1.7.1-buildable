package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ServerCompatibilityMode implements StringSupplier {
   VANILLA("NCP"),
   OLD("Hypixel"),
   MMC("Old"),
   LEGIT("Legit"),
   NCP("MMC"),
   HYPIXEL("Vanilla"),
   FAKE("Fake");

   private final String displayName;
   private static final ServerCompatibilityMode[] ENUM_VALUES = new ServerCompatibilityMode[]{VANILLA, OLD, MMC, LEGIT, NCP, HYPIXEL, FAKE};

   ServerCompatibilityMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
