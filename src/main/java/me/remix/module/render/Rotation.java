package me.remix.module.render;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.EventPriority;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.render.EntityRenderPosition;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class Rotation extends ToggleableModule {
   public boolean firstPersonFlag;
   public float previousYaw;
   public float currentYaw;
   public float currentPitch;
   private Setting lockViewSetting = new Setting("LockView", this, false);
   public float previousPitch;
   public boolean sneaking;

   public Rotation() {
      super("Rotation", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.setDisplayName("Server Side Rotation");
   }

   @EventHandler(mc = PositionPhasedEventListener.class, afS = EventPriority.HIGHEST)
   public void onPreMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         this.previousYaw = hz.getPreviousX();
         this.currentYaw = hz.getCurrentX();
         this.currentPitch = hz.getCurrentY();
         this.previousPitch = hz.getPreviousY();
         this.sneaking = minecraft.thePlayer.isSneaking();
         this.firstPersonFlag = minecraft.thePlayer.isUsingItem() || minecraft.getItemRenderer().renderHandActive;
         if (this.lockViewSetting.getBooleanValue()) {
            minecraft.thePlayer.rotationYaw = this.previousYaw;
            minecraft.thePlayer.rotationPitch = this.currentYaw;
         }
      }
   }

   @EventHandler(mc = EntityRenderPosition.class)
   public void onEntityRenderPosition(EntityRenderPosition lPt2) {
      if (lPt2.getEntity() == minecraft.getRenderViewEntity()) {
         lPt2.setEyeHeight(this.previousYaw);
         lPt2.setZ(this.currentPitch);
         lPt2.setYaw(this.previousYaw);
         lPt2.setX(this.currentPitch);
         lPt2.setPitch(this.currentYaw);
         lPt2.setY(this.previousPitch);
         lPt2.setThirdFlag(this.sneaking || minecraft.thePlayer.isSneaking());
         lPt2.setFirstFlag(this.firstPersonFlag);
      }
   }
}
