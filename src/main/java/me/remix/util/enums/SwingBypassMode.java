package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum SwingBypassMode implements StringSupplier {
   KILL_AURA("Sneak"),
   HEADLESS("Blink"),
   BLINK("No Swing"),
   SNEAK("Headless"),
   NO_SWING("KillAura");

   private static final SwingBypassMode[] VALUES = new SwingBypassMode[]{KILL_AURA, HEADLESS, BLINK, SNEAK, NO_SWING};
   private final String displayName;

   SwingBypassMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
