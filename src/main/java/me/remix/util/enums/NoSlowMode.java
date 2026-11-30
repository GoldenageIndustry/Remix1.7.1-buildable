package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum NoSlowMode implements StringSupplier {
   ncp1("NCP1"),
   ncp2("NCP2"),
   ncp3("NCP3");

   private final String displayName;
   private static final NoSlowMode[] VALUES = new NoSlowMode[]{ncp1, ncp2, ncp3};

   NoSlowMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
