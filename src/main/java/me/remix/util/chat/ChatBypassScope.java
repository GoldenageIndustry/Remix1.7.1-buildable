package me.remix.util.chat;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ChatBypassScope implements StringSupplier {
   CLIENT("Client"),
   TEAM("Team");

   private static final ChatBypassScope[] VALUES = new ChatBypassScope[]{CLIENT, TEAM};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   ChatBypassScope(String string3) {
      this.displayName = string3;
   }
}
