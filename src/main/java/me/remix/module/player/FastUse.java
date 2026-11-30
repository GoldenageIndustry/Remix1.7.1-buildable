package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.VelocityMode;
import me.remix.util.enumval.VelocityModeOrdinalMap;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class FastUse extends ToggleableModule {
   private final Setting<VelocityMode> modeSetting = new Setting<>("Mode", this, VelocityMode.FAITHFUL);

   public FastUse() {
      super("FastUse", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("Fast Use");
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhased(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         ItemStack var3 = minecraft.thePlayer.getCurrentEquippedItem();
         if (minecraft.thePlayer.isUsingItem() && (var3.getItem() instanceof ItemFood || var3.getItem() instanceof ItemPotion)) {
            switch (VelocityModeOrdinalMap.NCP_FAITHFUL_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
               case 1:
                  this.onRender(new C03PacketPlayer(hz.flag));
                  minecraft.thePlayer.setItemInUseCount(Math.max(minecraft.thePlayer.getItemInUseCount() - 1, 0));
                  break;
               case 2:
                  while (minecraft.thePlayer.getItemInUseCount() != 0) {
                     this.onRender(new C03PacketPlayer(hz.flag));
                     minecraft.thePlayer.setItemInUseCount(Math.max(minecraft.thePlayer.getItemInUseCount() - 1, 0));
                  }
            }
         }
      }
   }
}
