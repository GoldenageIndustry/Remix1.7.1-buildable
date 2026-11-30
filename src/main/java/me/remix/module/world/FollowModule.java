package me.remix.module.world;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MovementUtils;
import me.remix.util.RotationUtils;
import me.remix.util.enums.OutlineRenderMode;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class FollowModule extends ToggleableModule {
   public BlockPos targetBlockPos;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhase(PositionPhasedEventListener hz) {
      OutlineRenderMode.isBox();
      float var3 = minecraft.thePlayer.rotationYaw;
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         if (this.targetBlockPos != null) {
            this.targetBlockPos = new BlockPos(this.targetBlockPos.getX(), minecraft.thePlayer.posY, this.targetBlockPos.getZ());
            if (minecraft.thePlayer.getDistanceSq(this.targetBlockPos) > 10.0) {
               minecraft.thePlayer.rotationYaw = RotationUtils.getRotationsToVec(new Vec3(this.targetBlockPos))[0];
               Vec3 var4 = MovementUtils.offsetByMovementYaw(minecraft.thePlayer.getPositionVector(), 4.5);
               minecraft.thePlayer.setPosition(var4.xCoord, var4.yCoord, var4.zCoord);
            } else {
               this.toggle();
            }
         } else {
            this.toggle();
         }
      }
   }

   @Override
   public void onToggle() {
      this.targetBlockPos = null;
      super.onToggle();
   }

   public FollowModule() {
      super("Follow", new CategoryPanelState(ClientModuleCategory.WORLD).withScrollOffset(41));
   }
}
