package me.remix.module.player;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.render.Rotation;
import me.remix.module.world.HoleFillRotationMode;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MathUtils;
import me.remix.util.enumval.EnumOrdinalMap;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class Derp extends ToggleableModule {
   private final Setting<HoleFillRotationMode> modeSetting = new Setting<>("Mode", this, HoleFillRotationMode.RANDOM);
   private final Setting skinBlinkSetting;
   private final Setting headlessSetting;
   private final Setting speedSetting = new Setting("Speed", this, 5.0, 1.0, 180.0, 1.0);
   private final Setting headRotationSetting = new Setting("Head", this, true);
   private final Setting sneakSetting;
   private float spinYaw;

   public Derp() {
      super("Derp", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.skinBlinkSetting = new Setting("SkinBlink", this, true);
      this.headlessSetting = new Setting("Headless", this, true);
      this.sneakSetting = new Setting("Sneak", this, true);
   }

   @Override
   public void onToggle() {
      super.onToggle();
      this.spinYaw = 0.0F;
      if (this.sneakSetting.getBooleanValue()) {
         this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.STOP_SNEAKING));
      }
   }

   @EventHandler(mc = PositionPhasedEventListener.class, afS = EventPriority.LOWEST)
   public void onPositionPhased(PositionPhasedEventListener hz) {
      Rotation var3 = RemixClientBootstrap.moduleManager.rotation;
      switch (EnumOrdinalMap.PRE_POST_ORDINALS[hz.getEventPhase().ordinal()]) {
         case 1:
            if (this.skinBlinkSetting.getBooleanValue()) {
               minecraft.gameSettings.setModelPartEnabled(EnumPlayerModelParts.HAT, MathUtils.RANDOM.nextBoolean());
               minecraft.gameSettings.setModelPartEnabled(EnumPlayerModelParts.JACKET, MathUtils.RANDOM.nextBoolean());
               minecraft.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_PANTS_LEG, MathUtils.RANDOM.nextBoolean());
               minecraft.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_PANTS_LEG, MathUtils.RANDOM.nextBoolean());
               minecraft.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_SLEEVE, MathUtils.RANDOM.nextBoolean());
               minecraft.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_SLEEVE, MathUtils.RANDOM.nextBoolean());
            }

            if (this.headRotationSetting.getBooleanValue()) {
               switch (EnumOrdinalMap.RANDOM_ROTATE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
                  case 1:
                     hz.currentX = minecraft.thePlayer.rotationYaw
                        + MathHelper.wrapAngleTo180_float(MathUtils.randomBetween(-180.0F, 180.0F) - minecraft.thePlayer.rotationYaw);
                     hz.currentY = MathUtils.randomBetween(-90.0F, 90.0F);
                     break;
                  case 2:
                     hz.currentX = hz.currentX + this.spinYaw;
                     hz.currentY = 0.0F;
                     this.spinYaw = (float)(this.spinYaw + this.speedSetting.getNumberValue());
               }
            }

            if (this.headlessSetting.getBooleanValue()) {
               hz.currentY = 180.0F;
            }

            if (this.sneakSetting.getBooleanValue() && var3.sneaking) {
               this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.STOP_SNEAKING));
               var3.sneaking = true;
            } else {
               var3.sneaking = false;
            }
            break;
         case 2:
            if (this.sneakSetting.getBooleanValue() && minecraft.thePlayer.ticksExisted % 2 == 0) {
               this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.START_SNEAKING));
               var3.sneaking = true;
            } else {
               var3.sneaking = false;
            }
      }
   }
}
