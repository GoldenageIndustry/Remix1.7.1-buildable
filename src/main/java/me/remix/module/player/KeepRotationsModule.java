package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public final class KeepRotationsModule extends ToggleableModule {
   public KeepRotationsModule() {
      super("KeepRotations", new CategoryPanelState(ClientModuleCategory.EXPLOIT).setVisible(false));
      this.setDisplayName("Keep Rotations");
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketReceive(DirectionalPacketEntry iq) {
      if (minecraft.thePlayer != null
         && minecraft.theWorld != null
         && iq.getPacketDirection() == PacketDirection.RECEIVED
         && iq.getPacket() instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook var2 = (S08PacketPlayerPosLook)iq.getPacket();
         var2.yaw = minecraft.thePlayer.rotationYaw;
         var2.pitch = minecraft.thePlayer.rotationPitch;
      }
   }
}
