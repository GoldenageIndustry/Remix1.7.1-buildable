package me.remix.module.movement;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.SprintMode;
import me.remix.util.enumval.EventPhaseOrdinalTable;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.AxisAlignedBB;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedToggleableFloatState;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Step extends ToggleableModule {
   private boolean timerModified;
   private final Setting<SprintMode> modeSetting = new Setting<>("Mode", this, SprintMode.VANILLA);
   private AxisAlignedBB originalBoundingBox;
   private double[] stepHeights;
   private int groundTicks;
   private final Setting delaySetting;
   private final Setting timerSetting;
   private final Setting heightSetting = new Setting("Height", this, 1.0, 1.0, 10.0, 0.5);
   private int motionStepIndex;
   private AxisAlignedBB motionBoundingBox;

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMotion(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES && this.modeSetting.getModeValue() == SprintMode.MOTION && this.stepHeights.length != 0) {
         if (this.motionStepIndex != this.stepHeights.length) {
            double var3 = this.motionStepIndex != 0
               ? this.stepHeights[this.motionStepIndex] - this.stepHeights[this.motionStepIndex - 1]
               : this.stepHeights[this.motionStepIndex];
            hA.setFirstValue(0.0);
            hA.setThirdValue(minecraft.thePlayer.motionY = var3);
            hA.setSecondValue(0.0);
            this.motionStepIndex++;
         } else {
            hA.setThirdValue(minecraft.thePlayer.motionY = 0.0);
            minecraft.thePlayer.setEntityBoundingBox(this.motionBoundingBox);
            this.stepHeights = new double[0];
            this.motionStepIndex = 0;
         }
      }
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.modeSetting.getModeValue() != SprintMode.MOTION && this.timerModified) {
         minecraft.timer.timerSpeed = 1.0F;
         this.timerModified = false;
      }

      if (minecraft.thePlayer.onGround) {
         this.groundTicks++;
      } else {
         this.groundTicks = 0;
      }
   }

   @EventHandler(mc = PhasedToggleableFloatState.class)
   public void onToggleFloat(PhasedToggleableFloatState hF) {
      switch (EventPhaseOrdinalTable.PHASE_ORDINALS[hF.getEventPhase().ordinal()]) {
         case 1:
            if (!minecraft.gameSettings.keyBindJump.pressed
               && this.groundTicks > 0
               && !RemixClientBootstrap.moduleManager.speed.isVisible()
               && super.stopwatch.hasElapsedAndReset((long)this.delaySetting.getNumberValue())) {
               hF.setValue((float)this.heightSetting.getNumberValue());
               if (this.modeSetting.getModeValue() == SprintMode.MOTION) {
                  this.originalBoundingBox = minecraft.thePlayer.getEntityBoundingBox();
               }
            }
            break;
         case 2:
            if (this.modeSetting.getModeValue() == SprintMode.VANILLA || this.modeSetting.getModeValue() == SprintMode.MOTION) {
               float var3 = hF.getValue();
               if (!minecraft.gameSettings.keyBindJump.pressed
                  && this.groundTicks > 0
                  && var3 > 0.6
                  && var3 <= this.heightSetting.getNumberValue()
                  && !RemixClientBootstrap.moduleManager.speed.isVisible()) {
                  double[] var4 = new double[0];
                  if (var3 <= 1.0625) {
                     var4 = new double[]{var3 * 0.42F, var3 * 0.75F};
                  } else if (var3 <= 1.5625) {
                     var4 = new double[]{0.425, 0.753, 1.001, 1.084, 1.006};
                  } else if (var3 < 2.0F) {
                     var4 = new double[]{0.425, 0.821, 0.709, 0.599, 1.022, 1.372, 1.652};
                  } else if (var3 < 2.0625) {
                     var4 = new double[]{0.425, 0.821, 0.709, 0.599, 1.022, 1.372, 1.652, 1.869};
                  } else if (var3 <= 2.5625) {
                     var4 = new double[]{0.425, 0.821, 0.709, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907};
                  }

                  if (this.modeSetting.getModeValue() == SprintMode.MOTION) {
                     this.motionBoundingBox = minecraft.thePlayer.getEntityBoundingBox();
                     minecraft.thePlayer.setEntityBoundingBox(this.originalBoundingBox);
                     hF.setEnabled(true);
                     this.stepHeights = var4;
                     this.motionStepIndex = 0;
                     return;
                  }

                  if (var4.length != 0) {
                     if (this.timerSetting.getBooleanValue()) {
                        minecraft.timer.timerSpeed = 1.0F / (var4.length + 1);
                     }

                     this.timerModified = true;

                     for (double var8 : var4) {
                        this.onRender(new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY + var8, minecraft.thePlayer.posZ, false));
                     }
                  }
               }
            }
      }
   }

   public Step() {
      super("Step", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
      this.delaySetting = new Setting("Delay", this, 0.0, 0.0, 1000.0, 50.0);
      this.timerSetting = new Setting("Timer", this, true);
      this.stepHeights = new double[0];
   }
}
