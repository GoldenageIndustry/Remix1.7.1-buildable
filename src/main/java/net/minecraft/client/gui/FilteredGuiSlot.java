package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;

public class FilteredGuiSlot extends GuiSlot {
   private static String filterText;

   public FilteredGuiSlot(Minecraft mT, int integer2, int integer3, int integer4, int integer5, int integer6) {
      super(mT, integer2, integer3, integer4, integer5, integer6);
   }

   @Override
   protected void elementClicked(int integer1, boolean boolean2, int integer3, int integer4) {
   }

   @Override
   public int getSize() {
      return 0;
   }

   public static String getFilterText() {
      return filterText;
   }

   public static void setFilterText(String string) {
      filterText = string;
   }

   @Override
   protected void drawSlot(int integer1, int integer2, int integer3, int integer4, int integer5, int integer6) {
   }

   @Override
   public boolean isSelected(int integer) {
      return false;
   }

   @Override
   protected void drawBackground() {
   }
}
