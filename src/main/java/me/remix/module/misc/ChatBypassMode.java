package me.remix.module.misc;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ChatBypassMode implements StringSupplier {
   MINEPLEX2("NCP"),
   NCP("NCP2"),
   NCP2("Cubecraft"),
   MINEPLEX("Mineplex"),
   CUBECRAFT("Mineplex2");

   private final String displayName;
   private static final ChatBypassMode[] VALUES = new ChatBypassMode[]{MINEPLEX2, NCP, NCP2, MINEPLEX, CUBECRAFT};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   ChatBypassMode(String string3) {
      this.displayName = string3;
   }
}
