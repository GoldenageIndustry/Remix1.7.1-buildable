package me.remix.module.movement;

import java.util.ArrayList;
import java.util.List;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.BlankPacketHolder;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.BlockUtils;
import me.remix.util.block.BlockCollisionEntry;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enums.SpeedMode;
import me.remix.util.enumval.MovementModeOrdinalMap;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Jesus extends ToggleableModule {
   private Setting<SpeedMode> modeSetting = new Setting<>("Mode", this, SpeedMode.normal);
   private boolean liquidAltPhase;
   private boolean dolphinBounceActive;

   public Jesus() {
      super("Jesus", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
   }

   public boolean isOnLiquid() {
      Block var1 = minecraft.theWorld
         .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.getEntityBoundingBox().minY, minecraft.thePlayer.posZ))
         .getBlock();
      return var1 instanceof BlockLiquid && !this.dolphinBounceActive;
   }

   @EventHandler(mc = BlockCollisionEntry.class)
   public void onBlockCollision(BlockCollisionEntry lpT2) {
      if (minecraft.thePlayer != null
         && minecraft.thePlayer.fallDistance <= 3.0F
         && !minecraft.thePlayer.isSneaking()
         && !minecraft.thePlayer.isInWater()
         && !minecraft.thePlayer.isInLava()
         && BlockUtils.isOnLowBlock()
         && minecraft.theWorld.getBlockState(lpT2.getBlockPos()).getBlock() instanceof BlockLiquid
         && lpT2.getBlockPos().getY() <= minecraft.thePlayer.boundingBox.minY) {
         switch (MovementModeOrdinalMap.ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
            case 1:
            case 2:
               lpT2.setBoundingBox(
                  new AxisAlignedBB(
                     lpT2.getBlockPos().getX(),
                     lpT2.getBlockPos().getY(),
                     lpT2.getBlockPos().getZ(),
                     lpT2.getBlockPos().getX() + 1.0,
                     lpT2.getBlockPos().getY() + 1.0,
                     lpT2.getBlockPos().getZ() + 1.0
                  )
               );
         }
      }
   }

   @EventHandler(mc = BlankPacketHolder.class)
   public void onJump(BlankPacketHolder io) {
      io.setEnabled(this.isOnLiquid());
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (this.modeSetting.getModeValue() == SpeedMode.dolphin
         && iq.getPacket() instanceof C03PacketPlayer
         && minecraft.theWorld
            .getBlockState(
               new BlockPos(
                  minecraft.thePlayer.posX + minecraft.thePlayer.motionX,
                  minecraft.thePlayer.posY - 1.0E-5,
                  minecraft.thePlayer.posZ + minecraft.thePlayer.motionZ
               )
            )
            .getBlock() instanceof BlockLiquid) {
         iq.setPacket(new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 1.0E-5, minecraft.thePlayer.posZ, false));
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.modeSetting.getModeValue() == SpeedMode.normal) {
         Block var2 = minecraft.theWorld
            .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.getEntityBoundingBox().minY, minecraft.thePlayer.posZ))
            .getBlock();
         boolean var3 = var2 instanceof BlockLiquid;
         if (var3 && this.liquidAltPhase && minecraft.gameSettings.keyBindJump.pressed && !minecraft.thePlayer.isInWater()) {
            minecraft.thePlayer.motionY = PlayerMovementCalculator.getJumpMotion();
         }
      }
   }

   private List<Block> getCollidingBlocks(AxisAlignedBB uk) {
      BlockUpdateStrategy.getOrdinalTable();
      List var3 = minecraft.theWorld.getCollidingBoundingBoxes(minecraft.thePlayer, uk);
      ArrayList var4 = new ArrayList();
      if (var3.isEmpty()) {
         return var4;
      }

      for (Object _obj_117 : var3) {
         AxisAlignedBB var6 = (AxisAlignedBB)_obj_117;
         BlockPos var7 = new BlockPos((var6.minX + var6.maxX) / 2.0, (var6.minY + var6.maxY) / 2.0, (var6.minZ + var6.maxZ) / 2.0);
         Block var8 = minecraft.theWorld.getBlockState(var7).getBlock();
         var4.add(var8);
      }

      return var4;
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         switch (MovementModeOrdinalMap.ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
            case 1:
               List var3 = this.getCollidingBlocks(minecraft.thePlayer.getEntityBoundingBox().addCoord(0.0, -0.005, 0.0));
               boolean var4 = !var3.isEmpty();

               for (Object _obj_139 : var3) {
                  Block var8 = (Block)_obj_139;
                  if (!(var8 instanceof BlockLiquid)) {
                     var4 = false;
                     break;
                  }
               }

               if (var4) {
                  if (this.liquidAltPhase) {
                     hz.setThirdDouble(hz.getFirstDouble() - 0.005);
                  }

                  if (this.liquidAltPhase) {
                     hz.flag = false;
                  }
               }

               this.liquidAltPhase = !this.liquidAltPhase;
               break;
            case 3:
               if (minecraft.thePlayer.onGround || minecraft.thePlayer.isOnLadder()) {
                  this.dolphinBounceActive = false;
               }

               if (this.dolphinBounceActive && minecraft.thePlayer.motionY > -0.2) {
                  minecraft.thePlayer.motionY *= 1.155;
               }

               Block var5 = minecraft.theWorld
                  .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ))
                  .getBlock();
               Block var6 = minecraft.theWorld
                  .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + 0.5, minecraft.thePlayer.posZ))
                  .getBlock();
               if (var5 instanceof BlockLiquid && !minecraft.thePlayer.isSneaking()) {
                  if (var6 instanceof BlockAir) {
                     minecraft.thePlayer.motionY = 0.5;
                     this.dolphinBounceActive = true;
                  } else {
                     minecraft.thePlayer.motionY = 0.085;
                  }
               }
         }
      }
   }
}
