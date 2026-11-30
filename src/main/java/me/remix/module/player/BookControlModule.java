package me.remix.module.player;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;

public final class BookControlModule extends ToggleableModule {
   public static String HEWOO_CLICK_TEXT = "Hewwo, Click me!";
   public static String CLICK_ME_TEXT = "Click Me!";
   public static String SUICIDE_COMMAND = "/suicide";

   public BookControlModule() {
      super("BookControl", new CategoryPanelState(ClientModuleCategory.MOVEMENT).setVisible(false));
      this.setDisplayName("Book Control");
   }
}
