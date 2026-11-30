package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ChatBypassMode implements StringSupplier {
   VANILLA("Vanilla"),
   HYPIXEL("NCP"),
   NCP("Hypixel"),
   LEMON("Lemon");

   private static final ChatBypassMode[] DISPLAY_ORDER = new ChatBypassMode[]{VANILLA, HYPIXEL, NCP, LEMON};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   ChatBypassMode(String string3) {
      this.displayName = string3;
   }
}
