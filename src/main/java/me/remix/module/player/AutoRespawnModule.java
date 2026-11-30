package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.client.gui.GuiGameOver;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AutoRespawnModule extends ToggleableModule {
   public AutoRespawnModule() {
      super("AutoRespawn", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("Auto Respawn");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onClientTick(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.currentScreen instanceof GuiGameOver) {
         minecraft.displayGuiScreen(null);
         minecraft.thePlayer.respawnPlayer();
      }
   }
}
