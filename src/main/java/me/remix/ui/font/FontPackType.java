package me.remix.ui.font;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum FontPackType implements StringSupplier {
   NORMAL("Normal"),
   FAITHFUL("Faithful");

   private final String displayName;
   private static final FontPackType[] VALUES = new FontPackType[]{NORMAL, FAITHFUL};

   FontPackType(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
