package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum TrajectoryShapeMode implements StringSupplier {
   TWO_D("2D"),
   CYLINDER("Cylinder"),
   POLYGON("Polygon");

   private static TrajectoryShapeMode[] VALUES = values();
   private final String displayName;
   private static String deobfuscationKey;

   public static void setDecryptionKey(String string) {
      deobfuscationKey = string;
   }

   public static String getDecryptionKey() {
      return "Xsf2D";
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   TrajectoryShapeMode(String string3) {
      this.displayName = string3;
   }

   static {
      setDecryptionKey("Xsf2D");
   }
}
