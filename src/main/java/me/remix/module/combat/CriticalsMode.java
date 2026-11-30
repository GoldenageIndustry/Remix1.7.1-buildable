package me.remix.module.combat;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum CriticalsMode implements StringSupplier {
   NCP("Vanilla"),
   RANDOMIZED("NCP"),
   HYPIXEL("Randomized"),
   VANILLA("Hypixel");

   private final String displayName;
   private static final CriticalsMode[] VALUES = new CriticalsMode[]{NCP, RANDOMIZED, HYPIXEL, VANILLA};

   CriticalsMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
