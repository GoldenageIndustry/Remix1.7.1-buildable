package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum TargetSortMode implements StringSupplier {
   HYPIXEL("Hypixel"),
   TABLIST("HypixelCN"),
   ADVANCED("Mineplex"),
   HYPIXELCN("Advanced"),
   DISTANCE("Distance"),
   UUID("UUID"),
   MINEPLEX("TabList");

   private final String displayName;
   private static final TargetSortMode[] VALUES = new TargetSortMode[]{HYPIXEL, TABLIST, ADVANCED, HYPIXELCN, DISTANCE, UUID, MINEPLEX};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   TargetSortMode(String string3) {
      this.displayName = string3;
   }
}
