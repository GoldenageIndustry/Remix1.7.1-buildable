package me.remix.module.render;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.DisablerProfile;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class BlockAnimation extends ToggleableModule {
   public final Setting offsetXSetting;
   public final Setting<DisablerProfile> modeSetting = new Setting<>("Mode", this, DisablerProfile.exhibition);
   public final Setting offsetYSetting;
   public final Setting offsetZSetting;

   public BlockAnimation() {
      super("BlockAnimation", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.offsetXSetting = new Setting("X", this, 0.18, -1.0, 1.0, 0.01);
      this.offsetYSetting = new Setting("Y", this, -0.05, -1.0, 1.0, 0.01);
      this.offsetZSetting = new Setting("Z", this, -0.09, -1.0, 1.0, 0.01);
      this.setDisplayName("Block Animation");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.isVisible()) {
         this.toggle();
      }
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }
}
