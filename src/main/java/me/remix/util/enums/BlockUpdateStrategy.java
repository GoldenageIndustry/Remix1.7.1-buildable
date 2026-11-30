package me.remix.util.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum BlockUpdateStrategy implements StringSupplier {
   UPDATE("Disable"),
   DISABLE("Update"),
   STAY("Stay");

   private static final BlockUpdateStrategy[] ENUM_VALUES = new BlockUpdateStrategy[]{UPDATE, DISABLE, STAY};
   private final String displayName;
   private static int[] ordinalTable;

   BlockUpdateStrategy(String string3) {
      this.displayName = string3;
   }

   public static int[] getOrdinalTable() {
      return ordinalTable;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public static void initOrdinalTable(int[] arr) {
      ordinalTable = arr;
   }

   static {
      initOrdinalTable(new int[2]);
   }
}
