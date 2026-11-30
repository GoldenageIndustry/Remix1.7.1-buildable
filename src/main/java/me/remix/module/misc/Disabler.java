package me.remix.module.misc;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientBootstrap;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.HypixelDetector;
import me.remix.util.MathUtils;
import me.remix.util.Stopwatch;
import me.remix.util.enums.InventoryMoveMode;
import me.remix.util.enumval.DisablerModeOrdinalLookup;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Disabler extends ToggleableModule {
   private final Setting<InventoryMoveMode> editModeSetting;
   private boolean jumpModified;
   private static ScheduledExecutorService SCHEDULER = Executors.newSingleThreadScheduledExecutor();
   private Stopwatch pingStopwatch;
   private final Setting<DisablerMode> disablerModeSetting = new Setting<>("Disabler", this, DisablerMode.LAG);
   private final Setting<DisablerMode> pingSetting;
   private int packetCounter;
   private final Setting<DisablerMode> cancelTeleportSetting;
   private Stopwatch mmcFlushStopwatch;
   private final Setting<DisablerMode> pingDelaySetting;
   private List<Packet> queuedPackets;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPreMotion(PositionPhasedEventListener hz) {
      switch (DisablerModeOrdinalLookup.PHASE_LOOKUP[hz.getEventPhase().ordinal()]) {
         case 1:
            label83: {
               if ((this.pingSetting.getBooleanValue() || this.disablerModeSetting.getModeValue() == DisablerMode.PING)
                  && this.pingStopwatch.hasElapsedAndReset((long)this.pingDelaySetting.getNumberValue())) {
                  double var3 = minecraft.thePlayer.motionY >= 0.0
                     ? 11.0F + ThreadLocalRandom.current().nextFloat()
                     : -11.0F - ThreadLocalRandom.current().nextFloat();
                  switch (DisablerModeOrdinalLookup.EDIT_MODE_LOOKUP[this.editModeSetting.getModeValue().ordinal()]) {
                     case 1:
                        hz.setThirdDouble(hz.getFirstDouble() + var3);
                     case 2:
                        this.onKeyInput(new C04PacketPlayerPosition(hz.getSecondDouble(), hz.getFirstDouble() + var3, hz.getThirdDouble(), hz.flag));
                  }
               }

               switch (DisablerModeOrdinalLookup.DISABLER_MODE_LOOKUP[this.disablerModeSetting.getModeValue().ordinal()]) {
                  case 11:
                     this.onKeyInput(
                        new C15PacketClientSettings(
                           minecraft.gameSettings.language,
                           minecraft.gameSettings.renderDistanceChunks,
                           minecraft.gameSettings.chatVisibility,
                           minecraft.gameSettings.fullScreen,
                           5
                        )
                     );
                     this.onKeyInput(
                        new C0CPacketInput(
                           minecraft.thePlayer.moveStrafing,
                           minecraft.thePlayer.moveForward,
                           minecraft.thePlayer.movementInput.jump,
                           minecraft.thePlayer.movementInput.sneak
                        )
                     );
                     this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.RIDING_JUMP));
                     this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.STOP_SLEEPING));
                     this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.OPEN_INVENTORY));
                     this.onKeyInput(new C16PacketClientStatus(EnumState.PERFORM_RESPAWN));
                     this.onKeyInput(new C13PacketPlayerAbilities(minecraft.thePlayer.capabilities));

                     for (EntityPlayer var4 : minecraft.theWorld.playerEntities) {
                        if (var4 != minecraft.thePlayer) {
                           this.onKeyInput(new C18PacketSpectate(minecraft.thePlayer.getUniqueID()));
                        }
                     }
                  case 5:
                     if (!this.jumpModified && minecraft.thePlayer.onGround) {
                        double var6 = PlayerMovementCalculator.getJumpMotion();
                        if (this.packetCounter == 1) {
                           hz.setThirdDouble(hz.getFirstDouble() + var6);
                           this.packetCounter++;
                        }

                        hz.setThirdDouble(hz.getFirstDouble() + var6 + (var6 - 0.08) * 0.9800000190734863);
                        CommandManager.logError("Please wait a couple seconds! (Disabler method by @FinalException)");
                        this.jumpModified = true;
                        this.packetCounter = 1;
                        hz.flag = false;
                     }

                     if (!this.jumpModified) {
                        hz.setThirdDouble(hz.getFirstDouble() - 0.0784000015258789);
                        this.jumpModified = true;
                     }

                     hz.setEnabled(true);
                  case 12:
                     break;
                  default:
                     break label83;
               }

               this.onKeyInput(new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 1.0E-10, minecraft.thePlayer.posZ, false));
               this.onKeyInput(
                  new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ, minecraft.thePlayer.onGround)
               );
               this.onKeyInput(new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY - 1.0E-10, minecraft.thePlayer.posZ, false));
            }
         case 2:
            if (this.disablerModeSetting.getModeValue() == DisablerMode.MMC
               && this.stopwatch.hasElapsedAndReset((long)MathUtils.randomBetween(100.0F, 250.0F))
               && !this.queuedPackets.isEmpty()) {
               for (Packet var8 : this.queuedPackets) {
                  this.onKeyInput(var8);
               }

               this.queuedPackets.clear();
               this.stopwatch.reset();
            }
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      ProxyServerEntry.f();
      Packet var3 = iq.getPacket();
      switch (DisablerModeOrdinalLookup.DISABLER_MODE_LOOKUP[this.disablerModeSetting.getModeValue().ordinal()]) {
         case 1:
            if (iq.getPacketDirection() == PacketDirection.SENT
               && minecraft.thePlayer != null
               && minecraft.theWorld != null
               && (var3 instanceof C0FPacketConfirmTransaction || var3 instanceof C00PacketKeepAlive)) {
               ScheduledExecutorService var10000 = SCHEDULER;
               Runnable var10001 = () -> this.sendQueuedKeepAlive(var3);
               var10000.schedule(var10001, 800L, TimeUnit.MILLISECONDS);
               iq.setEnabled(true);
            }

            this.pingSetting.getBooleanValue();
         case 2:
            if (iq.getPacketDirection() != PacketDirection.RECEIVED
               || !this.cancelTeleportSetting.getBooleanValue()
               || !(var3 instanceof S08PacketPlayerPosLook)
               || minecraft.thePlayer == null) {
               return;
            } else {
               S08PacketPlayerPosLook var7 = (S08PacketPlayerPosLook)var3;
               if (minecraft.thePlayer.getDistance(var7.getX(), var7.getY(), var7.getZ()) <= 10.0) {
                  this.onRender(new C06PacketPlayerPosLook(var7.getX(), var7.getY(), var7.getZ(), var7.yaw, var7.pitch, true));
                  iq.setEnabled(true);
               }
            }
         case 3:
            if (iq.getPacketDirection() != PacketDirection.SENT || minecraft.thePlayer == null) {
               return;
            } else {
               this.queuedPackets.add(var3);
               iq.setEnabled(true);
            }
         case 4:
            if (iq.getPacketDirection() != PacketDirection.SENT || !(var3 instanceof C03PacketPlayer)) {
               return;
            } else {
               if (this.packetCounter % 3 != 0) {
                  iq.setEnabled(true);
               }

               this.packetCounter++;
            }
         case 5:
            if (iq.getPacketDirection() != PacketDirection.RECEIVED || !(var3 instanceof S08PacketPlayerPosLook)) {
               return;
            } else {
               CommandManager.logError("The AntiCheat Should be Disabled now! (5s)");
               this.toggle();
            }
         case 6:
            if (!HypixelDetector.isHypixelServer()) {
               return;
            } else {
               if (iq.getPacketDirection() == PacketDirection.SENT) {
                  if (var3 instanceof C00PacketKeepAlive) {
                     iq.setEnabled(true);
                  }

                  if (iq.getPacket() instanceof C0FPacketConfirmTransaction) {
                     C0FPacketConfirmTransaction var8 = (C0FPacketConfirmTransaction)iq.getPacket();
                     if (var8.getWindowId() == 0 && var8.getUid() < 0) {
                        iq.setEnabled(true);
                     }
                  }

                  if (!(iq.getPacket() instanceof C13PacketPlayerAbilities)) {
                     return;
                  }

                  iq.setEnabled(true);
               }

               if (iq.getPacketDirection() != PacketDirection.RECEIVED || !(iq.getPacket() instanceof S00PacketKeepAlive)) {
                  return;
               } else {
                  boolean var9 = minecraft.thePlayer.capabilities.isFlying;
                  boolean var5 = minecraft.thePlayer.capabilities.allowFlying;
                  minecraft.thePlayer.capabilities.isFlying = true;
                  minecraft.thePlayer.capabilities.allowFlying = true;
                  this.onKeyInput(new C13PacketPlayerAbilities(minecraft.thePlayer.capabilities));
                  minecraft.thePlayer.capabilities.isFlying = var9;
                  minecraft.thePlayer.capabilities.allowFlying = var5;
               }
            }
         case 7:
            if (iq.getPacketDirection() == PacketDirection.SENT) {
               if (var3 instanceof C03PacketPlayer) {
                  this.onRender(
                     new C0CPacketInput(
                        minecraft.thePlayer.moveStrafing,
                        minecraft.thePlayer.moveForward,
                        minecraft.thePlayer.movementInput.jump,
                        minecraft.thePlayer.movementInput.sneak
                     )
                  );
               }

               if (var3 instanceof C0BPacketEntityAction) {
                  iq.setEnabled(true);
               }
            }
         case 8:
            if (iq.getPacketDirection() != PacketDirection.SENT || !(var3 instanceof C00PacketKeepAlive)) {
               return;
            } else {
               C00PacketKeepAlive var10 = (C00PacketKeepAlive)var3;
               iq.setPacket(new C00PacketKeepAlive(var10.getKey() + 1));
            }
         case 9:
            if (iq.getPacketDirection() == PacketDirection.SENT) {
               if (var3 instanceof C00PacketKeepAlive || var3 instanceof C0FPacketConfirmTransaction) {
                  ScheduledExecutorService var11 = SCHEDULER;
                  Runnable var12 = () -> this.scheduleKeepAlive(var3);
                  long var13 = -6572611765633373715L;
                  var11.schedule(var12, 1000L, TimeUnit.MILLISECONDS);
                  iq.setEnabled(true);
               }

               if (!(var3 instanceof C03PacketPlayer)) {
                  return;
               }

               if (this.mmcFlushStopwatch.hasElapsed(1000L)) {
                  return;
               }

               iq.setEnabled(true);
            }

            if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
               if (iq.getPacket() instanceof S07PacketRespawn) {
                  this.mmcFlushStopwatch.reset();
               }

               if (iq.getPacket() instanceof S00PacketKeepAlive) {
               }
            }

            return;
         case 10:
            if (iq.getPacketDirection() == PacketDirection.SENT) {
               if (var3 instanceof C04PacketPlayerPosition) {
                  C04PacketPlayerPosition var4 = (C04PacketPlayerPosition)var3;
                  iq.setPacket(
                     new C06PacketPlayerPosLook(
                        var4.getPositionX(),
                        var4.getPositionY(),
                        var4.getPositionZ(),
                        minecraft.thePlayer.rotationYaw + MathUtils.nextFloat() * 1.0E-5F,
                        minecraft.thePlayer.rotationPitch,
                        var4.isOnGround()
                     )
                  );
               }

               if (var3 instanceof C03PacketPlayer) {
                  C03PacketPlayer var6 = (C03PacketPlayer)var3;
                  iq.setPacket(
                     new C06PacketPlayerPosLook(
                        minecraft.thePlayer.posX,
                        minecraft.thePlayer.posY,
                        minecraft.thePlayer.posZ,
                        minecraft.thePlayer.rotationYaw + MathUtils.nextFloat() * 1.0E-5F,
                        minecraft.thePlayer.rotationPitch,
                        var6.isOnGround()
                     )
                  );
                  return;
               }
            }

            return;
      }
   }

   @Override
   public String getSuffix() {
      return this.disablerModeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onWorldLoad(PhasedTripleDoubleState hA) {
      if (this.disablerModeSetting.getModeValue() == DisablerMode.TRANSACTION && this.jumpModified) {
         hA.setFirstValue(minecraft.thePlayer.motionX = 0.0);
         hA.setThirdValue(minecraft.thePlayer.motionY = 0.0);
         hA.setSecondValue(minecraft.thePlayer.motionZ = 0.0);
      }

      if (this.disablerModeSetting.getModeValue() == DisablerMode.HYPIXEL && !this.mmcFlushStopwatch.hasElapsed(1000L)) {
         hA.setFirstValue(0.0);
         hA.setThirdValue(0.0);
         hA.setSecondValue(0.0);
      }
   }

   @Override
   public void initializeModule() {
      if (this.disablerModeSetting.getModeValue() == DisablerMode.STUPID
         && remixClient != null
         && RemixClientBootstrap.commandManager != null
         && minecraft.thePlayer != null) {
         CommandManager.logError("Please relog for the disabler to properly work");
      }

      this.stopwatch.reset();
      super.initializeModule();
   }

   @Override
   public void onToggle() {
      this.packetCounter = 1;
      this.jumpModified = false;
      super.onToggle();
   }

   private void scheduleKeepAlive(Packet pS) {
      this.onKeyInput(pS);
   }

   private void sendQueuedKeepAlive(Packet pS) {
      this.onKeyInput(pS);
   }

   public Disabler() {
      super("Disabler", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      this.editModeSetting = new Setting<>("FlagMode", this, InventoryMoveMode.edit);
      this.pingDelaySetting = new Setting<>("FlagDelay", this, 150.0, 0.0, 1000.0, 50.0);
      this.pingSetting = new Setting<>("Flag", this, true);
      this.cancelTeleportSetting = new Setting<>("CancelFlag", this, true);
      this.queuedPackets = new ArrayList<>();
      this.pingStopwatch = new Stopwatch();
      this.mmcFlushStopwatch = new Stopwatch();
   }
}
