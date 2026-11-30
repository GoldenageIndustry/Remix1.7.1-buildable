package me.remix.module.misc;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum DisablerMode implements StringSupplier {
   MMC("Lag"),
   TRANSACTION("HypixelFlag"),
   TIMER("Hypixel"),
   ROTATION("Riding"),
   RIDING("Stupid"),
   HYPIXEL_FLAG("Timer"),
   LAG("Transaction"),
   STUPID("Ping"),
   HYPIXEL("MMC"),
   PACKET("Rotation"),
   FLAG("Packet"),
   PING("Flag");

   private static final DisablerMode[] VALUES = new DisablerMode[]{
      MMC, TRANSACTION, TIMER, ROTATION, RIDING, HYPIXEL_FLAG, LAG, STUPID, HYPIXEL, PACKET, FLAG, PING
   };
   private final String displayName;

   DisablerMode(String string3) {
      this.displayName = string3;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
