package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ContainerInteractMode implements StringSupplier {
   VANILLA("Vanilla"),
   OPENINV("OpenInventory");

   private static final ContainerInteractMode[] VALUES = new ContainerInteractMode[]{VANILLA, OPENINV};
   private final String displayName;

   ContainerInteractMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
