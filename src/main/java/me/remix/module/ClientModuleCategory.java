package me.remix.module;

import java.awt.Color;

public enum ClientModuleCategory {
   WORLD(-1, ""),
   COMBAT(new Color(248, 83, 111).getRGB(), "Combat"),
   MOVEMENT(new Color(72, 230, 167).getRGB(), "Exploits"),
   HIDDEN(new Color(90, 205, 209).getRGB(), "Move"),
   EXPLOIT(new Color(241, 196, 15).getRGB(), "Player"),
   PLAYER(new Color(247, 154, 62).getRGB(), "World"),
   RENDER(new Color(155, 93, 236).getRGB(), "Render");

   private int color;
   private String displayName;
   private static final ClientModuleCategory[] VALUES = new ClientModuleCategory[]{WORLD, COMBAT, MOVEMENT, HIDDEN, EXPLOIT, PLAYER, RENDER};

   public int getColor() {
      return this.color;
   }

   public void setDisplayName(String string) {
      this.displayName = string;
   }

   public void setColor(int integer) {
      this.color = integer;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   ClientModuleCategory(int integer3, String string4) {
      this.color = integer3;
      this.displayName = string4;
   }
}
