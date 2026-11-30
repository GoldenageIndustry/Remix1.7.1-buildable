package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum BlockUpdateMode implements StringSupplier {
   CUSTOM("Custom"),
   REAL("Real");

   private static final BlockUpdateMode[] ENUM_VALUES = new BlockUpdateMode[]{CUSTOM, REAL};
   private final String displayName;

   BlockUpdateMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
