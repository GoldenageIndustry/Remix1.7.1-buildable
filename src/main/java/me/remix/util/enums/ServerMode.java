package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ServerMode implements StringSupplier {
   CUBECRAFT3("Hypixel"),
   COLLISION("HypixelCombo"),
   HYPIXELCOMBO("Cubecraft"),
   MCCENTRAL("Cubecraft2"),
   VANILLA("Cubecraft3"),
   CUBECRAFT("MCCentral"),
   CUBECRAFT2("Collision"),
   HYPIXEL("Vanilla");

   private static final ServerMode[] VALUES = new ServerMode[]{CUBECRAFT3, COLLISION, HYPIXELCOMBO, MCCENTRAL, VANILLA, CUBECRAFT, CUBECRAFT2, HYPIXEL};
   private final String displayName;

   ServerMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
