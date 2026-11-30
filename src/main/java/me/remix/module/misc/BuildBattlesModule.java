package me.remix.module.misc;

import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.network.play.server.S2DPacketOpenWindow;

public final class BuildBattlesModule extends ToggleableModule {
   public BuildBattlesModule() {
      super("BuildBattles", new CategoryPanelState(ClientModuleCategory.MOVEMENT).setVisible(false));
      this.setDisplayName("Build Battles");
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketReceived(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S2DPacketOpenWindow) {
         iq.setEnabled(true);
      }
   }
}
