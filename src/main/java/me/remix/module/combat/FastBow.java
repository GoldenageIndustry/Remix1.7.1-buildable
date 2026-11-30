package me.remix.module.combat;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.VelocityBypassMode;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.item.ItemBow;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class FastBow extends ToggleableModule {
   private final Setting packetAmountSetting;
   private Setting<VelocityBypassMode> modeSetting = new Setting<>("Mode", this, VelocityBypassMode.NCP);

   public FastBow() {
      super("FastBow", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.packetAmountSetting = new Setting("PacketAmount", this, 20.0, 10.0, 40.0, 1.0);
      this.setDisplayName("Fast Bow");
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (this.modeSetting.getModeValue() == VelocityBypassMode.NCP) {
         if (minecraft.thePlayer.getCurrentEquippedItem() != null
            && minecraft.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow
            && minecraft.gameSettings.keyBindTogglePerspective.pressed
            && !PlayerMovementCalculator.isSprinting()) {
            this.onKeyInput(new C08PacketPlayerBlockPlacement(minecraft.thePlayer.inventory.getCurrentItem()));
            if (this.stopwatch.hasElapsedAndReset(85L)) {
               minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
               minecraft.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
               this.onKeyInput(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
               this.stopwatch.reset();
            }
         }
      } else if (minecraft.thePlayer.onGround
         && minecraft.thePlayer.getCurrentEquippedItem() != null
         && minecraft.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow
         && minecraft.gameSettings.keyBindTogglePerspective.pressed) {
         this.onKeyInput(new C08PacketPlayerBlockPlacement(minecraft.thePlayer.getCurrentEquippedItem()));

         for (int var3 = 0; var3 < this.packetAmountSetting.getNumberValue(); var3++) {
            this.onKeyInput(
               new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ, minecraft.thePlayer.onGround)
            );
            if (this.modeSetting.getModeValue() == VelocityBypassMode.FLAG) {
               this.onKeyInput(
                  new C04PacketPlayerPosition(
                     minecraft.thePlayer.posX, minecraft.thePlayer.posY - 0.005, minecraft.thePlayer.posZ, minecraft.thePlayer.onGround
                  )
               );
            }
         }

         this.onKeyInput(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
      }
   }
}
