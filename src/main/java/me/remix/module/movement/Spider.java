package me.remix.module.movement;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.block.BlockCollisionEntry;
import me.remix.util.enums.BlockUpdateStrategy;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Spider extends ToggleableModule {
   private final Setting getInsideSetting = new Setting("GetInside", this, false);
   private boolean collidedHorizontally;

   @EventHandler(mc = BlockCollisionEntry.class)
   public void onBlockCollision(BlockCollisionEntry lpT2) {
      AxisAlignedBB var2 = lpT2.getBoundingBox();
      if (this.getInsideSetting.getBooleanValue() && var2 != null && var2.maxY > minecraft.thePlayer.posY) {
         lpT2.setBoundingBox(var2.contract(1.0E-10, 0.0, 1.0E-10));
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var3 = minecraft.thePlayer;
      if (var3.isCollidedHorizontally) {
         if (this.getInsideSetting.getBooleanValue()) {
            if (var3.onGround) {
               var3.jump();
            }
         } else if (var3.motionY <= 0.0) {
            var3.motionY = 0.36815;
         }
      }
   }

   public Spider() {
      super("Spider", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onPhasedState(PhasedTripleDoubleState hA) {
   }
}
