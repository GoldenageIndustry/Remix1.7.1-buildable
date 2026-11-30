package me.remix.module.render;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.HudTheme;
import me.remix.util.enums.OutlineRenderMode;
import me.remix.util.enums.TrajectoryLineStyle;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class ClickGuiModule extends ToggleableModule {
   public final Setting<OutlineRenderMode> checkModeSetting = new Setting<>("CheckMode", this, OutlineRenderMode.lastValue);
   public final Setting iconSetting;
   public final Setting<TrajectoryLineStyle> optionsSetting;
   public final Setting statusBarSetting;
   public final Setting<HudTheme> backgroundSetting;

   public ClickGuiModule() {
      super("ClickGui", new CategoryPanelState(ClientModuleCategory.RENDER).withScrollOffset(54));
      OutlineRenderMode.isInitialized();
      this.backgroundSetting = new Setting<>("Background", this, HudTheme.COLORFUL);
      this.optionsSetting = new Setting<>("Options", this, TrajectoryLineStyle.ENUM_VALUES);
      this.iconSetting = new Setting("Icon", this, true);
      this.statusBarSetting = new Setting("StatusBar", this, true);
      this.setDisplayName("Click gui");
   }

   @Override
   public void initializeModule() {
      super.initializeModule();
      minecraft.displayGuiScreen(RemixClientBootstrap.clickGuiScreen);
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.isVisible()) {
         this.toggle();
      }
   }
}
