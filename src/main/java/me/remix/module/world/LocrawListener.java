package me.remix.module.world;

import com.google.gson.Gson;
import java.util.regex.Pattern;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.holder.EmptyPacketHolder;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.HypixelDetector;
import me.remix.util.enums.OutlineRenderMode;
import me.remix.util.hypixel.HypixelGameType;
import me.remix.util.hypixel.HypixelServerInfo;
import net.minecraft.network.Packet;
import net.minecraft.network.play.PacketDirectionOrdinalLookup;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;

public final class LocrawListener extends ToggleableModule {
   private final Pattern lobbyPattern;
   private HypixelServerInfo serverInfo;
   private boolean awaitingLocraw;
   private boolean lobbyServer;
   private HypixelServerInfo previousServerInfo;
   public int joinPacketCount;
   private final Gson gson;
   private boolean manualLocrawRequest;

   public HypixelServerInfo getServerInfo() {
      return this.serverInfo;
   }

   public HypixelServerInfo getPreviousServerInfo() {
      return this.previousServerInfo;
   }

   @EventHandler(mc = EmptyPacketHolder.class)
   public void onPlayerUpdate(EmptyPacketHolder in) {
      if (minecraft.thePlayer != null && HypixelDetector.isHypixelServer() && this.joinPacketCount < 20) {
         this.joinPacketCount++;
         if (this.joinPacketCount == 20) {
            this.awaitingLocraw = true;
            minecraft.thePlayer.sendChatMessage("/locraw");
         }
      }
   }

   public LocrawListener() {
      super("LocrawListener", new CategoryPanelState(ClientModuleCategory.WORLD).setVisible(false).withScrollOffset(0));
      OutlineRenderMode.isBox();
      this.gson = new Gson();
      this.manualLocrawRequest = false;
      this.lobbyPattern = Pattern.compile("(.+)?lobby(.+)");
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   @EventHandler(mc = DirectionalPacketEntry.class, afS = EventPriority.HIGH)
   public void onPacketEvent(DirectionalPacketEntry iq) {
      OutlineRenderMode.isBox();
      Packet var3 = iq.getPacket();
      switch (PacketDirectionOrdinalLookup.ORDINAL_LOOKUP[iq.getPacketDirection().ordinal()]) {
         case 1:
            if (var3 instanceof S02PacketChat) {
               S02PacketChat var8 = (S02PacketChat)var3;
               IChatComponent var5 = var8.getChatComponent();
               if (var5 != null) {
                  try {
                     String var6 = var5.getUnformattedTextForChat();
                     if (var6.startsWith("{")) {
                        this.previousServerInfo = this.serverInfo;
                        this.serverInfo = this.gson.fromJson(var6, HypixelServerInfo.class);
                        if (this.serverInfo != null) {
                           this.previousServerInfo = this.serverInfo;
                           this.serverInfo.setGameType(HypixelGameType.fromApiName(this.serverInfo.getRawGameType()));
                           if (!this.manualLocrawRequest) {
                              iq.toggle();
                           }

                           this.manualLocrawRequest = false;
                           this.awaitingLocraw = false;
                        }
                     }

                     if (this.serverInfo == null) {
                        this.lobbyServer = false;
                     } else {
                        this.lobbyServer = this.lobbyPattern.matcher(this.serverInfo.getServer()).matches();
                     }
                  } catch (Exception var61) {
                  }
               }
            }
            break;
         case 2:
            if (var3 instanceof C01PacketChatMessage) {
               C01PacketChatMessage var4 = (C01PacketChatMessage)var3;
               if (var4.getMessage().startsWith("/locraw") && !this.awaitingLocraw) {
                  this.manualLocrawRequest = true;
               }
            }
      }
   }

   public boolean isLobbyServer() {
      return this.lobbyServer;
   }
}
