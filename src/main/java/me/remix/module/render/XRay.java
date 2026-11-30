package me.remix.module.render;

import java.util.ArrayList;
import java.util.List;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.potion.Potion;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class XRay extends ToggleableModule {
   public final Setting<Float> exposedSetting;
   private float pendingOpacity;
   public final Setting<Float> opacitySetting = new Setting<>("Opacity", this, 30.0, 0.0, 100.0, 1.0);
   public static final List<Block> XRAY_BLOCKS = new ArrayList<>();
   private float appliedOpacity;

   @Override
   public void initializeModule() {
      super.initializeModule();
      this.pendingOpacity = (float)this.opacitySetting.getNumberValue();
      this.appliedOpacity = (float)this.opacitySetting.getNumberValue();
      minecraft.renderChunksMany = false;
      minecraft.renderGlobal.loadRenderers();
   }

   public XRay() {
      super("Xray", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.exposedSetting = new Setting<>("Exposed", this, true);
      XRAY_BLOCKS.add(Blocks.gold_ore);
      XRAY_BLOCKS.add(Blocks.iron_ore);
      XRAY_BLOCKS.add(Blocks.coal_ore);
      XRAY_BLOCKS.add(Blocks.lapis_ore);
      XRAY_BLOCKS.add(Blocks.diamond_ore);
      XRAY_BLOCKS.add(Blocks.redstone_ore);
      XRAY_BLOCKS.add(Blocks.lit_redstone_ore);
      XRAY_BLOCKS.add(Blocks.tnt);
      XRAY_BLOCKS.add(Blocks.emerald_ore);
      XRAY_BLOCKS.add(Blocks.furnace);
      XRAY_BLOCKS.add(Blocks.lit_furnace);
      XRAY_BLOCKS.add(Blocks.diamond_block);
      XRAY_BLOCKS.add(Blocks.iron_block);
      XRAY_BLOCKS.add(Blocks.gold_block);
      XRAY_BLOCKS.add(Blocks.quartz_ore);
      XRAY_BLOCKS.add(Blocks.beacon);
      XRAY_BLOCKS.add(Blocks.mob_spawner);
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onWorldTick(UnusedMarkerInterfaceImpl lpt3) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (!minecraft.thePlayer.isPotionActive(Potion.nightVision)) {
         int var3 = 0;

         while (var3 < 16) {
            if (minecraft.theWorld.provider.getLightBrightnessTable()[var3] != 10.0F) {
               minecraft.theWorld.provider.getLightBrightnessTable()[var3] = 10.0F;
            }

            var3++;
            if (var2 == null) {
               break;
            }
         }
      }

      if (this.appliedOpacity != this.pendingOpacity) {
         minecraft.renderGlobal.loadRenderers();
         this.appliedOpacity = this.pendingOpacity;
      }

      this.pendingOpacity = (float)this.opacitySetting.getNumberValue();
   }

   @Override
   public void onToggle() {
      super.onToggle();
      minecraft.renderChunksMany = true;
      this.pendingOpacity = -1.0F;
      this.appliedOpacity = -1.0F;
      minecraft.renderGlobal.loadRenderers();
      if (minecraft.theWorld != null) {
         minecraft.theWorld.provider.registerWorld(minecraft.theWorld);
      }
   }

   public boolean isXrayBlock(Block lG) {
      return XRAY_BLOCKS.contains(lG);
   }
}
