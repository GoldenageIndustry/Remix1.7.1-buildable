package me.remix.module.movement;

import java.util.LinkedList;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.misc.ChatBypassMode;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MovementUtils;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.inventory.Container;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class LongJump extends ToggleableModule {
   private boolean boostTriggered;
   private boolean jumpStarted;
   private Setting<ChatBypassMode> modeSetting = new Setting<>("Mode", this, ChatBypassMode.MINEPLEX2);
   private double currentMotion;
   private Setting boostSetting = new Setting("Boost", this, 3.3, 1.0, 9.0, 0.1);
   private Setting autoDisableSetting;
   private int emptyHotbarSlot;
   private double targetMotion;
   private double previousMotion;
   private Setting incrementSpeedSetting = new Setting("IncrementSpeed", this, 0.15, 0.05, 1.0, 0.05);
   private boolean wasJumping;

   public LongJump() {
      super("LongJump", new CategoryPanelState(ClientModuleCategory.HIDDEN).withScrollOffset(44));
      this.autoDisableSetting = new Setting("AutoDisable", this, false);
      this.setDisplayName("Long Jump");
   }

   @Override
   public void initializeModule() {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var2 = minecraft.thePlayer;
      if (var2 != null) {
         switch (me.remix.util.enumval.ScaffoldModeOrdinalMap.SERVER_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
            case 1:
               float var3 = 0.0F;

               for (float var4 = MovementUtils.getJumpHeight(); var3 < var4; var3 = (float)(var3 + 0.06249)) {
                  this.onKeyInput(new C04PacketPlayerPosition(var2.posX, var2.posY + 0.0625 - 1.0E-5, var2.posZ, false));
                  this.onKeyInput(new C04PacketPlayerPosition(var2.posX, var2.posY, var2.posZ, false));
               }

               this.onKeyInput(new C04PacketPlayerPosition(var2.posX, var2.posY, var2.posZ, true));
               break;
            case 2:
               Container var5 = var2.inventoryContainer;

               for (int var6 = 8; var6 > 0; var6--) {
                  if (var5.getSlot(36 + var6).getStack() == null) {
                     this.onKeyInput(new C09PacketHeldItemChange(this.emptyHotbarSlot = var6));
                     break;
                  }
               }
         }
      }

      this.currentMotion = this.targetMotion = this.previousMotion = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
      this.wasJumping = this.boostTriggered = this.jumpStarted = false;
      super.initializeModule();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      EntityPlayerSP var2 = minecraft.thePlayer;
      double var3 = var2.posX - var2.prevPosX;
      double var5 = var2.posZ - var2.prevPosZ;
      this.currentMotion = MathHelper.sqrt_double(var3 * var3 + var5 * var5);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED
         && this.modeSetting.getModeValue() == ChatBypassMode.MINEPLEX
         && iq.getPacket() instanceof S08PacketPlayerPosLook) {
         this.toggle();
      }
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMotion(PhasedTripleDoubleState hA) {
      switch (me.remix.util.enumval.ScaffoldModeOrdinalMap.PHASE_ORDINALS[hA.getEventPhase().ordinal()]) {
         case 1:
            EntityPlayerSP var3 = minecraft.thePlayer;
            ChatBypassMode var4 = this.modeSetting.getModeValue();
            switch (me.remix.util.enumval.ScaffoldModeOrdinalMap.SERVER_ORDINALS[var4.ordinal()]) {
               case 1:
               case 3:
                  if (var3.hurtResistantTime == 19 || var4 == ChatBypassMode.MINEPLEX2) {
                     this.jumpStarted = true;
                  }

                  if (hA.getEventPhase() == EventPhase.ENUM_VALUES && this.jumpStarted) {
                     if (!PlayerMovementCalculator.isSprinting()) {
                        this.targetMotion = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
                        this.wasJumping = false;
                        this.currentMotion = 0.0;
                     }

                     if (PlayerMovementCalculator.isSprinting()) {
                        if (var3.onGround) {
                           if (this.boostTriggered && this.autoDisableSetting.getBooleanValue()) {
                              this.toggle();
                              return;
                           }

                           if (this.wasJumping) {
                              hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion());
                              this.targetMotion = this.currentMotion * 2.1449999809265137;
                              this.boostTriggered = true;
                           } else {
                              this.targetMotion = PlayerMovementCalculator.getBaseMovementSpeed() * this.boostSetting.getNumberValue();
                           }
                        } else if (this.wasJumping && var4 != ChatBypassMode.NCP2) {
                           this.targetMotion = this.currentMotion
                              - 0.66 * (this.currentMotion - PlayerMovementCalculator.getBaseMovementSpeedWithPotion())
                              - 1.0E-5;
                        } else {
                           LinkedList var10 = new LinkedList();
                           var10.add(this.currentMotion - this.currentMotion / 160.0);
                           var10.add(this.currentMotion - (this.currentMotion - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) / 33.3);
                           var10.add(this.currentMotion - (this.currentMotion - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) * 0.02);
                           ((java.util.List<Double>)var10).sort(Double::compare);
                           this.targetMotion = (Double)var10.get(0) - 1.0E-5;
                        }

                        this.targetMotion = Math.max(this.targetMotion, PlayerMovementCalculator.getBaseMovementSpeedWithPotion());
                        this.wasJumping = var3.onGround;
                        PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                     }
                  } else {
                     PlayerMovementCalculator.setMotionValues(hA, 0.0);
                  }
                  break;
               case 2:
                  if (!this.boostTriggered) {
                     if (var3.onGround && PlayerMovementCalculator.isSprinting()) {
                        BlockPos var9 = new BlockPos(var3.posX, var3.posY - 1.0, var3.posZ);
                        PlayerMovementCalculator.setMotionValues(hA, var3.ticksExisted % 2 == 0 ? -this.targetMotion : this.targetMotion);
                        this.targetMotion = this.currentMotion + this.incrementSpeedSetting.getNumberValue();
                        Container var6 = var3.inventoryContainer;
                        boolean var7 = var6.getSlot(36 + this.emptyHotbarSlot).getStack() == null;
                        if (var7) {
                           for (int var8 = 8; var8 > 0; var8--) {
                              if (var6.getSlot(36 + var8) == null) {
                                 this.onKeyInput(new C09PacketHeldItemChange(this.emptyHotbarSlot = var8));
                                 break;
                              }
                           }
                        }

                        if (var6.getSlot(36 + this.emptyHotbarSlot).getStack() != null) {
                           CommandManager.logError("Please clear one of your hotbar slots!");
                           this.toggle();
                        }

                        minecraft.playerController
                           .onPlayerRightClick(var3, minecraft.theWorld, null, var9, EnumFacing.UP, new Vec3(Math.random(), 1.0, Math.random()));
                        if (this.targetMotion >= this.boostSetting.getNumberValue()) {
                           hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion());
                           PlayerMovementCalculator.setMotionValues(hA, 0.0);
                           minecraft.timer.timerSpeed = 2.5F;
                           this.boostTriggered = true;
                        }
                     }
                  } else {
                     minecraft.timer.timerSpeed = 1.0F;
                     if (!this.jumpStarted) {
                        this.jumpStarted = true;
                        this.currentMotion = this.targetMotion = this.boostSetting.getNumberValue();
                     }

                     if (this.emptyHotbarSlot != var3.inventory.currentItem) {
                        this.onKeyInput(new C09PacketHeldItemChange(this.emptyHotbarSlot = var3.inventory.currentItem));
                     }

                     this.targetMotion *= 0.982;
                     if (var3.fallDistance <= 0.0F) {
                        hA.setThirdValue(var3.motionY += 0.038);
                     } else if (var3.fallDistance < 1.2) {
                        hA.setThirdValue(var3.motionY += 0.032);
                     }

                     this.targetMotion = Math.max(this.targetMotion, PlayerMovementCalculator.getBaseMovementSpeedWithPotion());
                     if (!PlayerMovementCalculator.isSprinting()) {
                        this.targetMotion = 0.0;
                     }

                     PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  }
                  break;
               case 4:
                  Timer var5 = minecraft.timer;
                  var5.timerSpeed = 1.0F;
                  if (PlayerMovementCalculator.isSprinting()) {
                     if (var3.onGround) {
                        hA.setThirdValue(var3.motionY = 0.4);
                        var5.timerSpeed = 3.0F;
                        this.targetMotion = 0.0;
                     } else if (this.wasJumping) {
                        this.targetMotion = Math.max(
                           this.previousMotion + this.incrementSpeedSetting.getNumberValue(), PlayerMovementCalculator.getBaseMovementSpeedWithPotion()
                        );
                     } else {
                        this.targetMotion = this.currentMotion - this.currentMotion / 64.0;
                        this.previousMotion = this.targetMotion;
                     }

                     if (this.targetMotion >= this.boostSetting.getNumberValue() && !this.boostTriggered) {
                        hA.setThirdValue(var3.motionY = 0.425);
                        this.boostTriggered = true;
                     }

                     PlayerMovementCalculator.setMotionValues(
                        hA, minecraft.thePlayer.ticksExisted % 2 != 0 && !this.boostTriggered ? -this.targetMotion : this.targetMotion
                     );
                  }

                  this.wasJumping = var3.onGround;
            }
         case 2:
      }
   }

   @Override
   public void onToggle() {
      BlockUpdateStrategy.getOrdinalTable();
      minecraft.timer.timerSpeed = 1.0F;
      switch (me.remix.util.enumval.ScaffoldModeOrdinalMap.SERVER_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
         case 1:
         case 3:
            PlayerMovementCalculator.setPlayerMotion(0.0);
            break;
         case 2:
            if (this.emptyHotbarSlot != minecraft.thePlayer.inventory.currentItem) {
               this.onKeyInput(new C09PacketHeldItemChange(minecraft.thePlayer.inventory.currentItem));
            }
      }

      minecraft.timer.timerSpeed = 1.0F;
      super.onToggle();
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionUpdate(PositionPhasedEventListener hz) {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var3 = minecraft.thePlayer;
      if (hz.getEventPhase() == EventPhase.POST && this.modeSetting.getModeValue() == ChatBypassMode.NCP) {
         if (minecraft.thePlayer.onGround && this.autoDisableSetting.getBooleanValue() && this.boostTriggered) {
            PlayerMovementCalculator.setPlayerMotion(0.0);
            this.toggle();
            return;
         }

         if (PlayerMovementCalculator.isSprinting()) {
            if (!minecraft.thePlayer.onGround) {
               if (this.jumpStarted) {
                  this.jumpStarted = false;
                  PlayerMovementCalculator.setPlayerMotion(PlayerMovementCalculator.getBaseMovementSpeedWithPotion() * this.boostSetting.getNumberValue());
               } else {
                  PlayerMovementCalculator.setPlayerMotion(
                     MathHelper.sqrt_double(
                        minecraft.thePlayer.motionX * minecraft.thePlayer.motionX + minecraft.thePlayer.motionZ * minecraft.thePlayer.motionZ
                     )
                  );
               }
            } else {
               this.jumpStarted = true;
               minecraft.thePlayer.jump();
               this.boostTriggered = true;
            }
         } else {
            PlayerMovementCalculator.setPlayerMotion(0.0);
         }
      }
   }
}
