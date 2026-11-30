package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum FriendFilterMode implements StringSupplier {
   WHITELIST("Whitelist"),
   ALL("All");

   private final String displayName;
   private static final FriendFilterMode[] ENUM_VALUES = new FriendFilterMode[]{WHITELIST, ALL};

   FriendFilterMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
