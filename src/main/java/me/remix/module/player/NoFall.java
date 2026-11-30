package me.remix.module.player;

import java.util.Comparator;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.EventPriority;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MovementUtils;
import me.remix.util.enums.BlinkMode;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enums.NoSlowProfile;
import me.remix.util.enumval.RotationModeOrdinalMap;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class NoFall extends ToggleableModule {
   private final Setting setbackDistanceSetting;
   private final Setting antiFallSetting;
   public double fallDistance;
   private final Setting voidCheckSetting;
   private final Setting<BlinkMode> setbackModeSetting;
   private Vec3 lastSafePosition;
   private final Setting stopMotionSetting;
   private final Setting<NoSlowProfile> modeSetting = new Setting<>("Mode", this, NoSlowProfile.EDIT);

   @EventHandler(mc = PositionPhasedEventListener.class, afS = EventPriority.HIGHEST)
   public void onPreMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES && !minecraft.playerController.isInCreativeMode()) {
         EntityPlayerSP var3 = minecraft.thePlayer;
         if (var3.onGround) {
            this.lastSafePosition = var3.getPositionVector();
            this.fallDistance = 0.0;
         }

         float var4 = MovementUtils.getJumpHeight();
         if (var3.fallDistance >= var4) {
            switch (RotationModeOrdinalMap.ROTATION_MODE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
               case 1:
                  hz.flag = true;
                  this.fallDistance = this.fallDistance + var3.fallDistance;
                  var3.fallDistance = 0.0F;
                  break;
               case 2:
                  this.onKeyInput(new C03PacketPlayer(true));
                  this.fallDistance = this.fallDistance + var3.fallDistance;
                  var3.fallDistance = 0.0F;
                  break;
               case 3:
                  List var5 = MovementUtils.STEP_HEIGHTS;
                  double var6 = hz.getFirstDouble() % 1.0;
                  var5.sort(Comparator.comparingDouble(var10000 -> compareStepHeightDistance(var6, (Double)var10000)));
                  double var8 = hz.getFirstDouble() - var6 + (Double)var5.get(0);
                  minecraft.thePlayer.setPosition(minecraft.thePlayer.posX, var8, minecraft.thePlayer.posZ);
                  hz.setThirdDouble(var8);
                  hz.flag = true;
                  this.fallDistance = this.fallDistance + var3.fallDistance;
                  var3.fallDistance = 0.0F;
            }
         }

         if (this.antiFallSetting.getBooleanValue() && !RemixClientBootstrap.moduleManager.highJump.isVisible() && this.lastSafePosition != null) {
            double var14 = this.setbackDistanceSetting.getNumberValue();
            Vec3 var7 = this.lastSafePosition;
            if ((this.fallDistance > var14 || var3.fallDistance > var14)
               && (
                  !this.voidCheckSetting.getBooleanValue()
                     || this.isOverVoid(minecraft.thePlayer.getEntityBoundingBox().expand(minecraft.thePlayer.motionX, 0.0, minecraft.thePlayer.motionZ))
               )
               && !RemixClientBootstrap.moduleManager.flight.isVisible()) {
               switch (RotationModeOrdinalMap.POSITION_MODE_ORDINALS[this.setbackModeSetting.getModeValue().ordinal()]) {
                  case 1:
                     double var15 = var7.xCoord;
                     double var10 = var7.yCoord;
                     double var12 = var7.zCoord;
                     hz.setFirstDouble(var15);
                     hz.setThirdDouble(var10);
                     hz.setSecondDouble(var12);
                     hz.flag = true;
                     var3.setPositionAndUpdate(var15, var10, var12);
                     if (this.stopMotionSetting.getBooleanValue()) {
                        var3.motionZ = var3.motionX = 0.0;
                     }

                     return;
                  case 2:
                     hz.setFirstDouble(0.0);
                     hz.setThirdDouble(-999.0);
                     hz.setSecondDouble(0.0);
                     hz.setMoved(true);
               }
            }
         }
      }
   }

   private static double compareStepHeightDistance(double double1, Double double2) {
      return Math.abs(double1 - double2);
   }

   public NoFall() {
      super("NoFall", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
      this.setbackModeSetting = new Setting<>("SetBack", this, BlinkMode.LASTPOS);
      this.setbackDistanceSetting = new Setting("SetbackDistance", this, 5.0, 1.0, 10.0, 1.0);
      this.antiFallSetting = new Setting("AntiFall", this, false);
      this.stopMotionSetting = new Setting("StopMotion", this, false);
      this.voidCheckSetting = new Setting("VoidCheck", this, false);
      this.setDisplayName("No Fall");
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   public boolean isOverVoid(AxisAlignedBB uk) {
      BlockUpdateStrategy.getOrdinalTable();
      WorldClient var3 = minecraft.theWorld;
      EntityPlayerSP var4 = minecraft.thePlayer;
      double var5 = 0.0;

      for (double var7 = var4.posY; var5 < var7; var5 += var4.height) {
         if (!var3.getCollidingBoundingBoxes(var4, uk.expand(0.0, -var5, 0.0)).isEmpty()) {
            return false;
         }
      }

      return true;
   }
}
