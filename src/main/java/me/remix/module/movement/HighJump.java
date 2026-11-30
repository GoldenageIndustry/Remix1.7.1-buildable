package me.remix.module.movement;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.BlockUtils;
import me.remix.util.MovementUtils;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enums.ServerType;
import me.remix.util.enumval.ServerModeOrdinalMap;
import net.minecraft.block.BlockAir;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class HighJump extends ToggleableModule {
   private boolean jumpActive;
   private double verticalMotion;
   private double targetY;
   private Setting<ServerType> serverModeSetting = new Setting<>("Mode", this, ServerType.HYPIXEL);
   private Setting jumpHeightSetting = new Setting("JumpHeight", this, 3.7, 0.0, 9.0, 0.1);
   private boolean groundPrimed;
   private int jumpTicks;

   @Override
   public void initializeModule() {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var2 = minecraft.thePlayer;
      if (var2 != null) {
         var2.speedInAir = 0.02F;
         if (this.serverModeSetting.getModeValue() == ServerType.CUBECRAFT) {
            float var3 = 0.0F;

            for (float var4 = MovementUtils.getJumpHeight(); var3 < var4; var3 += 0.06F) {
               this.onKeyInput(new C04PacketPlayerPosition(var2.posX, var2.posY, var2.posZ, false));
            }

            this.onKeyInput(new C04PacketPlayerPosition(var2.posX, var2.posY, var2.posZ, true));
            this.groundPrimed = true;
         }
      }

      this.jumpActive = false;
      super.initializeModule();
   }

   @Override
   public String getSuffix() {
      return this.serverModeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      switch (ServerModeOrdinalMap.ORDINALS[this.serverModeSetting.getModeValue().ordinal()]) {
         case 1:
            if (minecraft.thePlayer.posY <= 0.0) {
               minecraft.thePlayer.motionY = 9.0;
            }
            break;
         case 2:
            if (this.groundPrimed) {
               minecraft.thePlayer.motionY = this.jumpHeightSetting.getNumberValue();
               this.groundPrimed = false;
            }

            minecraft.timer.timerSpeed = 0.8F;
      }
   }

   public boolean hasGroundBelow(double double1, AxisAlignedBB uk) {
      BlockUpdateStrategy.getOrdinalTable();
      WorldClient var5 = minecraft.theWorld;
      EntityPlayerSP var6 = minecraft.thePlayer;

      for (double var7 = -0.125; var7 > double1; var7 -= 0.125) {
         if (!var5.getCollidingBoundingBoxes(var6, uk.expand(0.0, var7, 0.0)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES && this.serverModeSetting.getModeValue() == ServerType.HYPIXEL) {
         EntityPlayerSP var3 = minecraft.thePlayer;
         if (var3.onGround) {
            this.groundPrimed = true;
         }

         MovingObjectPosition var4 = BlockUtils.rayTrace(40.0, new float[]{var3.rotationYaw, 90.0F});
         BlockPos var5 = var4.getBlockPos();
         boolean var6 = var5 != null && minecraft.theWorld.getBlockState(var5).getBlock() instanceof BlockAir;
         if (var3.fallDistance >= 3.0F && var6 && !this.jumpActive && this.groundPrimed) {
            this.targetY = hz.getFirstDouble();
            this.verticalMotion = -9.0;
            hz.setThirdDouble(this.targetY + this.verticalMotion);
            this.targetY = this.targetY + this.verticalMotion;
            this.groundPrimed = false;
            this.jumpActive = true;
            this.jumpTicks = 0;
         } else if (this.jumpActive) {
            this.verticalMotion -= 0.08;
            this.verticalMotion *= 0.9800000190734863;
            if (this.jumpTicks < 3) {
               hz.setThirdDouble(this.targetY = this.targetY + this.verticalMotion);
            } else if (this.jumpTicks == 3) {
               this.verticalMotion = this.jumpHeightSetting.getNumberValue();
               hz.setThirdDouble(this.targetY = this.targetY + this.verticalMotion);
            } else if (this.targetY < var3.posY) {
               hz.setThirdDouble(this.targetY = this.targetY + this.verticalMotion);
            } else {
               hz.setThirdDouble(this.targetY = this.targetY + this.verticalMotion);
               var3.setPosition(var3.posX, this.targetY, var3.posZ);
               this.verticalMotion -= 0.08;
               this.verticalMotion *= 0.9800000190734863;
               var3.motionY = this.verticalMotion;
               this.jumpActive = false;
               this.jumpTicks = 0;
            }

            this.jumpTicks++;
         }
      }
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onStrafe(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES && this.serverModeSetting.getModeValue() == ServerType.HYPIXEL && this.jumpActive) {
         hA.setFirstValue(0.0);
         hA.setThirdValue(0.0);
         hA.setSecondValue(0.0);
      }
   }

   @Override
   public void onToggle() {
      minecraft.timer.timerSpeed = 1.0F;
      super.onToggle();
   }

   public HighJump() {
      super("HighJump", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
      this.setDisplayName("High Jump");
   }
}
