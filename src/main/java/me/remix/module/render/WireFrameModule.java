package me.remix.module.render;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;

public final class WireFrameModule extends ToggleableModule {
   public WireFrameModule() {
      super("WireFrame", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.setDisplayName("Wire Frame");
   }
}
