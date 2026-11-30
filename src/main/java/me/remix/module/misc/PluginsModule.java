package me.remix.module.misc;

import java.util.ArrayList;
import joptsimple.internal.Strings;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;

public final class PluginsModule extends ToggleableModule {
   private boolean awaitingResponse;
   private static final C14PacketTabComplete TAB_COMPLETE_REQUEST_PACKET = new C14PacketTabComplete("/");

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketReceived(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S3APacketTabComplete && this.awaitingResponse) {
         if (minecraft.isSingleplayer()) {
            CommandManager.logError("Plugins in Singleplayer? Haha nice one buddy");
         } else {
            S3APacketTabComplete var3 = (S3APacketTabComplete)iq.getPacket();
            String[] var4 = var3.func_149630_c();
            if (var4 == null) {
               return;
            }

            ArrayList<String> var5 = new ArrayList<>();

            for (String var9 : var4) {
               String[] var10 = var9.split(":");
               if (var10.length > 1) {
                  String var11 = var10[0].replace("/", "");
                  if (!var5.contains(var11)) {
                     var5.add(var11);
                  }
               }
            }

            int var12 = var5.size();
            String var13 = !var5.isEmpty() ? "Plugins (" + var12 + "): §a" + Strings.join(var5.toArray(new String[var12]), "§f, §a") : "No plugins found.";
            CommandManager.logError(var13);
            this.awaitingResponse = false;
         }

         super.toggle();
      }
   }

   @Override
   public void initializeModule() {
      minecraft.getNetHandler().addToSendQueue(TAB_COMPLETE_REQUEST_PACKET);
      this.awaitingResponse = true;
      super.initializeModule();
   }

   public PluginsModule() {
      super("Plugins", new CategoryPanelState(ClientModuleCategory.MOVEMENT).setVisible(false));
   }
}
