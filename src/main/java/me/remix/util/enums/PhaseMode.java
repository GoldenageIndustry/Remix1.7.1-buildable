package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum PhaseMode implements StringSupplier {
   PACKET("Keybind"),
   SOLID("Packet"),
   KEYBIND("Solid");

   private final String displayName;
   private static final PhaseMode[] VALUES = new PhaseMode[]{PACKET, SOLID, KEYBIND};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   PhaseMode(String string3) {
      this.displayName = string3;
   }
}
