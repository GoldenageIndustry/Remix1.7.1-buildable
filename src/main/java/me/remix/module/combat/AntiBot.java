package me.remix.module.combat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import me.remix.alt.ProxyServerEntry;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.TargetSortMode;
import me.remix.util.enumval.TargetSortModeOrdinalLookup;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S14PacketEntity.S15PacketEntityRelMove;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AntiBot extends ToggleableModule {
   private static String NPC_SKIN_RESOURCE = "minecraft:skins/b2f3fc4516774596bfe5c2e16f661106f115ebf651e1287a7cca43399e8c194";
   private final Setting rangeSetting;
   private final Map<UUID, EntityLivingBase> knownPlayers;
   private final List<EntityLivingBase> detectedBots;
   private final Setting<TargetSortMode> modeSetting = new Setting<>("Mode", this, TargetSortMode.HYPIXEL);

   public boolean isBot(Entity gL) {
      if (!(gL instanceof EntityPlayer)) {
         return false;
      }

      EntityPlayer var4;
      label100: {
         label101: {
            boolean var3 = false;
            var4 = (EntityPlayer)gL;
            NetworkPlayerInfo var5 = minecraft.getNetHandler().getPlayerInfo(var4.getUniqueID());
            switch (TargetSortModeOrdinalLookup.ORDINAL_LOOKUP[this.modeSetting.getModeValue().ordinal()]) {
               case 1:
                  break label101;
               case 2:
               case 7:
                  return !this.detectedBots.contains(var4);
               case 3:
                  var3 = var5 != null && var5.getResponseTime() != 1;
                  if (var3) {
                     return var3;
                  }
               case 4:
                  AbstractClientPlayer var6 = (AbstractClientPlayer)var4;
                  String var7 = minecraft.thePlayer.getDisplayName().getFormattedText();
                  String var8 = var4.getDisplayName().getFormattedText();
                  if (!var6.getLocationSkin().toString().equalsIgnoreCase("minecraft:skins/b2f3fc4516774596bfe5c2e16f661106f115ebf651e1287a7cca43399e8c194")
                     && (!var7.startsWith("§8[NPC]") || var8.startsWith("§8[NPC]"))
                     && !var4.getUniqueID().toString().startsWith(gL.getCommandSenderEntity().getName())
                     && var8.startsWith("§")
                     && var6.getCustomNameTag().equalsIgnoreCase("")
                     && (var5 == null || var5.getResponseTime() == 1)
                     && var4.getGameProfile().getId() == gL.getUniqueID()) {
                     boolean var13 = false;
                  } else {
                     boolean var8x = true;
                  }
               case 5:
                  break;
               case 6:
                  break label100;
               default:
                  return var3;
            }

            var3 = !this.isTabListPlayer(var4);
         }

         boolean var111 = this.knownPlayers.getOrDefault(var4.getUniqueID(), var4) != var4;
      }

      boolean var11 = !Float.isNaN(var4.getHealth());
      return !this.detectedBots.contains(var4);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      ProxyServerEntry.isInitialized();
      Packet var3 = iq.getPacket();
      if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
         if (var3 instanceof S01PacketJoinGame) {
            if (!this.detectedBots.isEmpty()) {
               this.detectedBots.clear();
            }

            if (!this.knownPlayers.isEmpty()) {
               this.knownPlayers.clear();
            }
         }

         if (this.modeSetting.getModeValue() == TargetSortMode.HYPIXELCN) {
            WorldClient var4 = minecraft.theWorld;
            if (var3 instanceof S15PacketEntityRelMove) {
               S14PacketEntity var5 = (S14PacketEntity)var3;

               for (EntityPlayer var8 : var4.playerEntities) {
                  if (var8 == var5.getEntity(var4)) {
                     this.detectedBots.add(var8);
                  }
               }
            }

            if (var3 instanceof S18PacketEntityTeleport) {
               S18PacketEntityTeleport var9 = (S18PacketEntityTeleport)var3;

               for (EntityPlayer var12 : var4.playerEntities) {
                  if (var12.getEntityId() == var9.getEntityId()) {
                     this.detectedBots.add(var12);
                  }
               }
            }
         }
      }
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @Override
   public void initializeModule() {
      if (!this.detectedBots.isEmpty()) {
         this.detectedBots.clear();
      }

      super.initializeModule();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onWorldUpdate(UnusedMarkerInterfaceImpl lpt3) {
      ProxyServerEntry.isInitialized();
      EntityPlayerSP var3 = minecraft.thePlayer;

      for (Entity var6 : minecraft.theWorld.getLoadedEntityList()) {
         if (var6 instanceof EntityPlayer) {
            EntityPlayer var7 = (EntityPlayer)var6;
            if (var7 != var3) {
               switch (TargetSortModeOrdinalLookup.ORDINAL_LOOKUP[this.modeSetting.getModeValue().ordinal()]) {
                  case 1:
                     if (this.knownPlayers.containsKey(var7.getUniqueID())) {
                        break;
                     }

                     this.knownPlayers.put(var7.getUniqueID(), var7);
                  case 2:
                     if (var7.getDistanceSqToEntity(var3) >= Math.pow(this.rangeSetting.getNumberValue(), 2.0)) {
                        this.detectedBots.add(var7);
                     }
               }
            }
         }
      }
   }

   private boolean isTabListPlayer(EntityPlayer iu) {
      if (minecraft.isSingleplayer()) {
         return false;
      }

      for (NetworkPlayerInfo var4 : minecraft.getNetHandler().getPlayerInfoMap()) {
         if (var4.getGameProfile().getName().equalsIgnoreCase(iu.getName())) {
            return true;
         }
      }

      return false;
   }

   public AntiBot() {
      super("AntiBot", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      this.rangeSetting = new Setting("Range", this, 7.0, 3.0, 20.0, 0.1);
      this.setDisplayName("Anti Bot");
      this.detectedBots = new ArrayList<>();
      this.knownPlayers = new HashMap<>();
   }
}
