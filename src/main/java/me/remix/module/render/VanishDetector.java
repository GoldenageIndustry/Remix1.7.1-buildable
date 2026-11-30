package me.remix.module.render;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S38PacketPlayerListItem.Action;
import net.minecraft.network.play.server.S38PacketPlayerListItem.AddPlayerData;
import net.optifine.PlayerVanishCheckThread;

public final class VanishDetector extends ToggleableModule {
   private static final String UNKNOWN_NAME = ".";
   private static String MOJANG_PROFILE_URL = "https://sessionserver.mojang.com/session/minecraft/profile/%s";
   private static UUID EMPTY_UUID;
   private static Map<String, UUID> UUID_NAME_CACHE = new HashMap<>();

   public static RemixClientBootstrap getModuleManager() {
      return remixClient;
   }

   public static String resolvePlayerName(UUID uUID) throws IOException {
      if (UUID_NAME_CACHE.containsValue(uUID)) {
         for (Entry var7 : UUID_NAME_CACHE.entrySet()) {
            if (uUID == var7.getValue()) {
               return (String)var7.getKey();
            }
         }

         return ".";
      } else {
         String var2 = String.format("https://sessionserver.mojang.com/session/minecraft/profile/%s", uUID.toString().replaceAll("-", ""));
         InputStreamReader var3 = new InputStreamReader(new URL(var2).openStream());
         JsonObject var4 = new JsonParser().parse(var3).getAsJsonObject();
         var3.close();
         String var5 = var4.get("name").getAsString();
         UUID_NAME_CACHE.put(var5, uUID);
         return var5;
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S38PacketPlayerListItem) {
         try {
            S38PacketPlayerListItem var3 = (S38PacketPlayerListItem)iq.getPacket();
            List var4 = var3.func_179767_a();
            if (var4 != null) {
               for (Object var6 : var4) {
                  if (var6 instanceof AddPlayerData) {
                     AddPlayerData var7 = (AddPlayerData)var6;
                     GameProfile var8 = var7.getProfile();
                     UUID var9 = var8 != null ? var8.getId() : EMPTY_UUID;
                     boolean var10 = false;
                     NetHandlerPlayClient var11 = minecraft.getNetHandler();
                     if (var11 != null) {
                        Collection var12 = var11.getPlayerInfoMap();
                        if (var12 != null) {
                           for (Object _obj_203 : var12) {
                              NetworkPlayerInfo var14 = (NetworkPlayerInfo)_obj_203;
                              if (var14.getGameProfile().getId().equals(var9)) {
                                 var10 = true;
                                 break;
                              }
                           }
                        }
                     }

                     if (!var10 && var3.func_179768_b() == Action.UPDATE_LATENCY) {
                        new PlayerVanishCheckThread(var9).start();
                     }
                  }
               }
            }
         } catch (Exception var15) {
         }
      }
   }

   public VanishDetector() {
      super("VanishDetector", new CategoryPanelState(ClientModuleCategory.MOVEMENT).setVisible(false));
   }

   static {
      long var31 = 3320236335727580923L;
      long var24 = 0L;
      long var38 = 1529898631187672362L;
      EMPTY_UUID = new UUID(var24, 0L);
   }
}
