package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum SpeedMode implements StringSupplier {
   dolphin("Normal"),
   normal("NCP"),
   ncp("Dolphin");

   private static final SpeedMode[] VALUES = new SpeedMode[]{dolphin, normal, ncp};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   SpeedMode(String string3) {
      this.displayName = string3;
   }
}
