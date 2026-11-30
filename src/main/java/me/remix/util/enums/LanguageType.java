package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum LanguageType implements StringSupplier {
   KOREAN("English"),
   ENGLISH("German"),
   RUSSIAN("French"),
   JAPANESE("Dutch"),
   FRENCH("Spanish"),
   GERMAN("Italian"),
   CHINESE_SIMPLIFIED("Chinese Simplified"),
   CHINESE_TRADITIONAL("Chinese Traditional"),
   ITALIAN("Portuguese"),
   DUTCH("Russian"),
   PIRATE("Korean"),
   PORTUGUESE_BR("Polish"),
   POLISH("Japanese"),
   SPANISH("Pirate");

   private static final LanguageType[] DISPLAY_ORDER = new LanguageType[]{
      KOREAN, ENGLISH, RUSSIAN, JAPANESE, FRENCH, GERMAN, CHINESE_SIMPLIFIED, CHINESE_TRADITIONAL, ITALIAN, DUTCH, PIRATE, PORTUGUESE_BR, POLISH, SPANISH
   };
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   LanguageType(String string3) {
      this.displayName = string3;
   }
}
