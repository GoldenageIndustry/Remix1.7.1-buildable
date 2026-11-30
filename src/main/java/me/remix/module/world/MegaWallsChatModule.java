package me.remix.module.world;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModule;
import me.remix.module.ClientModuleCategory;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.HypixelDetector;
import me.remix.util.chat.ChatBypassProcessor;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;

public final class MegaWallsChatModule extends ClientModule {
   public ChatBypassProcessor chatBypassProcessor;

   public MegaWallsChatModule() {
      super("", new CategoryPanelState(ClientModuleCategory.WORLD).setVisible(false));
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (HypixelDetector.isHypixelServer() && iq.getPacketDirection() == PacketDirection.RECEIVED) {
         Packet var2 = iq.getPacket();
         if (var2 instanceof S02PacketChat) {
            S02PacketChat var3 = (S02PacketChat)var2;
            String var4 = var3.getChatComponent().getUnformattedText();
            if (var4.equals("                                 Mega Walls")) {
               this.chatBypassProcessor = null;
            }

            if (var4.equals("       You have 6 minutes until the walls fall down!")) {
               this.chatBypassProcessor = new ChatBypassProcessor();
            }

            if (this.chatBypassProcessor != null) {
               this.chatBypassProcessor.processChatLine(var3);
            }
         }
      }
   }
}
