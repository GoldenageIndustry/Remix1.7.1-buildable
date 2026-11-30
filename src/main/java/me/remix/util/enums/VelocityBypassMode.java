package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum VelocityBypassMode implements StringSupplier {
   NCP("NCP"),
   VANILLA("Vanilla"),
   FLAG("Flag");

   private static final VelocityBypassMode[] VALUES = new VelocityBypassMode[]{NCP, VANILLA, FLAG};
   private final String displayName;

   VelocityBypassMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
