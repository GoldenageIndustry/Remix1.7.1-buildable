package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ServerType implements StringSupplier {
   HYPIXEL("Hypixel"),
   CUBECRAFT("Cubecraft"),
   MCC("MCC");

   private static final ServerType[] VALUES = new ServerType[]{HYPIXEL, CUBECRAFT, MCC};
   private final String displayName;

   ServerType(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
