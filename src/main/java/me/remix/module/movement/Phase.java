package me.remix.module.movement;

import me.remix.event.EventHandler;
import me.remix.event.holder.InputPacketHolder;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.font.FontPackType;
import me.remix.util.InputButtonType;
import me.remix.util.MovementUtils;
import me.remix.util.block.BlockCollisionEntry;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.Vec3;
import net.optifine.shaders.EntityToggleableHolderSubclassHt;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Phase extends ToggleableModule {
   private final Setting infiniteSetting;
   private final Setting<FontPackType> modeSetting = new Setting<>("Mode", this, FontPackType.NORMAL);
   private final Setting distanceSetting = new Setting("Distance", this, 1.6, 0.0, 2.0, 0.1);
   private final Setting cancelSneakSetting;

   @EventHandler(mc = BlockCollisionEntry.class)
   public void onBlockCollision(BlockCollisionEntry lpT2) {
      if (MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox()) && minecraft.gameSettings.keyBindJump.pressed
         || !MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox())
            && lpT2.getBoundingBox() != null
            && lpT2.getBoundingBox().maxY > minecraft.thePlayer.boundingBox.minY
            && Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())) {
         lpT2.setBoundingBox(null);
      }
   }

   @EventHandler(mc = InputPacketHolder.class)
   public void onInput(InputPacketHolder im) {
      if (this.cancelSneakSetting.getBooleanValue()
         && im.getInputButtonType() == InputButtonType.ENUM_2
         && minecraft.inGameHasFocus
         && im.getButtonCode() == minecraft.gameSettings.keyBindCommand.getKeyCode()
         && minecraft.thePlayer.isCollidedHorizontally) {
         minecraft.gameSettings.keyBindCommand.pressed = false;
      }
   }

   @EventHandler(mc = EntityToggleableHolderSubclassHt.class)
   public void onEntityToggle(EntityToggleableHolderSubclassHt ht) {
      ht.setEnabled(true);
   }

   public Phase() {
      super("Phase", CategoryPanelState.create(ClientModuleCategory.MOVEMENT));
      this.infiniteSetting = new Setting("Infinite", this, true);
      this.cancelSneakSetting = new Setting("CancelSneak", this, true);
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.cancelSneakSetting.getBooleanValue() && MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox())) {
         minecraft.gameSettings.keyBindCommand.pressed = false;
      }

      if (this.modeSetting.getModeValue() == FontPackType.FAITHFUL
         && MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox())
         && Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())
         && PlayerMovementCalculator.isSprinting()) {
         Vec3 var2 = MovementUtils.offsetByMovementYaw(minecraft.thePlayer.getPositionVector(), this.distanceSetting.getNumberValue());
         minecraft.thePlayer.setPosition(var2.xCoord, var2.yCoord, var2.zCoord);
         if (this.infiniteSetting.getBooleanValue()) {
            this.onKeyInput(new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ, true));
            this.onKeyInput(
               new C04PacketPlayerPosition(
                  minecraft.thePlayer.posX + 2.147483647E9, minecraft.thePlayer.posY + 2.147483647E9, minecraft.thePlayer.posZ + 2.147483647E9, true
               )
            );
         }
      }
   }
}
