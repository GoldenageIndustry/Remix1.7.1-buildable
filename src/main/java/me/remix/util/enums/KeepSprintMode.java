package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum KeepSprintMode implements StringSupplier {
   FLAG("Vanilla"),
   VANILLA("Flag");

   private final String displayName;
   private static final KeepSprintMode[] VALUES = new KeepSprintMode[]{FLAG, VANILLA};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   KeepSprintMode(String string3) {
      this.displayName = string3;
   }
}
