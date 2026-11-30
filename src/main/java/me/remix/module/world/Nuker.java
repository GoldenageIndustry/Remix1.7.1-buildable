package me.remix.module.world;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class Nuker extends ToggleableModule {
   private final Setting reverseSetting;
   private Block targetBlock;
   private final Setting radiusSetting = new Setting("Radius", this, 3.0, 2.0, 5.0, 1.0);
   private BlockPos targetBlockPos;
   private final Setting instantSetting;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         int var3 = (int)this.radiusSetting.getNumberValue();
         int var4 = 0;
         int var5 = var3;
         if (var5 >= -var3) {
            int var6 = -var3;
            if (var6 <= var3) {
               int var7 = var3;
               if (var7 >= -var3) {
                  int var8 = (int)(minecraft.thePlayer.posX + var5);
                  int var9 = (int)(minecraft.thePlayer.posY + var6);
                  int var10 = (int)(minecraft.thePlayer.posZ + var7);
                  this.targetBlockPos = new BlockPos(var8, var9, var10);
                  this.targetBlock = minecraft.theWorld.getBlockState(this.targetBlockPos).getBlock();
                  if (this.targetBlock != Blocks.air) {
                     if (this.reverseSetting.getBooleanValue()) {
                        MovingObjectPosition var11 = minecraft.theWorld
                           .rayTraceBlocks(
                              minecraft.thePlayer.getPositionVector().addVector(0.0, -2.0, 0.0), new Vec3(this.targetBlockPos).addVector(0.0, 0.5, 0.0)
                           );
                        if (var11 != null && var11.typeOfHit == MovingObjectType.BLOCK) {
                           minecraft.playerController
                              .onPlayerRightClick(
                                 minecraft.thePlayer,
                                 minecraft.theWorld,
                                 minecraft.thePlayer.getCurrentEquippedItem(),
                                 var11.getBlockPos(),
                                 var11.sideHit,
                                 var11.hitVec
                              );
                           this.onRender(
                              new C08PacketPlayerBlockPlacement(
                                 var11.getBlockPos(),
                                 var11.sideHit.getIndex(),
                                 minecraft.thePlayer.inventory.getCurrentItem(),
                                 this.targetBlockPos.getX(),
                                 this.targetBlockPos.getY(),
                                 this.targetBlockPos.getZ()
                              )
                           );
                        }
                     }

                     if (this.instantSetting.getBooleanValue()) {
                        this.onRender(new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, this.targetBlockPos, EnumFacing.UP));
                        this.onRender(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, this.targetBlockPos, EnumFacing.UP));
                     }

                     minecraft.playerController.clickBlock(this.targetBlockPos, EnumFacing.DOWN);
                     if (++var4 > 7) {
                        boolean var15 = false;
                     }
                  }

                  var7--;
               }

               var6++;
            }

            var5--;
         }
      }
   }

   public Nuker() {
      super("Nuker", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      this.reverseSetting = new Setting("Reverse", this, false);
      this.instantSetting = new Setting("Instant", this, true);
   }
}
