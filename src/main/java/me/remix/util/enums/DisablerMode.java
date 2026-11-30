package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum DisablerMode implements StringSupplier {
   FLY("Payload"),
   NCP("Place"),
   PLACE("Fly"),
   PAYLOAD("Up"),
   UP("Slot"),
   TABCOMPLETE("TabComplete"),
   SLOT("Creative"),
   TEST("Test"),
   CREATIVE("NCP");

   private static final DisablerMode[] VALUES = new DisablerMode[]{FLY, NCP, PLACE, PAYLOAD, UP, TABCOMPLETE, SLOT, TEST, CREATIVE};
   private final String displayName;

   DisablerMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
