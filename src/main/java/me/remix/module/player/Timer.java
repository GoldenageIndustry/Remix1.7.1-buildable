package me.remix.module.player;

import me.remix.alt.ProxyServerEntry;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.movement.PlayerMovementCalculator;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Timer extends ToggleableModule {
   private Setting timerSpeedSetting = new Setting("Timer", this, 1.5, 0.1, 10.0, 0.1);
   private Setting whileMovingSetting = new Setting("WhileMoving", this, false);

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onTimerUpdate(UnusedMarkerInterfaceImpl lpt3) {
      ProxyServerEntry.f();
      boolean var3 = this.whileMovingSetting.getBooleanValue();
      boolean var4 = PlayerMovementCalculator.isEntityMoving(minecraft.thePlayer, 0.1);
      if (!var3 || var4) {
         minecraft.timer.timerSpeed = (float)this.timerSpeedSetting.getNumberValue();
      }

      minecraft.timer.timerSpeed = 1.0F;
   }

   @Override
   public String getSuffix() {
      return String.valueOf(this.timerSpeedSetting.getNumberValue());
   }

   @Override
   public void onToggle() {
      super.onToggle();
      minecraft.timer.timerSpeed = 1.0F;
   }

   public Timer() {
      super("Timer", CategoryPanelState.create(ClientModuleCategory.PLAYER));
   }
}
