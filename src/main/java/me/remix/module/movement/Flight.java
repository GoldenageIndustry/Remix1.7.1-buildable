package me.remix.module.movement;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.combat.CriticalsMode;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MathUtils;
import me.remix.util.MovementUtils;
import me.remix.util.Stopwatch;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enums.NoSlowMode;
import me.remix.util.enums.RenderMode;
import me.remix.util.enums.ServerMode;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedToggleableFloatState;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Flight extends ToggleableModule {
   private Queue<Packet> blinkPacketQueue;
   private double lastBaseSpeed;
   private final Setting damageSetting;
   private Stopwatch boostStopwatch;
   private final Setting timerDurationSetting;
   private double lastHorizontalSpeed;
   private final Setting blinkSetting;
   private boolean canAntiKick;
   private final Setting blinkDelaySetting;
   private final Setting<NoSlowMode> boostModeSetting;
   private final Setting compensateSetting;
   private boolean blinkActive;
   private final Setting viewBobbingSetting;
   private final Setting timerBoostSetting;
   private Vec3 lastPosition;
   private final Setting timerSpeedSetting;
   public final Setting<RenderMode> blinkModeSetting;
   private IBlockState lastBlockState;
   private BlockPos lastBlockPos;
   private final Setting baseBoostSetting;
   private int stepOffsetTicks;
   private final Setting boostSetting;
   private final Setting<CriticalsMode> damageModeSetting;
   private int blinkPacketCount;
   private final Setting waitSetting;
   private final Setting<ServerMode> serverModeSetting;
   private final Setting stopMotionSetting;
   private ServerMode detectedServerMode;
   private final Setting antiKickSetting;
   private boolean wasBlinking;
   private boolean waitingForStep;
   private final Setting speedSetting;

   private double getGroundHeight() {
      WorldClient var2 = minecraft.theWorld;
      BlockUpdateStrategy.getOrdinalTable();
      AxisAlignedBB var3 = minecraft.thePlayer.getEntityBoundingBox();
      double var4 = 1.0;

      for (double var6 = minecraft.thePlayer.posY; var6 > 0.0; var6 -= var4) {
         AxisAlignedBB var8 = new AxisAlignedBB(var3.minX, var6 + var4, var3.minZ, var3.maxX, var6, var3.maxZ);
         if (var2.checkBlockCollision(var8)) {
            if (var4 <= 0.0625) {
               return var6 + var4;
            }

            var6 += var4;
            var4 = 0.05;
         }
      }

      return 0.0;
   }

   @Override
   public void initializeModule() {
      EntityPlayerSP var1 = minecraft.thePlayer;
      if (var1 != null) {
         this.detectedServerMode = var1.onGround ? ServerMode.CUBECRAFT3 : ServerMode.HYPIXEL;
         this.lastPosition = minecraft.thePlayer.getPositionVector();
         this.lastHorizontalSpeed = this.lastBaseSpeed = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
         this.blinkPacketCount = 0;
         this.canAntiKick = var1.fallDistance < 2.0F && RemixClientBootstrap.moduleManager.noFall.fallDistance < 2.0;
      }

      this.wasBlinking = this.waitingForStep = this.blinkActive = false;
      this.stepOffsetTicks = 0;
      this.boostStopwatch.reset();
      this.stopwatch.reset();
      super.initializeModule();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var3 = minecraft.thePlayer;
      ServerMode var4 = this.serverModeSetting.getModeValue() == ServerMode.COLLISION ? this.detectedServerMode : this.serverModeSetting.getModeValue();
      switch (MovementEnumLookups.SPEED_MODE_LOOKUP[var4.ordinal()]) {
         case 1:
            var3.jump();
            break;
         case 2:
            double var5 = this.speedSetting.getNumberValue();
            PlayerMovementCalculator.setPlayerMotion(PlayerMovementCalculator.isSprinting() ? var5 : 0.0);
            var3.motionY = var3.movementInput.jump ? var5 / 2.0 : (var3.movementInput.sneak ? -var5 / 2.0 : 0.0);
            if (this.antiKickSetting.getBooleanValue() && this.stopwatch.hasElapsedAndReset(1000L)) {
               double var15 = this.getGroundHeight();
               double var17 = 9.0;

               for (double var11 = var3.posY; var11 > var15; var11 -= 9.0) {
                  this.onRender(new C04PacketPlayerPosition(var3.posX, var11, var3.posZ, true));
                  if (var11 - 9.0 < var15) {
                     break;
                  }
               }

               this.onRender(new C04PacketPlayerPosition(var3.posX, var15, var3.posZ, true));

               for (double var18 = var15; var18 < var3.posY; var18 += 9.0) {
                  this.onRender(new C04PacketPlayerPosition(var3.posX, var18, var3.posZ, true));
                  if (var18 + 9.0 > var3.posY) {
                     break;
                  }
               }

               this.onRender(new C04PacketPlayerPosition(var3.posX, var3.posY, var3.posZ, true));
            }
            break;
         case 3:
            if (PlayerMovementCalculator.isSprinting()) {
               if (var3.onGround) {
                  PlayerMovementCalculator.setPlayerMotion(0.0);
                  var3.jump();
               } else {
                  int var14 = var3.ticksExisted;
                  minecraft.timer.timerSpeed = var14 % 2 == 0 ? 1.5F : 0.15F;
                  PlayerMovementCalculator.setPlayerMotion(var14 % 2 == 0 ? 0.0 : 2.0);
               }
            } else {
               PlayerMovementCalculator.setPlayerMotion(0.0);
            }
            break;
         case 4:
         case 5:
            if (!var3.onGround || !this.boostSetting.getBooleanValue() && this.serverModeSetting.getModeValue() == ServerMode.CUBECRAFT3) {
               float var7 = this.timerBoostSetting.getBooleanValue() && !this.stopwatch.hasElapsed((long)this.timerDurationSetting.getNumberValue())
                  ? (float)this.timerSpeedSetting.getNumberValue()
                  : 1.0F;
               GameSettings var8 = minecraft.gameSettings;
               double var9 = var8.keyBindJump.pressed ? 1.25 : (var8.keyBindCommand.pressed ? -1.25 : 0.0);
               if (!this.boostSetting.getBooleanValue() && this.serverModeSetting.getModeValue() != ServerMode.MCCENTRAL) {
                  var3.onGround = true;
               }

               var3.motionY = var9;
               minecraft.timer.timerSpeed = var7;
            }
      }

      double var13 = var3.posX - var3.prevPosX;
      double var16 = var3.posZ - var3.prevPosZ;
      this.lastHorizontalSpeed = MathHelper.sqrt_double(var13 * var13 + var16 * var16);
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         ServerMode var3 = this.serverModeSetting.getModeValue() == ServerMode.COLLISION ? this.detectedServerMode : this.serverModeSetting.getModeValue();
         switch (MovementEnumLookups.SPEED_MODE_LOOKUP[var3.ordinal()]) {
            case 1:
               hz.flag = true;
               break;
            case 5:
               List var4 = MovementUtils.STEP_HEIGHTS;
               if (!this.waitSetting.getBooleanValue() || this.waitingForStep) {
                  switch (this.stepOffsetTicks % 4) {
                     case 2:
                        hz.setThirdDouble(hz.getFirstDouble() + 0.003100000089034438);
                        break;
                     case 3:
                        hz.setThirdDouble(hz.getFirstDouble() + 0.005200000014156103);
                  }

                  this.stepOffsetTicks++;
               }

               hz.flag = var4.contains(hz.getFirstDouble() % 1.0);
         }
      }
   }

   private void sendCriticalPackets(double double1, CriticalsMode coN) {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var5 = minecraft.thePlayer;
      double var7 = 0.0;
      double[] var6;
      switch (MovementEnumLookups.ANTICHEAT_LOOKUP[coN.ordinal()]) {
         case 1:
            var6 = new double[]{0.06249, 0.0};
            break;
         case 2:
            var6 = new double[]{MathUtils.randomBetween(0.051F, 0.0625F), MathUtils.randomBetween(1.0E-5, 0.001)};
            break;
         case 3:
            double var9 = MathUtils.nextDouble() * 0.001;
            var6 = new double[]{0.05999999865889549 + var9, 0.015625, 0.029999999329447746 + var9};
            break;
         default:
            var6 = new double[]{double1, 0.0};
      }

      double var15 = 0.0;

      while (var7 < double1) {
         int var11 = 0;

         for (int var12 = var6.length; var11 < var12; var11++) {
            double var13 = var6[var11];
            this.onKeyInput(new C04PacketPlayerPosition(var5.posX, var5.posY + var13, var5.posZ, false));
            if (var15 > var13) {
               var7 += var15 - var13;
            }

            var15 = var13;
         }
      }

      this.onKeyInput(new C04PacketPlayerPosition(var5.posX, var5.posY, var5.posZ, true));
   }

   public Flight() {
      super("Flight", new CategoryPanelState(ClientModuleCategory.HIDDEN).withScrollOffset(34));
      BlockUpdateStrategy.getOrdinalTable();
      this.serverModeSetting = new Setting<>("Mode", this, ServerMode.CUBECRAFT3);
      this.boostModeSetting = new Setting<>("BoostMode", this, NoSlowMode.ncp1);
      this.damageModeSetting = new Setting<>("DamageMode", this, CriticalsMode.RANDOMIZED);
      this.speedSetting = new Setting("Speed", this, 2.0, 0.1, 10.0, 0.1);
      this.timerSpeedSetting = new Setting("Timer", this, 2.0, 1.0, 10.0, 0.1);
      this.timerDurationSetting = new Setting("TimerDuration", this, 400.0, 50.0, 1000.0, 50.0);
      this.blinkModeSetting = new Setting<>("BlinkMode", this, RenderMode.PULSE);
      this.blinkDelaySetting = new Setting("BlinkDelay", this, 800.0, 50.0, 2000.0, 50.0);
      this.waitSetting = new Setting("Wait", this, false);
      this.boostSetting = new Setting("Boost", this, false);
      this.baseBoostSetting = new Setting("BaseBoost", this, false);
      this.damageSetting = new Setting("Damage", this, false);
      this.blinkSetting = new Setting("Blink", this, false);
      this.compensateSetting = new Setting("Compensate", this, false);
      this.viewBobbingSetting = new Setting("ViewBobbing", this, false);
      this.stopMotionSetting = new Setting("StopMotion", this, false);
      this.timerBoostSetting = new Setting("TimerBoost", this, false);
      this.antiKickSetting = new Setting("AntiKick", this, false);
      this.boostStopwatch = new Stopwatch();
      this.blinkPacketQueue = new ConcurrentLinkedQueue<>();
   }

   public void flushBlinkPackets() {
      while (!this.blinkPacketQueue.isEmpty()) {
         this.onKeyInput(this.blinkPacketQueue.poll());
      }
   }

   @Override
   public void onToggle() {
      BlockUpdateStrategy.getOrdinalTable();
      minecraft.timer.timerSpeed = 1.0F;
      if (this.stopMotionSetting.getBooleanValue()) {
         PlayerMovementCalculator.setPlayerMotion(0.0);
      }

      while (!this.blinkPacketQueue.isEmpty()) {
         this.onKeyInput(this.blinkPacketQueue.poll());
      }

      super.onToggle();
   }

   @EventHandler(mc = PhasedToggleableFloatState.class)
   public void onWorldLoad(PhasedToggleableFloatState hF) {
      if (this.serverModeSetting.getModeValue() == ServerMode.CUBECRAFT3) {
         hF.setEnabled(true);
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketSend(DirectionalPacketEntry iq) {
      BlockUpdateStrategy.getOrdinalTable();
      Packet var3 = iq.getPacket();
      if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
         if (var3 instanceof S08PacketPlayerPosLook) {
            this.canAntiKick = false;
            this.stopwatch.reset();
         } else if (var3 instanceof S12PacketEntityVelocity
            && minecraft.theWorld.getEntityByID(((S12PacketEntityVelocity)iq.getPacket()).getEntityID()) == minecraft.thePlayer) {
            this.waitingForStep = true;
         }
      } else if (iq.getPacketDirection() == PacketDirection.SENT && this.blinkSetting.getBooleanValue()) {
         if (this.shouldQueuePacket(var3)) {
            this.blinkPacketQueue.add(var3);
            iq.toggle();
         }

         if (this.blinkModeSetting.getModeValue() == RenderMode.PULSE && this.boostStopwatch.hasElapsedAndReset((long)this.blinkDelaySetting.getNumberValue())) {
            this.flushBlinkPackets();
         }
      }
   }

   private static double limitSpeed(double double1, Double double2) {
      return Math.abs(double1 - double2);
   }

   @Override
   public String getSuffix() {
      return this.serverModeSetting.getModeValue().getDisplayName();
   }

   private boolean shouldQueuePacket(Packet pS) {
      return pS instanceof C03PacketPlayer
         || pS instanceof C0BPacketEntityAction
         || pS instanceof C02PacketUseEntity
         || pS instanceof C08PacketPlayerBlockPlacement
         || pS instanceof C00PacketKeepAlive
         || pS instanceof C0APacketAnimation;
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onRender2D(PhasedTripleDoubleState hA) {
      BlockUpdateStrategy.getOrdinalTable();
      EntityPlayerSP var3 = minecraft.thePlayer;
      ServerMode var4 = this.serverModeSetting.getModeValue() == ServerMode.COLLISION ? this.detectedServerMode : this.serverModeSetting.getModeValue();
      switch (MovementEnumLookups.PHASE_LOOKUP[hA.getEventPhase().ordinal()]) {
         case 1:
            if (this.viewBobbingSetting.getBooleanValue()) {
               var3.cameraYaw = 0.099999994F;
            }

            if (this.serverModeSetting.getModeValue() == ServerMode.COLLISION && this.canAntiKick) {
               hA.setFirstValue(0.0);
               hA.setSecondValue(0.0);
            }

            switch (MovementEnumLookups.SPEED_MODE_LOOKUP[var4.ordinal()]) {
               case 3:
                  if (this.lastPosition == null) {
                     this.lastPosition = minecraft.thePlayer.getPositionVector().addVector(0.0, -1.0E-5, 0.0);
                  }

                  var3.posY = this.lastPosition.yCoord;
               case 6:
                  if (minecraft.gameSettings.keyBindCommand.pressed) {
                     return;
                  }

                  BlockPos var16 = new BlockPos(var3.posX, (int)var3.posY - 1.0E-5, var3.posZ);
                  IBlockState var6 = minecraft.theWorld.getBlockState(var16);
                  minecraft.theWorld.setBlockState(var16, Blocks.barrier.getDefaultState(), 3);
                  this.lastBlockPos = var16;
                  this.lastBlockState = var6;
                  return;
               case 4:
                  if (!this.waitingForStep) {
                     hA.setFirstValue(0.0);
                     hA.setSecondValue(0.0);
                     return;
                  }
               case 5:
                  break;
               case 7:
               default:
                  return;
            }

            if (hA.getEventPhase() == EventPhase.ENUM_VALUES) {
               if (!this.blinkActive && this.damageSetting.getBooleanValue()) {
                  this.sendCriticalPackets(MovementUtils.getJumpHeight() + 1.0E-5, this.damageModeSetting.getModeValue());
                  this.blinkActive = true;
               }

               if (this.waitSetting.getBooleanValue() && !this.waitingForStep && var3.onGround) {
                  hA.setFirstValue(0.0);
                  hA.setSecondValue(0.0);
                  return;
               }

               if (this.boostSetting.getBooleanValue() || this.serverModeSetting.getModeValue() == ServerMode.MCCENTRAL) {
                  double var5 = this.speedSetting.getNumberValue() / 2.0;
                  double var7 = this.boostModeSetting.getModeValue() == NoSlowMode.ncp3 ? var5 : MathUtils.randomBetween(2.145F, 2.147F);
                  if (PlayerMovementCalculator.isSprinting()) {
                     if (var3.onGround) {
                        if (this.baseBoostSetting.getBooleanValue() && this.blinkPacketCount == 0) {
                           this.lastBaseSpeed = PlayerMovementCalculator.getBaseMovementSpeed();
                           this.blinkPacketCount = 1;
                        } else if (this.wasBlinking && this.blinkPacketCount == 2) {
                           hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion() - MathUtils.randomBetween(0.01F, 0.02F));
                           this.lastBaseSpeed = this.lastHorizontalSpeed * var7;
                           this.blinkPacketCount = 0;
                        } else {
                           if (this.baseBoostSetting.getBooleanValue()) {
                              this.lastHorizontalSpeed = PlayerMovementCalculator.getBaseMovementSpeed();
                           }

                           switch (MovementEnumLookups.MODE_LOOKUP[this.boostModeSetting.getModeValue().ordinal()]) {
                              case 1:
                              case 2:
                                 this.lastBaseSpeed = this.lastHorizontalSpeed * this.speedSetting.getNumberValue();
                                 break;
                              case 3:
                                 this.lastBaseSpeed = this.lastHorizontalSpeed * var7;
                           }

                           this.blinkPacketCount = 2;
                        }
                     } else if (this.wasBlinking && this.boostModeSetting.getModeValue() == NoSlowMode.ncp1) {
                        this.lastBaseSpeed = this.lastHorizontalSpeed
                           - 0.66 * (this.lastHorizontalSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion())
                           - 1.0E-5;
                     } else {
                        LinkedList var9 = new LinkedList();
                        var9.add(this.lastHorizontalSpeed - this.lastHorizontalSpeed / 160.0);
                        var9.add(this.lastHorizontalSpeed - (this.lastHorizontalSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) / 33.3);
                        var9.add(
                           this.lastHorizontalSpeed
                              - (this.lastHorizontalSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) * 0.020000000000000018
                        );
                        ((java.util.List<Double>)var9).sort(Double::compare);
                        this.lastBaseSpeed = (Double)var9.get(2) - 1.0E-5;
                     }

                     if (this.compensateSetting.getBooleanValue() && !var3.onGround && this.wasBlinking) {
                        double var17 = minecraft.thePlayer.posY % 1.0;
                        List var11 = MovementUtils.STEP_HEIGHTS;
                        if (!var11.contains(var17)) {
                           double var12 = PlayerMovementCalculator.getJumpMotion();
                           var12 -= 0.08;
                           var12 *= 0.9800000190734863;
                           double var14 = var17 + var12;
                           var11.sort(Comparator.comparingDouble(var18x -> limitSpeed((Double)var18x, var14)));
                           hA.setThirdValue(var3.motionY = (Double)var11.get(0) - var17);
                        }
                     }

                     this.lastBaseSpeed = Math.max(this.lastBaseSpeed, PlayerMovementCalculator.getBaseMovementSpeed());
                     PlayerMovementCalculator.setMotionValues(hA, this.lastBaseSpeed);
                     this.wasBlinking = var3.onGround;
                  } else {
                     PlayerMovementCalculator.setMotionValues(hA, 0.0);
                  }

                  return;
               }
            }

            return;
         case 2:
            if ((this.serverModeSetting.getModeValue() == ServerMode.CUBECRAFT2 || this.serverModeSetting.getModeValue() == ServerMode.HYPIXELCOMBO)
               && this.lastBlockPos != null
               && this.lastBlockState != null) {
               minecraft.theWorld.setBlockState(this.lastBlockPos, this.lastBlockState, 3);
               this.lastBlockPos = null;
               this.lastBlockState = null;
            }
      }
   }
}
