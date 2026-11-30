package me.remix.module.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import me.remix.config.Friend;
import me.remix.config.NameAliasRegistry;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.network.packet.StringPacketHolder;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S38PacketPlayerListItem;

public final class NameProtect extends ToggleableModule {
   private boolean playerListDirty;
   public final Setting friendsSetting;
   private final Setting othersSetting;
   private final List<String> playerNames;
   public final Setting skinsSetting = new Setting("Skins", this, true);
   public final Setting capesSetting = new Setting("Capes", this, true);

   public NameProtect() {
      super("NameProtect", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.friendsSetting = new Setting("Friends", this, true);
      this.othersSetting = new Setting("Others", this, true);
      this.playerNames = new ArrayList<>();
      this.setDisplayName("Name Protect");
   }

   @EventHandler(mc = StringPacketHolder.class, afS = EventPriority.HIGH)
   public void onChatString(StringPacketHolder ik) {
      String var3 = ik.getIdentifier();
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      String var4 = minecraft.session.getUsername();
      String var2 = var10000;
      if (var3.contains(var4)) {
         var3 = var3.replace(var4, "You");
      }

      if (this.friendsSetting.getBooleanValue()) {
         for (Entry var6 : NameAliasRegistry.ALIAS_MAP.entrySet()) {
            String var7 = (String)var6.getKey();
            if (var3.contains((CharSequence)var6.getKey())) {
               var3 = var3.replace(var7, ((Friend)var6.getValue()).getPlayerName());
            }

            if (var2 == null) {
               break;
            }
         }
      }

      if (this.othersSetting.getBooleanValue() && minecraft.theWorld != null) {
         List var10 = this.playerNames;
         if (this.playerListDirty) {
            for (NetworkPlayerInfo var8 : minecraft.getNetHandler().getPlayerInfoMap()) {
               String var9 = var8.getGameProfile().getName();
               if (!var9.isEmpty() && !var9.equals(" ") && !var10.contains(var9)) {
                  var10.add(var9);
               }

               if (var2 == null) {
                  break;
               }
            }

            this.playerListDirty = false;
         }

         int var12 = 0;
         int var14 = var10.size();

         while (var12 < var14) {
            String var15 = (String)var10.get(var12);
            if (var3.contains(var15)) {
               var3 = var3.replace(var15, "§k" + var15);
            }

            var12++;
            if (var2 == null) {
               break;
            }
         }
      }

      ik.setIdentifier(var3);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
         Packet var3 = iq.getPacket();
         if (var3 instanceof S38PacketPlayerListItem) {
            this.playerListDirty = true;
            if (var2 != null) {
               return;
            }
         }

         if (var3 instanceof S07PacketRespawn && !this.playerNames.isEmpty()) {
            this.playerNames.clear();
         }
      }
   }
}
