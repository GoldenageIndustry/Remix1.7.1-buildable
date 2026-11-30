package me.remix.module.combat;

import me.remix.event.EventHandler;
import me.remix.event.holder.EntityToggleableHolder;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.optifine.shaders.EntityToggleableHolderSubclassHu;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Velocity extends ToggleableModule {
   private boolean velocityReceived;
   private final Setting entitiesSetting;
   private final Setting explosionsSetting;
   private final Setting reverseSetting;
   private final Setting waterSetting;
   private boolean awaitingPositionCorrection;
   private final Setting<me.remix.util.enums.CriticalsMode> modeSetting = new Setting<>("Mode", this, me.remix.util.enums.CriticalsMode.NORMAL);
   private final Setting verticalSetting;
   private final Setting horizontalSetting = new Setting("Horizontal", this, 50.0, 0.0, 200.0, 1.0);

   @EventHandler(mc = EntityToggleableHolder.class)
   public void onEntityVelocity(EntityToggleableHolder hv) {
      if (this.waterSetting.getBooleanValue() && hv.getEntity() instanceof EntityPlayerSP) {
         hv.toggle();
      }
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.modeSetting.getModeValue() == me.remix.util.enums.CriticalsMode.AAC && minecraft.thePlayer.hurtTime == 6 && !minecraft.thePlayer.onGround) {
         minecraft.thePlayer.motionX *= -0.475;
         minecraft.thePlayer.motionY *= 0.9;
         minecraft.thePlayer.motionZ *= -0.475;
      }
   }

   public Velocity() {
      super("Velocity", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.verticalSetting = new Setting("Vertical", this, 50.0, 0.0, 200.0, 1.0);
      this.explosionsSetting = new Setting("Explosions", this, true);
      this.reverseSetting = new Setting("Reverse", this, false);
      this.waterSetting = new Setting("Water", this, false);
      this.entitiesSetting = new Setting("Entities", this, false);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      PacketDirection var3 = iq.getPacketDirection();
      Packet var4 = iq.getPacket();
      me.remix.util.enums.CriticalsMode var5 = this.modeSetting.getModeValue();
      if (var5 == me.remix.util.enums.CriticalsMode.FLAG) {
         if (var3 == PacketDirection.SENT) {
            if (var4 instanceof C03PacketPlayer && this.velocityReceived) {
               C03PacketPlayer var6 = (C03PacketPlayer)var4;
               iq.setPacket(new C04PacketPlayerPosition(var6.getPositionX(), var6.getPositionY() - 0.006000000052154064, var6.getPositionZ(), false));
               this.velocityReceived = false;
               this.awaitingPositionCorrection = true;
            }
         } else if (var3 == PacketDirection.RECEIVED
            && var4 instanceof S08PacketPlayerPosLook
            && minecraft.thePlayer != null
            && this.awaitingPositionCorrection) {
            S08PacketPlayerPosLook var13 = (S08PacketPlayerPosLook)var4;
            if (minecraft.thePlayer.getDistance(var13.getX(), var13.getY(), var13.getZ()) <= 10.0) {
               this.onKeyInput(new C06PacketPlayerPosLook(var13.getX(), var13.getY(), var13.getZ(), var13.yaw, var13.pitch, false));
               iq.setEnabled(true);
               this.awaitingPositionCorrection = false;
            }
         }
      }

      if ((var5 == me.remix.util.enums.CriticalsMode.NORMAL || var5 == me.remix.util.enums.CriticalsMode.FLAG) && var3 == PacketDirection.RECEIVED) {
         if (minecraft.thePlayer == null || minecraft.theWorld == null) {
            return;
         }

         boolean var14 = var4 instanceof S27PacketExplosion;
         if (!var14 && !(var4 instanceof S12PacketEntityVelocity)) {
            return;
         }

         boolean var7 = this.reverseSetting.getBooleanValue();
         double var8 = this.horizontalSetting.getNumberValue() / 100.0 * (var7 ? -1 : 1);
         double var10 = var7 ? 1.0 : this.verticalSetting.getNumberValue() / 100.0;
         if (var8 == 0.0 && var10 == 0.0) {
            if (var14) {
               iq.setEnabled(true);
               this.velocityReceived = true;
            } else {
               S12PacketEntityVelocity var16 = (S12PacketEntityVelocity)var4;
               if (minecraft.theWorld.getEntityByID(var16.getEntityID()) == minecraft.thePlayer) {
                  iq.setEnabled(true);
                  this.velocityReceived = true;
               }
            }
         } else if (var14) {
            if (this.explosionsSetting.getBooleanValue()) {
               S27PacketExplosion var12 = (S27PacketExplosion)var4;
               var12.getMotionX((int)(var12.func_149149_c() * var8));
               var12.getMotionY((int)(var12.func_149147_e() * var8));
               var12.getMotionZ((int)(var12.func_149144_d() * var10));
               this.velocityReceived = true;
            }
         } else {
            S12PacketEntityVelocity var15 = (S12PacketEntityVelocity)var4;
            if (minecraft.theWorld.getEntityByID(var15.getEntityID()) == minecraft.thePlayer) {
               var15.setMotionX((int)(var15.getMotionX() * var8));
               var15.setMotionZ((int)(var15.getMotionZ() * var8));
               var15.setMotionY((int)(var15.getMotionY() * var10));
               this.velocityReceived = true;
            }
         }
      }
   }

   @EventHandler(mc = EntityToggleableHolderSubclassHu.class)
   public void onExplosionVelocity(EntityToggleableHolderSubclassHu hu) {
      if (this.entitiesSetting.getBooleanValue()) {
         hu.toggle();
      }
   }
}
