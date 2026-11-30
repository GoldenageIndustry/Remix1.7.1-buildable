package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ClickGuiDisplayMode implements StringSupplier {
   TAB("Tab"),
   PANEL("Panel");

   private static final ClickGuiDisplayMode[] VALUES = new ClickGuiDisplayMode[]{TAB, PANEL};
   private final String displayName;

   ClickGuiDisplayMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
