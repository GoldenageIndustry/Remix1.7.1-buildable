package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockObsidian;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class AntiTrap extends ToggleableModule {
   public AntiTrap() {
      super("AntiTrap", new CategoryPanelState(ClientModuleCategory.PLAYER).setVisible(true));
      this.setDisplayName("Anti Trap");
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionUpdate(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         EntityPlayerSP var3 = minecraft.thePlayer;
         BlockPos var4 = new BlockPos(var3);
         BlockPos var5 = var4.add(0.0, var3.getEyeHeight(), 0.0);
         Block var6 = minecraft.theWorld.getBlockState(var5).getBlock();
         if (var6 instanceof BlockObsidian || minecraft.thePlayer.isEntityInsideOpaqueBlock()) {
            Block var7 = minecraft.theWorld.getBlockState(var4).getBlock();
            boolean var8 = var7 instanceof BlockAir || var7 instanceof BlockLiquid;
            if (var8 && Math.abs(minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight() - var4.getY() - 1.0) <= 2.0) {
               var4 = var4.add(0, -1, 0);
               var7 = minecraft.theWorld.getBlockState(var4).getBlock();
               if (!(var7 instanceof BlockAir) && !(var7 instanceof BlockLiquid)) {
                  boolean var10 = false;
               } else {
                  boolean var8x = true;
               }
            }

            if (minecraft.playerController.clickBlock(var4, EnumFacing.UP)) {
               var3.swingItem();
            }

            hz.setCurrentX(90.0F);
         }
      }
   }
}
