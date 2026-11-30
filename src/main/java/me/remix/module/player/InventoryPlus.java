package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class InventoryPlus extends ToggleableModule {
   private final Setting cancelInventoryCloseSetting;
   private final Setting allowMovementSetting = new Setting("Move", this, true);

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT
         && this.cancelInventoryCloseSetting.getBooleanValue()
         && iq.getPacket() instanceof C0DPacketCloseWindow) {
         C0DPacketCloseWindow var2 = (C0DPacketCloseWindow)iq.getPacket();
         if (var2.getWindowId() == 0) {
            iq.toggle();
         }
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.allowMovementSetting.getBooleanValue()) {
         KeyBinding[] var3 = new KeyBinding[]{
            minecraft.gameSettings.keyBindBack,
            minecraft.gameSettings.keyBindSneak,
            minecraft.gameSettings.keyBindLeft,
            minecraft.gameSettings.keyBindRight,
            minecraft.gameSettings.keyBindJump
         };
         if (minecraft.currentScreen instanceof GuiContainer || minecraft.currentScreen instanceof ClickGuiScreen) {
            for (KeyBinding var11 : var3) {
               KeyBinding.setKeyBindState(var11.getKeyCode(), Keyboard.isKeyDown(var11.getKeyCode()));
            }

            if (Keyboard.isKeyDown(200)) {
               minecraft.thePlayer.rotationPitch -= 5.0F;
            }

            if (Keyboard.isKeyDown(208)) {
               minecraft.thePlayer.rotationPitch += 5.0F;
            }

            if (Keyboard.isKeyDown(203)) {
               minecraft.thePlayer.rotationYaw -= 5.0F;
            }

            if (Keyboard.isKeyDown(205)) {
               minecraft.thePlayer.rotationYaw += 5.0F;
            }

            if (minecraft.thePlayer.rotationPitch > 90.0F) {
               minecraft.thePlayer.rotationPitch = 90.0F;
            }

            if (minecraft.thePlayer.rotationPitch < -90.0F) {
               minecraft.thePlayer.rotationPitch = -90.0F;
            }
         } else if (minecraft.currentScreen == null) {
            for (KeyBinding var7 : var3) {
               if (!Keyboard.isKeyDown(var7.getKeyCode())) {
                  KeyBinding.setKeyBindState(var7.getKeyCode(), false);
               }
            }
         }
      }
   }

   public InventoryPlus() {
      super("InventoryPlus", new CategoryPanelState(ClientModuleCategory.HIDDEN).setVisible(false));
      this.cancelInventoryCloseSetting = new Setting("More", this, true);
      this.setDisplayName("Inventory+");
   }
}
