package me.remix.ui.clickgui;

import me.remix.module.ClientModuleCategory;

public final class CategoryPanelState {
   private final ClientModuleCategory category;
   private int scrollOffset = 0;
   private boolean visible = true;

   public CategoryPanelState setVisible(boolean boolean1) {
      this.visible = boolean1;
      return this;
   }

   public CategoryPanelState withScrollOffset(int integer) {
      this.scrollOffset = integer;
      return this;
   }

   public int getScrollOffset() {
      return this.scrollOffset;
   }

   public boolean isVisible() {
      return this.visible;
   }

   public CategoryPanelState(ClientModuleCategory eM) {
      this.category = eM;
   }

   public static final CategoryPanelState create(ClientModuleCategory eM) {
      return new CategoryPanelState(eM);
   }

   public ClientModuleCategory getCategory() {
      return this.category;
   }
}
