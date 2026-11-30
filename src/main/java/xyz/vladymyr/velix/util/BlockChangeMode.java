package xyz.vladymyr.velix.util;

public enum BlockChangeMode {
   EDIT,
   PACKET,
   BOTH;

   private static final BlockChangeMode[] VALUES = new BlockChangeMode[]{EDIT, PACKET, BOTH};
}
