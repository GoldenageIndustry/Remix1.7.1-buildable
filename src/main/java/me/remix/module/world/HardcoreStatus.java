package me.remix.module.world;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public final class HardcoreStatus extends ToggleableModule {
   public boolean hardcoreStatusTriggered;

   public HardcoreStatus() {
      super("HardcoreStatus", new CategoryPanelState(ClientModuleCategory.WORLD).withScrollOffset(0));
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
         Packet var2 = iq.getPacket();
         if (var2 instanceof S45PacketTitle) {
            S45PacketTitle var3 = (S45PacketTitle)var2;
            IChatComponent var4 = var3.getMessage();
            if (var4 != null) {
               String var5 = EnumChatFormatting.getTextWithoutFormattingCodes(var4.getUnformattedText());
               if (var5 != null && (var5.equals("Your Mini Wither died!") || var5.equals("Your Wither died!") || var5.equals("BED DESTROYED!"))) {
                  this.hardcoreStatusTriggered = true;
               }
            }
         }
      }
   }
}
