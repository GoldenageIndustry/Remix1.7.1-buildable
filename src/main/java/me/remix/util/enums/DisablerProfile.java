package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum DisablerProfile implements StringSupplier {
   exhibition("1.7"),
   slide("Slide"),
   juri("Exhibition"),
   oneDotSeven("Madoory"),
   madoory("Juri"),
   none("None");

   private static final DisablerProfile[] VALUES = new DisablerProfile[]{exhibition, slide, juri, oneDotSeven, madoory, none};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   DisablerProfile(String string3) {
      this.displayName = string3;
   }
}
