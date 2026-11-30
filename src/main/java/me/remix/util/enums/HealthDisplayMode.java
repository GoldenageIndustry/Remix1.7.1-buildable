package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HealthDisplayMode implements StringSupplier {
   PERCENTAGE("Numeric"),
   HEALTH_BAR("Percentage"),
   NUMERIC("HealthBar");

   private static final HealthDisplayMode[] VALUES = new HealthDisplayMode[]{PERCENTAGE, HEALTH_BAR, NUMERIC};
   private final String displayName;

   HealthDisplayMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
