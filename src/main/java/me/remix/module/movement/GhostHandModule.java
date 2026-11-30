package me.remix.module.movement;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public final class GhostHandModule extends ToggleableModule {
   public GhostHandModule() {
      super("GhostHand", CategoryPanelState.create(ClientModuleCategory.MOVEMENT));
      this.setDisplayName("Ghost Hand");
   }

   public boolean isEnabled(Block lG) {
      return lG == Blocks.chest
         || lG == Blocks.trapped_chest
         || lG == Blocks.ender_chest
         || lG == Blocks.bedrock
         || lG == Blocks.furnace
         || lG == Blocks.enchanting_table
         || lG == Blocks.anvil;
   }
}
