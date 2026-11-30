package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum CriticalsMode implements StringSupplier {
   NORMAL("Normal"),
   AAC("AAC"),
   FLAG("Flag");

   private static final CriticalsMode[] VALUES = new CriticalsMode[]{NORMAL, AAC, FLAG};
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   CriticalsMode(String string3) {
      this.displayName = string3;
   }
}
