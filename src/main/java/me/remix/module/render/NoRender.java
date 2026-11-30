package me.remix.module.render;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;

public final class NoRender extends ToggleableModule {
   public final Setting signSetting;
   public final Setting hologramSetting = new Setting("Hologram", this, true);
   public final Setting particlesSetting = new Setting("Particles", this, true);
   public final Setting tntSetting = new Setting("TNT", this, true);

   public NoRender() {
      super("NoRender", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.signSetting = new Setting("Sign", this, true);
      this.setDisplayName("No Render");
   }
}
