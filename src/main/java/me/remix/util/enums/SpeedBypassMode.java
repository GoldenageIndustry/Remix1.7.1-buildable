package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum SpeedBypassMode implements StringSupplier {
   GUARDIAN("AAC"),
   OLDPORT("Bhop"),
   AAC("LowHop"),
   ONGROUND("OldHop"),
   BHOP("OldPort"),
   VANILLA("OnGround"),
   HYPIXEL("Hypixel"),
   VANILLAHOP("Mineplex"),
   LOWHOP("Guardian"),
   OLDHOP("Vanilla"),
   MINEPLEX("VanillaHop");

   private static final SpeedBypassMode[] DISPLAY_ORDER = new SpeedBypassMode[]{
      GUARDIAN, OLDPORT, AAC, ONGROUND, BHOP, VANILLA, HYPIXEL, VANILLAHOP, LOWHOP, OLDHOP, MINEPLEX
   };
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   SpeedBypassMode(String string3) {
      this.displayName = string3;
   }
}
