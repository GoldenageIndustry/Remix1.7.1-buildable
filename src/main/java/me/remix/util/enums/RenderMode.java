package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum RenderMode implements StringSupplier {
   STAY("Stay"),
   PULSE("Pulse"),
   DAMAGE("Damage");

   private final String displayName;
   private static final RenderMode[] VALUES = new RenderMode[]{STAY, PULSE, DAMAGE};

   RenderMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
