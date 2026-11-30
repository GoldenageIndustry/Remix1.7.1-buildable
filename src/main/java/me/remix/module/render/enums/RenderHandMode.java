package me.remix.module.render.enums;

import xyz.vladymyr.velix.util.function.StringSupplier;

public enum RenderHandMode implements StringSupplier {
   BREAK("Break"),
   USE("Use");

   private final String displayName;
   private static final RenderHandMode[] VALUES = new RenderHandMode[]{BREAK, USE};

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   RenderHandMode(String string3) {
      this.displayName = string3;
   }
}
