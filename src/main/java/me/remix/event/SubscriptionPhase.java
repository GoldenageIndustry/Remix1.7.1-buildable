package me.remix.event;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum SubscriptionPhase implements StringSupplier {
   PRE("PRE", EventPhase.ENUM_VALUES),
   POST("POST", EventPhase.POST);

   private static final SubscriptionPhase[] ENUM_VALUES = new SubscriptionPhase[]{PRE, POST};
   private final EventPhase eventPhase;
   private final String displayName;

   public static EventPhase resolveEventPhase(SubscriptionPhase ir) {
      return ir.eventPhase;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   SubscriptionPhase(String string3, EventPhase alX) {
      this.displayName = string3;
      this.eventPhase = alX;
   }

   public EventPhase getEventPhase() {
      return this.eventPhase;
   }
}
