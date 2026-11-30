package me.remix.module.combat;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;

public final class Reach extends ToggleableModule {
   public final Setting reachSetting = new Setting("Reach", this, 5.0, 3.0, 6.0, 0.05);

   public Reach() {
      super("ExtendedReach", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.setDisplayName("Extended Reach");
   }
}
