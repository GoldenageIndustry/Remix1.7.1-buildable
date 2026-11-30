package me.remix.module.player;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.impl.PacketDirectionEnumLookup;
import me.remix.module.ClientModule;
import me.remix.module.ClientModuleCategory;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.Stopwatch;
import me.remix.util.enums.OutlineRenderMode;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.network.play.server.S2DPacketOpenWindow;

public final class InventoryActionsModule extends ClientModule {
   public static final Stopwatch INVENTORY_ACTION_STOPWATCH = new Stopwatch();
   public static boolean inventoryOpen;

   @EventHandler(mc = DirectionalPacketEntry.class, afS = EventPriority.HIGH)
   public void onPacket(DirectionalPacketEntry iq) {
      OutlineRenderMode.isBox();
      Packet var3 = iq.getPacket();
      switch (PacketDirectionEnumLookup.PACKET_DIRECTION_LOOKUP[iq.getPacketDirection().ordinal()]) {
         case 1:
            if (var3 instanceof S2DPacketOpenWindow) {
               INVENTORY_ACTION_STOPWATCH.reset();
            }
            break;
         case 2:
            if (var3 instanceof C0EPacketClickWindow) {
               INVENTORY_ACTION_STOPWATCH.reset();
            } else if (var3 instanceof C0DPacketCloseWindow) {
               inventoryOpen = false;
            } else if (var3 instanceof C16PacketClientStatus) {
               C16PacketClientStatus var4 = (C16PacketClientStatus)var3;
               if (var4.getStatus() == EnumState.OPEN_INVENTORY_ACHIEVEMENT) {
                  if (!inventoryOpen) {
                     inventoryOpen = true;
                  } else {
                     iq.setEnabled(true);
                  }
               }
            }
      }
   }

   public InventoryActionsModule() {
      super("InventoryActions", new CategoryPanelState(ClientModuleCategory.WORLD).setVisible(false));
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }
}
