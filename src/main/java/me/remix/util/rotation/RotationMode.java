package me.remix.util.rotation;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum RotationMode implements StringSupplier {
   LOCK_VIEW("Lock view"),
   SILENT("Silent"),
   NO_ROTATE("Disabled");

   private final String displayName;
   private static final RotationMode[] ENUM_VALUES = new RotationMode[]{LOCK_VIEW, SILENT, NO_ROTATE};

   RotationMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
