package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HudPosition implements StringSupplier {
   bottomRight("TopRight"),
   topLeft("TopLeft"),
   bottomLeft("BottomRight"),
   topRight("BottomLeft");

   private static final HudPosition[] VALUES = new HudPosition[]{bottomRight, topLeft, bottomLeft, topRight};
   private final String displayName;

   HudPosition(String string3) {
      this.displayName = string3;
   }

   public float apply(float float1) {
      return this != bottomRight && this != topLeft ? -float1 : float1;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }
}
