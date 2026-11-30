package me.remix.module.player;

import com.google.common.collect.Maps;
import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.Map;
import java.util.Map.Entry;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.command.CommandManager;
import me.remix.config.ConfigFileManager;
import me.remix.config.ModuleConfigStore;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.world.LocrawListener;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.hud.Notification;
import me.remix.util.HypixelDetector;
import me.remix.util.hypixel.HypixelServerInfo;
import me.remix.util.render.RenderPriority;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AutoConfigModule extends ToggleableModule {
   public String activeConfigName;
   public int joinDelayTicks;
   public Map<ProxyServerEntry, String> serverConfigMap = Maps.newHashMap();

   public void loadConfig(String string) {
      if (!string.equals(this.activeConfigName)) {
         try {
            if (ConfigFileManager.deleteConfig(string)) {
               CommandManager.logError("Successfully loaded a auto-config called '" + ChatFormatting.GREEN + string + ChatFormatting.RESET + "'!");
               Notification.register(new Notification(new String[]{"Auto-config", "Config \"" + string + "\" loaded"}, RenderPriority.LOW, 4000));
               RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.configConsumerRegistry.reloadByClass(ModuleConfigStore.class);
               this.activeConfigName = string;
            }

            CommandManager.logError("There is no config called '" + ChatFormatting.RED + string + ChatFormatting.RESET + "'!");
            Notification.register(new Notification(new String[]{"Auto-config", "No config \"" + string + "\" was found!"}, RenderPriority.NORMAL, 4000));
         } catch (Exception var4) {
            CommandManager.logError("Failed at loading a auto-config called '" + ChatFormatting.RED + string + ChatFormatting.RESET + "'!");
            Notification.register(new Notification(new String[]{"Auto-config", "Failed loading config \"" + string + "\"!"}, RenderPriority.HIGH, 4000));
         }
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class, afS = EventPriority.LOWEST)
   public void onWorldJoin(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.thePlayer != null && minecraft.theWorld != null && this.joinDelayTicks < 40) {
         this.joinDelayTicks++;
         if (this.joinDelayTicks == 35) {
            ServerData var3 = minecraft.getCurrentServerData();
            if (var3 != null) {
               String var4 = var3.serverName;
               String var5 = var3.serverIP;

               for (Entry var8 : this.serverConfigMap.entrySet()) {
                  ProxyServerEntry var9 = (ProxyServerEntry)var8.getKey();
                  String var10 = var9.getName();
                  String var11 = var9.getPrefix();
                  int var12 = var9.getPort();
                  String var13 = (String)var8.getValue();
                  if (HypixelDetector.isHypixelServer() && !var11.equals("_")) {
                     RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                     LocrawListener var14 = RemixClientBootstrap.moduleManager.locrawListener;
                     HypixelServerInfo var15 = var14.getServerInfo();
                     if (var15 != null && (!var9.isEnabled() || var14.isLobbyServer()) && var15.getGameType().getApiName().equals(var11)) {
                        this.loadConfig(var13);
                     }
                  }

                  if ((var9.getAddress().equals(var4) || var10.equals(var5)) && (var12 == 25565 || var12 == ServerAddress.func_78860_a(var10).getPort())) {
                     this.loadConfig(var13);
                  }
               }
            }
         }
      }
   }

   public ProxyServerEntry findServerEntry(String string) {
      ProxyServerEntry.isInitialized();

      for (Entry var4 : this.serverConfigMap.entrySet()) {
         ProxyServerEntry var5 = (ProxyServerEntry)var4.getKey();
         if (var5.getAddress().equalsIgnoreCase(string) || var5.getName().equalsIgnoreCase(string) || var5.getPrefix().equalsIgnoreCase(string)) {
            return var5;
         }
      }

      return null;
   }

   public AutoConfigModule() {
      super("AutoConfig", new CategoryPanelState(ClientModuleCategory.PLAYER).setVisible(true));
      this.setDisplayName("Auto Config");
   }
}
