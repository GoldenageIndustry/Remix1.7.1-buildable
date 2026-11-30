package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum VerticalMovementMode implements StringSupplier {
   JUMP("Down"),
   DOWN("Jump");

   private static final VerticalMovementMode[] VALUES = new VerticalMovementMode[]{JUMP, DOWN};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   VerticalMovementMode(String string3) {
      this.displayName = string3;
   }
}
