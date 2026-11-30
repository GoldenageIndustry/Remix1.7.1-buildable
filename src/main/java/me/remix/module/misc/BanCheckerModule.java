package me.remix.module.misc;

import com.thealtening.api.TheAltening;
import me.remix.alt.AlteningServiceManager;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.holder.EmptyPacketHolder;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModule;
import me.remix.module.ClientModuleCategory;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.menu.GuiRemixMainMenu;
import me.remix.ui.menu.GuiSessionError;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.util.ChatComponentText;

public final class BanCheckerModule extends ClientModule {
   private boolean banCheckerEnabled;
   private boolean disconnectedForBanCheck;

   public void setBanCheckerEnabled(boolean boolean1) {
      this.banCheckerEnabled = boolean1;
   }

   public String getDisplaySuffix() {
      StringBuilder var10000 = new StringBuilder().append("Ban Checker: ");
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      return var10000.append(RemixClientBootstrap.moduleManager.banChecker.banCheckerEnabled ? "§aEnabled" : "§4Disabled").toString();
   }

   public BanCheckerModule() {
      super("", new CategoryPanelState(ClientModuleCategory.WORLD).setVisible(false));
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (this.banCheckerEnabled && iq.getPacketDirection() == PacketDirection.RECEIVED) {
         if (iq.getPacket() instanceof S03PacketEnableCompression) {
            ChatComponentText var3 = new ChatComponentText(String.format("§7Found Working Alt! (%s)", minecraft.session.getUsername()));
            minecraft.displayGuiScreen(
               new GuiSessionError(new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)), "§cBan Checker", var3)
            );
            iq.setEnabled(true);
         } else if (iq.getPacket() instanceof S00PacketDisconnect) {
            this.disconnectedForBanCheck = true;
         }
      }
   }

   public boolean isEnabled() {
      return this.banCheckerEnabled;
   }

   @EventHandler(mc = EmptyPacketHolder.class)
   public void onTick(EmptyPacketHolder in) {
      if (this.disconnectedForBanCheck) {
         try {
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            AlteningServiceManager var2 = RemixClientBootstrap.alteningServiceManager;
            var2.getAlteningApi();
            String var3 = TheAltening.b();
            if (var3 != null) {
               String var4 = var3;
               var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               RemixClientBootstrap.altManager.loginWithCredentials(var4, "a");
               Minecraft.getMinecraft()
                  .displayGuiScreen(
                     new GuiConnecting(new GuiMultiplayer(new GuiRemixMainMenu(RemixClientSecurityBootstrap.INSTANCE)), minecraft, GuiConnecting.asd)
                  );
            }
         } catch (Exception var5) {
            var5.printStackTrace();
         }

         this.disconnectedForBanCheck = false;
      }
   }
}
