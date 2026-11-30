package me.remix.module.movement;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MovementUtils;
import me.remix.util.block.BlockCollisionEntry;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.optifine.shaders.EntityToggleableHolderSubclassHt;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class NoClip extends ToggleableModule {
   private Setting speedSetting = new Setting("Speed", this, 1.0, 1.0, 5.0, 1.0);
   private Setting controlSetting = new Setting("Control", this, true);
   private int collisionTicks;
   private Setting infiniteSetting = new Setting("Infinite", this, true);

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhase(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.POST) {
         boolean var2 = MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox());
         this.collisionTicks = !var2 && !minecraft.thePlayer.isSneaking() ? 0 : this.collisionTicks + 1;
         if (this.infiniteSetting.getBooleanValue() && minecraft.thePlayer != null && this.collisionTicks > 4 && this.collisionTicks < 12) {
            minecraft.getNetHandler()
               .addToSendQueue(
                  new C04PacketPlayerPosition(
                     minecraft.thePlayer.posX + 2.147483647E9, minecraft.thePlayer.posZ + 2.147483647E9, minecraft.thePlayer.posZ + 2.147483647E9, true
                  )
               );
         }
      }
   }

   @EventHandler(mc = EntityToggleableHolderSubclassHt.class)
   public void onEntityToggle(EntityToggleableHolderSubclassHt ht) {
      ht.setEnabled(true);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED
         && this.infiniteSetting.getBooleanValue()
         && minecraft.thePlayer != null
         && iq.getPacket() instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook var2 = (S08PacketPlayerPosLook)iq.getPacket();
         if (this.collisionTicks > 0 && this.collisionTicks < 15) {
            this.onRender(new C06PacketPlayerPosLook(var2.getX(), var2.getY(), var2.getZ(), var2.yaw, var2.pitch, true));
            iq.setEnabled(true);
         }
      }
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMovementInput(PhasedTripleDoubleState hA) {
      boolean var3 = MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox());
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES && this.controlSetting.getBooleanValue() && (var3 || minecraft.thePlayer.isSneaking())) {
         double var4 = this.speedSetting.getNumberValue();
         minecraft.thePlayer.motionX = minecraft.thePlayer.motionY = minecraft.thePlayer.motionZ = 0.0;
         minecraft.thePlayer.noClip = true;
         if (!(minecraft.currentScreen instanceof GuiChat)) {
            if (Keyboard.isKeyDown(minecraft.gameSettings.keyBindJump.getKeyCode())) {
               hA.setThirdValue(minecraft.thePlayer.motionY + var4 / 5.0);
            } else if (Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())) {
               hA.setThirdValue(minecraft.thePlayer.motionY - var4 / 5.0);
            } else {
               hA.setThirdValue(0.0);
            }
         } else {
            hA.setThirdValue(0.0);
         }

         if (PlayerMovementCalculator.isSprinting()) {
            PlayerMovementCalculator.setMotionValues(hA, PlayerMovementCalculator.getBaseMovementSpeedWithPotion() * var4);
         }

         minecraft.thePlayer.distanceWalkedModified = 0.0F;
         minecraft.thePlayer.onGround = true;
      }
   }

   public NoClip() {
      super("NoClip", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("No Clip");
   }

   @EventHandler(mc = BlockCollisionEntry.class)
   public void onBlockCollision(BlockCollisionEntry lpT2) {
      boolean var2 = MovementUtils.intersectsSolidBlock(minecraft.thePlayer.getEntityBoundingBox());
      if (var2 || minecraft.thePlayer.isSneaking()) {
         lpT2.setBoundingBox(null);
      }
   }
}
