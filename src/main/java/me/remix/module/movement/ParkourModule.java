package me.remix.module.movement;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class ParkourModule extends ToggleableModule {
   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.theWorld != null
         && minecraft.thePlayer.onGround
         && !RemixClientBootstrap.moduleManager.flight.isVisible()
         && minecraft.theWorld
            .getCollidingBoundingBoxes(
               minecraft.thePlayer,
               minecraft.thePlayer.boundingBox.addCoord(minecraft.thePlayer.motionX, minecraft.thePlayer.motionY, minecraft.thePlayer.motionZ)
            )
            .isEmpty()) {
         minecraft.thePlayer.jump();
      }
   }

   public ParkourModule() {
      super("Parkour", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
   }
}
