package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class FastPlace extends ToggleableModule {
   private Setting delaySetting = new Setting("Delay", this, 0.0, 0.0, 6.0, 1.0);

   public FastPlace() {
      super("FastPlace", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("Fast Place");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      int var2 = (int)this.delaySetting.getNumberValue();
      if (minecraft.rightClickDelayTimer > var2) {
         minecraft.rightClickDelayTimer = var2;
      }
   }
}
