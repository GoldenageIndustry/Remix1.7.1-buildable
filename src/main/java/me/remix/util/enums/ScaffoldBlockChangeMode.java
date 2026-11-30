package me.remix.util.enums;

import xyz.vladymyr.velix.util.BlockChangeMode;
import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ScaffoldBlockChangeMode implements StringSupplier {
   PACKET2("Packet", BlockChangeMode.EDIT),
   JUMP("Packet2", BlockChangeMode.EDIT),
   HOVER("Hypixel", BlockChangeMode.EDIT),
   DOWN("Down", BlockChangeMode.EDIT),
   EXPERIMENTAL("Experimental", BlockChangeMode.BOTH),
   PACKET("Hover", BlockChangeMode.PACKET),
   NOGROUND("NoGround", BlockChangeMode.PACKET),
   EDIT("Edit", BlockChangeMode.PACKET),
   HYPIXEL("Jump", BlockChangeMode.PACKET);

   private static final ScaffoldBlockChangeMode[] VALUES = new ScaffoldBlockChangeMode[]{
      PACKET2, JUMP, HOVER, DOWN, EXPERIMENTAL, PACKET, NOGROUND, EDIT, HYPIXEL
   };
   private final BlockChangeMode blockChangeMode;
   private final String displayName;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public static BlockChangeMode getBlockChangeMode(ScaffoldBlockChangeMode iz) {
      return iz.blockChangeMode;
   }

   ScaffoldBlockChangeMode(String string3, BlockChangeMode iA) {
      this.displayName = string3;
      this.blockChangeMode = iA;
   }
}
