package me.remix.module.render;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import org.lwjgl.opengl.GL11;

public final class CaveFinderModule extends ToggleableModule {
   @Override
   public void initializeModule() {
      super.initializeModule();
      minecraft.renderGlobal.loadRenderers();
   }

   public void enableFrontFaceCulling() {
      GL11.glCullFace(1028);
   }

   public CaveFinderModule() {
      super("CaveFinder", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.setDisplayName("Cave Finder");
   }

   public void enableBackFaceCulling() {
      GL11.glCullFace(1029);
   }

   @Override
   public void onToggle() {
      super.onToggle();
      minecraft.renderGlobal.loadRenderers();
   }
}
