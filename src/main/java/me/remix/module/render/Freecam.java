package me.remix.module.render;

import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.holder.EntityPhasedEventListener;
import me.remix.event.holder.EntityToggleableHolder;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.menu.GuiRemixMainMenu;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.util.Vec3;
import net.optifine.shaders.EntityToggleableHolderSubclassHt;
import net.optifine.shaders.EntityToggleableHolderSubclassHu;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Freecam extends ToggleableModule {
   public EntityOtherPlayerMP fakePlayer;
   private int fakeEntityId;
   private final Setting speedSetting = new Setting("Speed", this, 1.0, 1.0, 10.0, 1.0);
   private float savedYaw;
   private double savedPosY;
   private final Setting threeDimensionalSetting = new Setting("3D", this, true);
   private double savedPosX;
   private float savedPitch;
   private double savedPosZ;

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMoveInput(PhasedTripleDoubleState hA) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES) {
         minecraft.thePlayer.renderArmYaw += 500.0F;
         minecraft.thePlayer.renderArmPitch += 500.0F;
         minecraft.thePlayer.motionX = minecraft.thePlayer.motionY = minecraft.thePlayer.motionZ = 0.0;
         double var3 = this.speedSetting.getNumberValue();
         boolean var5 = this.threeDimensionalSetting.getBooleanValue();
         Vec3 var6 = minecraft.thePlayer.getLook(1.0F);
         double var7 = Math.sin(minecraft.thePlayer.rotationYaw * 3.141592653589793 / 180.0);
         double var9 = Math.cos(minecraft.thePlayer.rotationPitch * 3.141592653589793 / 90.0);
         double var11 = Math.cos(minecraft.thePlayer.rotationYaw * 3.141592653589793 / 180.0);
         if (var5) {
            if (minecraft.gameSettings.keyBindBack.isKeyDown()) {
               hA.setFirstValue(var6.xCoord * var3);
               hA.setThirdValue(var6.yCoord * var3);
               hA.setSecondValue(var6.zCoord * var3);
            }

            if (minecraft.gameSettings.keyBindSneak.isKeyDown()) {
               hA.setFirstValue(-var6.xCoord * var3);
               hA.setThirdValue(-var6.yCoord * var3);
               hA.setSecondValue(-var6.zCoord * var3);
            }

            if (!minecraft.gameSettings.keyBindBack.isKeyDown() && !minecraft.gameSettings.keyBindSneak.isKeyDown()) {
               hA.setThirdValue(0.0);
            }
         }

         label45: {
            if (!(minecraft.currentScreen instanceof GuiChat)) {
               if (Keyboard.isKeyDown(minecraft.gameSettings.keyBindJump.getKeyCode())) {
                  hA.setThirdValue(0.0);
                  hA.setThirdValue(minecraft.thePlayer.motionY + var3);
                  if (var2 != null) {
                     break label45;
                  }
               }

               if (Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())) {
                  hA.setThirdValue(0.0);
                  hA.setThirdValue(minecraft.thePlayer.motionY - var3);
                  if (var2 != null) {
                     break label45;
                  }
               }

               if (var5) {
                  break label45;
               }

               hA.setThirdValue(0.0);
               if (var2 != null) {
                  break label45;
               }
            }

            hA.setThirdValue(0.0);
         }

         hA.setFirstValue(hA.getSecondValue() + (minecraft.thePlayer.movementInput.moveStrafe * var11 - minecraft.thePlayer.movementInput.moveForward * var7));
         hA.setSecondValue(hA.getFirstValue() + (minecraft.thePlayer.movementInput.moveForward * var11 + minecraft.thePlayer.movementInput.moveStrafe * var7));
         minecraft.thePlayer.onGround = true;
         minecraft.thePlayer.distanceWalkedModified = 0.0F;
      }
   }

   @EventHandler(mc = EntityPhasedEventListener.class)
   public void onEntityViewRender(EntityPhasedEventListener hy) {
      hy.toggle();
   }

   public Freecam() {
      super("FreeCam", new CategoryPanelState(ClientModuleCategory.RENDER).withScrollOffset(37));
      this.setDisplayName("Free Cam");
   }

   @Override
   public void initializeModule() {
      super.initializeModule();
      if (minecraft.theWorld == null | minecraft.currentScreen instanceof GuiRemixMainMenu) {
         this.setEnabled(false);
      } else {
         this.savedPosX = minecraft.thePlayer.posX;
         this.savedPosY = minecraft.thePlayer.posY;
         this.savedPosZ = minecraft.thePlayer.posZ;
         this.savedYaw = minecraft.thePlayer.rotationYaw;
         this.savedPitch = minecraft.thePlayer.rotationPitch;
         this.fakePlayer = new EntityOtherPlayerMP(minecraft.theWorld, minecraft.thePlayer.getGameProfile());
         this.fakePlayer.setPositionAndRotation(this.savedPosX, this.savedPosY, this.savedPosZ, this.savedYaw, this.savedPitch);
         this.fakePlayer.rotationYawHead = minecraft.thePlayer.rotationYawHead;
         this.fakePlayer.inventory = minecraft.thePlayer.inventory;
         minecraft.theWorld.addEntityToWorld(-420, this.fakePlayer);
      }
   }

   @EventHandler(mc = EntityToggleableHolderSubclassHt.class)
   public void onEntityRenderState(EntityToggleableHolderSubclassHt ht) {
      ht.toggle();
   }

   @EventHandler(mc = EntityToggleableHolder.class)
   public void onRenderEntity(EntityToggleableHolder hv) {
      hv.setEnabled(hv.getEntity() == this.fakePlayer);
   }

   @EventHandler(mc = EntityToggleableHolderSubclassHu.class)
   public void onPostRenderEntity(EntityToggleableHolderSubclassHu hu) {
      hu.toggle();
   }

   @Override
   public void onToggle() {
      super.onToggle();
      if (minecraft.thePlayer != null) {
         if (minecraft.theWorld.getEntityByID(-420) == null) {
            return;
         }

         minecraft.thePlayer.setPositionAndRotation(this.savedPosX, this.savedPosY, this.savedPosZ, this.savedYaw, this.savedPitch);
         minecraft.theWorld.removeEntityFromWorld(-420);
         this.fakePlayer = null;
         minecraft.thePlayer.capabilities.isFlying = false;
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT) {
         Packet var2 = iq.getPacket();
         if (!(var2 instanceof C01PacketChatMessage) && !(var2 instanceof C00PacketKeepAlive)) {
            iq.toggle();
         }
      }
   }
}
