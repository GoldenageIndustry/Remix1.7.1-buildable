package me.remix.util.enums;

import me.remix.event.EventPhase;
import xyz.vladymyr.velix.util.function.StringSupplier;

enum EventPhaseDisplayMode implements StringSupplier {
   PRE("PRE", EventPhase.ENUM_VALUES),
   POST("POST", EventPhase.POST);

   private final String displayName;
   private static final EventPhaseDisplayMode[] VALUES = new EventPhaseDisplayMode[]{PRE, POST};
   private final EventPhase eventPhase;

   EventPhaseDisplayMode(String string3, EventPhase alX) {
      this.displayName = string3;
      this.eventPhase = alX;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
