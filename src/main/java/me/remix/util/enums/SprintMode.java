package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum SprintMode implements StringSupplier {
   NCP("Vanilla"),
   MOTION("Motion"),
   VANILLA("NCP");

   private final String displayName;
   private static final SprintMode[] VALUES = new SprintMode[]{NCP, MOTION, VANILLA};

   SprintMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
