package me.remix.module.player;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientBootstrap;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.holder.InputPacketHolder;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InputButtonType;
import me.remix.util.enums.SwingBypassMode;
import me.remix.util.enumval.BlinkModeOrdinalLookup;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class FakeHacker extends ToggleableModule {
   private float[] cachedRotation;
   public String statusText;
   private final Setting knockbackSetting;
   private final Setting damageSetting;
   public EntityPlayer previousTarget;
   private final Setting<SwingBypassMode> swingBypassModeSetting = new Setting<>("Type", this, SwingBypassMode.SNEAK);
   private final Deque<S14PacketEntity> queuedMovePackets;
   private boolean rotationReleased;
   private final Setting attackMeOnlySetting;
   public EntityPlayer targetPlayer;
   private final Setting instructionsSetting = new Setting("Instructions", this, true);

   private void rotateTargetTowardEntity(EntityLivingBase iC1, EntityLivingBase iC2, float float3, float float4) {
      double var5 = iC2.posX - iC1.posX;
      double var7 = iC2.posZ - iC1.posZ;
      double var9 = iC2.posY + iC2.getEyeHeight() - (iC1.posY + iC1.getEyeHeight());
      double var11 = MathHelper.sqrt_double(var5 * var5 + var7 * var7);
      float var13 = (float)(Math.atan2(var7, var5) * 180.0 / 3.141592653589793) - 90.0F;
      float var14 = this.limitAngleChange(iC1.rotationYaw, var13, float3);
      float var15 = (float)(-(Math.atan2(var9, var11) * 180.0 / 3.141592653589793));
      iC1.rotationYaw = var14;
      iC1.rotationYawHead = var14;
      iC1.rotationPitch = this.limitAngleChange(iC1.rotationPitch, var15, float4);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   private void onDirectionalPacket(DirectionalPacketEntry iq) {
      ProxyServerEntry.isInitialized();
      Packet var3 = iq.getPacket();
      if (this.targetPlayer != null) {
         SwingBypassMode var4 = this.swingBypassModeSetting.getModeValue();
         if (var3 instanceof S14PacketEntity) {
            S14PacketEntity var5 = (S14PacketEntity)iq.getPacket();
            if (var5.getEntityId() == this.targetPlayer.getEntityId()) {
               switch (BlinkModeOrdinalLookup.ORDINAL_LOOKUP[var4.ordinal()]) {
                  case 2:
                  case 3:
                     this.cachedRotation = new float[]{var5.yaw, var5.pitch};
                  case 1:
                     if (!this.rotationReleased) {
                        this.queuedMovePackets.add(var5);
                        iq.toggle();
                     }

                     this.restoreTargetRotation(this.targetPlayer);
                     this.rotationReleased = false;
               }
            }
         }

         if (var3 instanceof S0BPacketAnimation) {
            S0BPacketAnimation var6 = (S0BPacketAnimation)iq.getPacket();
            if (var4 == SwingBypassMode.BLINK && var6.getAnimationType() == this.targetPlayer.getEntityId()) {
               iq.toggle();
            }
         }
      }
   }

   private double getDistanceToTarget(EntityLivingBase iC) {
      return iC.getDistanceToEntity(this.targetPlayer);
   }

   @Override
   public String getSuffix() {
      return this.statusText;
   }

   public void setTargetPlayer(EntityPlayer iu) {
      this.previousTarget = this.targetPlayer;
      if (this.previousTarget != null) {
         this.restoreTargetRotation(this.previousTarget);
      }

      this.targetPlayer = iu;
   }

   private float limitAngleChange(float float1, float float2, float float3) {
      float var4 = MathHelper.wrapAngleTo180_float(float2 - float1);
      if (var4 > float3) {
         var4 = float3;
      }

      if (var4 < -float3) {
         var4 = -float3;
      }

      return float1 + var4;
   }

   @Override
   public void initializeModule() {
      super.initializeModule();
      this.rotationReleased = false;
      this.statusText = "Searching...";
      this.queuedMovePackets.clear();
      GuiNewChat var1 = minecraft.ingameGUI.getChatGUI();
      if (var1 != null && RemixClientBootstrap.commandManager != null && this.instructionsSetting.getBooleanValue()) {
         CommandManager.logError("To select your target either use .fh comamnd or right click over them");
      }
   }

   @Override
   public void onToggle() {
      super.onToggle();
      this.rotationReleased = true;
      this.statusText = "Searching...";
      if (this.targetPlayer != null) {
         this.restoreTargetRotation(this.targetPlayer);
         this.targetPlayer = null;
      }
   }

   @EventHandler(mc = InputPacketHolder.class)
   public void onInputPacket(InputPacketHolder im) {
      ProxyServerEntry.isInitialized();
      InputButtonType var3 = im.getInputButtonType();
      if (var3 == InputButtonType.ENUM_3) {
         MovingObjectPosition var4 = minecraft.objectMouseOver;
         Entity var5 = var4.entityHit;
         if (var4.typeOfHit == MovingObjectType.ENTITY && var5 instanceof EntityPlayer) {
            if (this.targetPlayer == null) {
               this.setTargetPlayer((EntityPlayer)var5);
               if (!this.instructionsSetting.getBooleanValue()) {
                  return;
               }

               CommandManager.logError("Target set to: " + this.targetPlayer.getName() + ". To unselect, click the player again");
            }

            if (this.targetPlayer == var5) {
               this.targetPlayer = null;
               if (!this.instructionsSetting.getBooleanValue()) {
                  return;
               }

               CommandManager.logError("Target unselected");
            }

            this.setTargetPlayer((EntityPlayer)var5);
            if (this.instructionsSetting.getBooleanValue()) {
               CommandManager.logError("Target set from \"" + this.previousTarget.getName() + "\" to \"" + this.targetPlayer.getName() + "\"");
            }
         }
      }
   }

   public FakeHacker() {
      super("FakeHacker", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      this.damageSetting = new Setting("Damage", this, false);
      this.knockbackSetting = new Setting("Knockback", this, false);
      this.attackMeOnlySetting = new Setting("AttackMeOnly", this, false);
      this.queuedMovePackets = new ArrayDeque<>();
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (this.targetPlayer != null && hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         this.statusText = this.targetPlayer.getName();
         switch (BlinkModeOrdinalLookup.ORDINAL_LOOKUP[this.swingBypassModeSetting.getModeValue().ordinal()]) {
            case 4:
               this.targetPlayer.setSneaking(true);
            case 1:
               if (this.rotationReleased || !this.stopwatch.hasElapsed(500L)) {
                  break;
               }

               this.rotationReleased = true;
               this.stopwatch.reset();
            case 2:
               this.targetPlayer.rotationPitch = -180.0F;
            case 3:
               EntityLivingBase var3 = minecraft.thePlayer;
               if (!this.attackMeOnlySetting.getBooleanValue()) {
                  ArrayList var4 = new ArrayList();

                  for (Entity var6 : minecraft.theWorld.loadedEntityList) {
                     if (var6 instanceof EntityLivingBase) {
                        EntityLivingBase var7 = (EntityLivingBase)var6;
                        if (var7 instanceof EntityPlayer
                           && var7 != this.targetPlayer
                           && !var7.isDead
                           && var7 != minecraft.thePlayer
                           && var3.getDistanceToEntity(this.targetPlayer) < 4.5) {
                           var4.add(var7);
                        }
                     }
                  }

                  var4.sort(Comparator.comparingDouble(this::getDistanceToTarget));
                  var3 = var4.isEmpty() ? null : (EntityLivingBase)var4.get(0);
               }

               if (var3 != null && var3.getDistanceToEntity(this.targetPlayer) < 4.5) {
                  this.rotateTargetTowardEntity(this.targetPlayer, var3, 10.0F, 10.0F);
                  this.targetPlayer.swingItem();
                  if (!minecraft.playerController.isInCreativeMode() && this.damageSetting.getBooleanValue() && var3 instanceof EntityPlayerSP) {
                     long var9 = 9049817473846909387L;
                     if (this.stopwatch.hasElapsed(500L)) {
                        float var8 = minecraft.thePlayer.getHealth();
                        if (Math.round(var8) > 2) {
                           if (this.knockbackSetting.getBooleanValue()) {
                              minecraft.thePlayer
                                 .addVelocity(
                                    -MathHelper.sin(this.targetPlayer.rotationYaw * 3.1415927F / 180.0F) * 0.5F,
                                    0.1,
                                    MathHelper.cos(this.targetPlayer.rotationYaw * 3.1415927F / 180.0F) * 0.5F
                                 );
                           }

                           minecraft.thePlayer.performHurtAnimation();
                           minecraft.thePlayer.setHealth(minecraft.thePlayer.getHealth() - 1.0F);
                        }

                        this.stopwatch.reset();
                     }
                  }
               }
         }
      }
   }

   private void restoreTargetRotation(EntityPlayer iu) {
      switch (BlinkModeOrdinalLookup.ORDINAL_LOOKUP[this.swingBypassModeSetting.getModeValue().ordinal()]) {
         case 1:
            if (this.queuedMovePackets.isEmpty()) {
               break;
            }

            minecraft.theWorld.sendQueue.handleEntityMovement(this.queuedMovePackets.poll());
         case 2:
         case 3:
            if (this.cachedRotation == null) {
               break;
            }

            iu.rotationYaw = this.cachedRotation[0];
            iu.rotationYawHead = this.cachedRotation[0];
            iu.rotationPitch = this.cachedRotation[1];
         case 4:
            iu.setSneaking(false);
      }
   }
}
