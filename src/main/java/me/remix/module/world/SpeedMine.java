package me.remix.module.world;

import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class SpeedMine extends ToggleableModule {
   private boolean mining;
   private BlockPos miningPosition;
   private Setting mineSpeedSetting = new Setting("Minespeed", this, 1.0, 1.0, 3.0, 0.2);
   private float breakProgress;
   private EnumFacing miningFacing;

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT
         && minecraft.playerController != null
         && !minecraft.playerController.isInCreativeMode()
         && iq.getPacket() instanceof C07PacketPlayerDigging) {
         C07PacketPlayerDigging var3 = (C07PacketPlayerDigging)iq.getPacket();
         if (var3.getStatus() == Action.START_DESTROY_BLOCK) {
            this.mining = true;
            this.miningPosition = var3.getPosition();
            this.miningFacing = var3.getFacing();
            this.breakProgress = 0.0F;
         } else if (var3.getStatus() == Action.STOP_DESTROY_BLOCK || var3.getStatus() == Action.ABORT_DESTROY_BLOCK) {
            this.mining = false;
            this.miningPosition = null;
            this.miningFacing = null;
         }
      }
   }

   public SpeedMine() {
      super("SpeedMine", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("Speed Mine");
      this.mining = false;
      this.breakProgress = 0.0F;
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.playerController.isInCreativeMode()) {
         minecraft.playerController.blockHitDelay = 0;
      } else if (this.mining) {
         Block var2 = minecraft.theWorld.getBlockState(this.miningPosition).getBlock();
         this.breakProgress = (float)(
            this.breakProgress
               + var2.getPlayerRelativeBlockHardness(minecraft.thePlayer, minecraft.theWorld, this.miningPosition) * this.mineSpeedSetting.getNumberValue()
         );
         if (this.breakProgress >= 1.0F) {
            minecraft.theWorld.setBlockState(this.miningPosition, Blocks.air.getDefaultState(), 11);
            this.onKeyInput(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, this.miningPosition, this.miningFacing));
            this.breakProgress = 0.0F;
            this.mining = false;
         }
      }
   }
}
