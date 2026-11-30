package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum NotificationDisplayMode implements StringSupplier {
   text("Text"),
   image("Image"),
   none("None");

   private final String displayName;
   private static final NotificationDisplayMode[] VALUES = new NotificationDisplayMode[]{text, image, none};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   NotificationDisplayMode(String string3) {
      this.displayName = string3;
   }
}
