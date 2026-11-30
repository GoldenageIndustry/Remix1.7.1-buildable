package me.remix.module.movement;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.block.Block;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.block.BlockVine;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Terrain extends ToggleableModule {
   private final Setting autoSwimSetting;
   private final Setting iceSpeedSetting;
   public final Setting slimeFlySetting;
   private final Setting instantLadderSetting;
   private final Setting iceSpeedEnabledSetting;
   private final Setting fastLadderSetting = new Setting("FastLadder", this, true);
   public final Setting antiCactusSetting;
   private final Setting ladderSpeedSetting;

   @Override
   public void onToggle() {
      super.onToggle();
      this.setFriction(0.98F);
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.theWorld != null) {
         if (this.autoSwimSetting.getBooleanValue()
            && (minecraft.thePlayer.handleWaterMovement() || minecraft.thePlayer.isInLava())
            && !minecraft.gameSettings.keyBindJump.isKeyDown()
            && !minecraft.gameSettings.keyBindCommand.isKeyDown()) {
            minecraft.thePlayer.motionY += 0.04;
         }

         if (this.fastLadderSetting.getBooleanValue()) {
            Block var3 = minecraft.theWorld
               .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + 1.0, minecraft.thePlayer.posZ))
               .getBlock();
            Block var4 = minecraft.theWorld
               .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + 0.5, minecraft.thePlayer.posZ))
               .getBlock();
            if ((var3 instanceof BlockVine || var4 instanceof BlockVine || var4 instanceof BlockLadder || var3 instanceof BlockLadder)
               && minecraft.thePlayer.isCollidedHorizontally) {
               minecraft.thePlayer.motionY = this.ladderSpeedSetting.getNumberValue();
            }
         }

         if (minecraft.thePlayer.isOnLadder()
            && PlayerMovementCalculator.isSprinting()
            && minecraft.thePlayer.isCollidedHorizontally
            && minecraft.thePlayer.onGround
            && this.instantLadderSetting.getBooleanValue()) {
            double var10 = -1.0;

            for (double var5 = 0.0; var5 < 10.0; var5 += 0.5) {
               Block var7 = minecraft.theWorld
                  .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + var5, minecraft.thePlayer.posZ))
                  .getBlock();
               if (var7 instanceof BlockLadder || var7 instanceof BlockVine) {
                  Block var8 = minecraft.theWorld
                     .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + var5 + 2.0, minecraft.thePlayer.posZ))
                     .getBlock();
                  Block var9 = minecraft.theWorld
                     .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY + var5 + 1.0, minecraft.thePlayer.posZ))
                     .getBlock();
                  if (!var8.isFullBlock() && !var9.isFullCube()) {
                     var10 = var5;
                  }
               }
            }

            if (var10 > 1.0) {
               minecraft.thePlayer.onGround = false;
               minecraft.thePlayer.setEntityBoundingBox(minecraft.thePlayer.getEntityBoundingBox().offset(0.0, var10, 0.0));
            }
         }
      }
   }

   public Terrain() {
      super("Terrain", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
      this.instantLadderSetting = new Setting("InstantLadder", this, false);
      this.ladderSpeedSetting = new Setting("LadderSpeed", this, 0.27, 0.2, 6.0, 0.01);
      this.iceSpeedEnabledSetting = new Setting("IceSpeed", this, true);
      this.iceSpeedSetting = new Setting("SpeedOnIce", this, 2.0, 1.0, 8.0, 0.5);
      this.slimeFlySetting = new Setting("SlimeFly", this, true);
      this.antiCactusSetting = new Setting("AntiCactus", this, false);
      this.autoSwimSetting = new Setting("AutoSwim", this, true);
   }

   private void setFriction(float float1) {
      Blocks.ice.slipperiness = float1;
      Blocks.packed_ice.slipperiness = float1;
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onBlockFriction(PhasedTripleDoubleState hA) {
      BlockUpdateStrategy.getOrdinalTable();
      Block var3 = minecraft.theWorld
         .getBlockState(new BlockPos(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 0.1, minecraft.thePlayer.posZ))
         .getBlock();
      if (this.iceSpeedEnabledSetting.getBooleanValue() && (var3 instanceof BlockIce || var3 instanceof BlockPackedIce)) {
         hA.setFirstValue(hA.getSecondValue() * this.iceSpeedSetting.getNumberValue());
         hA.setSecondValue(hA.getFirstValue() * this.iceSpeedSetting.getNumberValue());
         this.setFriction(0.6F);
      } else {
         this.setFriction(0.98F);
      }
   }
}
