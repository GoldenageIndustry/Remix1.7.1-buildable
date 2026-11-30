package me.remix.module.movement;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.client.entity.EntityPlayerSP;
import xyz.vladymyr.velix.util.BooleanValueHolder;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Sprint extends ToggleableModule {
   public final Setting multiJumpSetting;
   public final Setting keepSprintSetting;
   public final Setting multiplierSetting = new Setting("Multiplier", this, 1.0, 1.0, 3.0, 0.2);
   private final Setting multiSprintSetting;

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMotion(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES
         && this.canSprint()
         && !minecraft.thePlayer.isWet()
         && RemixClientBootstrap.moduleManager.freecam.isRunning()
         && RemixClientBootstrap.moduleManager.flight.isRunning()
         && RemixClientBootstrap.moduleManager.speed.isRunning()) {
         double var2 = this.multiplierSetting.getNumberValue();
         hA.setFirstValue(hA.getSecondValue() * var2);
         hA.setSecondValue(hA.getFirstValue() * var2);
      }
   }

   public Sprint() {
      super("Sprint", new CategoryPanelState(ClientModuleCategory.HIDDEN).setVisible(false));
      this.multiJumpSetting = new Setting("MultiJump", this, true);
      this.multiSprintSetting = new Setting("MultiSprint", this, true);
      this.keepSprintSetting = new Setting("KeepSprint", this, false);
   }

   private boolean canSprint() {
      EntityPlayerSP var1 = minecraft.thePlayer;
      NoSlow var2 = RemixClientBootstrap.moduleManager.noSlow;
      return var1 == null
         ? false
         : !var1.isCollidedHorizontally
            && var1.getFoodStats().getFoodLevel() > 5
            && (!var1.isUsingItem() || var2 != null && var2.isVisible())
            && (
               var1.movementInput != null && var1.movementInput.moveForward > 0.0F
                  || this.multiSprintSetting.getBooleanValue() && PlayerMovementCalculator.isSprinting()
            )
            && !var1.isSneaking();
   }

   @EventHandler(mc = BooleanValueHolder.class)
   public void onSprintCheck(BooleanValueHolder lPT2) {
      lPT2.setValue(this.canSprint());
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      minecraft.thePlayer.setSprinting(this.canSprint());
   }
}
