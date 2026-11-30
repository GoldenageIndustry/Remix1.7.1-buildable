package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;

public final class PingSpoof extends ToggleableModule {
   public final Setting negativePingSetting = new Setting("Negative", this, true);
   private boolean allowNextKeepAlive;

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketSend(DirectionalPacketEntry iq) {
      if (!minecraft.isSingleplayer() && iq.getPacketDirection() == PacketDirection.SENT) {
         if (iq.getPacket() instanceof C00PacketKeepAlive) {
            if (!this.allowNextKeepAlive) {
               iq.toggle();
            }

            this.allowNextKeepAlive = false;
         } else if (iq.getPacket() instanceof C16PacketClientStatus) {
            C16PacketClientStatus var3 = (C16PacketClientStatus)iq.getPacket();
            if (var3.getStatus() == EnumState.PERFORM_RESPAWN) {
               this.allowNextKeepAlive = true;
            }
         }
      }
   }

   public PingSpoof() {
      super("PingSpoof", CategoryPanelState.create(ClientModuleCategory.MOVEMENT));
      this.setDisplayName("Ping Spoof");
   }
}
