package me.remix.module.movement;

import java.util.LinkedList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.player.Scaffold;
import me.remix.network.packet.BlankPacketHolder;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MathUtils;
import me.remix.util.enums.SpeedBypassMode;
import me.remix.util.enumval.SpeedModeOrdinalTable;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;
import xyz.vladymyr.velix.util.event.PhasedToggleableFloatState;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Speed extends ToggleableModule {
   private boolean jumpBounceToggle;
   private double currentSpeed;
   private double targetMotion;
   private final Setting vanillaSpeedSetting;
   private boolean wasOnGround;
   private double jumpStartSpeed;
   private final Setting<SpeedBypassMode> modeSetting = new Setting<>("Mode", this, SpeedBypassMode.OLDPORT);
   private int groundTicks;

   @EventHandler(mc = PhasedToggleableFloatState.class)
   public void onPhasedFloatState(PhasedToggleableFloatState hF) {
      if (hF.getEventPhase() == EventPhase.ENUM_VALUES) {
         SpeedBypassMode var3 = this.modeSetting.getModeValue();
         if (var3 == SpeedBypassMode.VANILLA) {
            hF.setEnabled(true);
         }
      } else {
         this.groundTicks += 5;
      }
   }

   @Override
   public void onToggle() {
      minecraft.timer.timerSpeed = 1.0F;
      super.onToggle();
   }

   public Speed() {
      super("Speed", new CategoryPanelState(ClientModuleCategory.HIDDEN).withScrollOffset(48));
      this.vanillaSpeedSetting = new Setting("VanillaSpeed", this, 5.0, 0.0, 9.9, 0.1);
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onPlayerUpdate(UnusedMarkerInterfaceImpl lpt3) {
      EntityPlayerSP var2 = minecraft.thePlayer;
      double var3 = var2.posX - var2.prevPosX;
      double var5 = var2.posZ - var2.prevPosZ;
      this.currentSpeed = MathHelper.sqrt_double(var3 * var3 + var5 * var5);
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMovementInput(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES) {
         EntityPlayerSP var3 = minecraft.thePlayer;
         boolean var4 = var3.onGround;
         Scaffold var5 = RemixClientBootstrap.moduleManager.scaffold;
         double var6 = MathUtils.randomBetween(2.145F, 2.149F);
         double var8 = MathUtils.randomBetween(1.0E-6, 1.0E-5);
         if (PlayerMovementCalculator.isSprinting()) {
            switch (SpeedModeOrdinalTable.SPEED_MODE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
               case 1:
                  if (var4 && this.groundTicks > 8) {
                     BlockPos var15 = new BlockPos(
                        MathHelper.floor_double(var3.posX), MathHelper.floor_double(var3.getEntityBoundingBox().minY) - 1, MathHelper.floor_double(var3.posZ)
                     );
                     hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion() - MathUtils.randomBetween(0.01F, 0.02F));
                     this.targetMotion = Math.min(this.currentSpeed, PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) * var6;
                     if (minecraft.theWorld.getBlockState(var15).getBlock().slipperiness == 0.98F) {
                        this.targetMotion *= 2.5;
                     }

                     this.groundTicks = 0;
                  } else if (this.wasOnGround) {
                     this.targetMotion = this.currentSpeed - 0.66 * (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) - var8;
                  } else {
                     LinkedList var14 = new LinkedList();
                     var14.add(this.currentSpeed - this.currentSpeed / 160.0);
                     var14.add(this.currentSpeed - (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) / 33.3);
                     var14.add(this.currentSpeed - (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) * 0.020000000000000018);
                     ((java.util.List<Double>)var14).sort(Double::compare);
                     this.targetMotion = (Double)var14.get(0) - 1.0E-5;
                     this.targetMotion = Math.max(this.targetMotion, PlayerMovementCalculator.getBaseMovementSpeedWithPotion());
                  }

                  PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  break;
               case 2:
                  if (this.wasOnGround && !minecraft.gameSettings.keyBindJump.isKeyDown() && !minecraft.thePlayer.isCollidedHorizontally) {
                     hA.setThirdValue(minecraft.thePlayer.motionY = -0.14);
                  }
               case 3:
                  minecraft.timer.timerSpeed = 1.0F;
                  if (var4 && (!var5.isVisible() || this.groundTicks > 8 || this.modeSetting.getModeValue() == SpeedBypassMode.AAC)) {
                     if (this.wasOnGround) {
                        BlockPos var13 = new BlockPos(
                           MathHelper.floor_double(var3.posX),
                           MathHelper.floor_double(var3.getEntityBoundingBox().minY) - 0.005,
                           MathHelper.floor_double(var3.posZ)
                        );
                        hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion() - MathUtils.randomBetween(0.01F, 0.02F));
                        this.targetMotion = PlayerMovementCalculator.getBaseMovementSpeedWithPotion() * var6;
                        if (minecraft.theWorld.getBlockState(var13).getBlock().slipperiness == 0.98F) {
                           this.targetMotion *= 2.5;
                        }

                        this.groundTicks = 0;
                     } else {
                        minecraft.timer.timerSpeed = 2.5F;
                        this.targetMotion = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
                     }
                  } else if (this.wasOnGround) {
                     this.targetMotion = this.currentSpeed - 0.66 * (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) - var8;
                  } else {
                     LinkedList var12 = new LinkedList();
                     var12.add(this.currentSpeed - this.currentSpeed / 160.0);
                     var12.add(this.currentSpeed - (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) / 33.3);
                     var12.add(this.currentSpeed - (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) * 0.020000000000000018);
                     ((java.util.List<Double>)var12).sort(Double::compare);
                     this.targetMotion = (Double)var12.get(0) - 1.0E-5;
                     this.targetMotion = Math.max(this.targetMotion, PlayerMovementCalculator.getBaseMovementSpeedWithPotion());
                  }

                  PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  break;
               case 4:
                  double var10 = PlayerMovementCalculator.getJumpMotion();
                  if (!var4 && hA.getThirdValue() > -var10) {
                     hA.setThirdValue(var3.motionY = -var10);
                  }
               case 5:
                  if (var4) {
                     hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion() - 0.019999999552965164);
                     this.targetMotion = this.currentSpeed * 2.145;
                  } else if (this.wasOnGround) {
                     this.targetMotion = this.currentSpeed - 0.66 * (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) - 1.0E-5;
                  } else {
                     this.targetMotion = this.currentSpeed - this.currentSpeed / 160.0 - 1.0E-5;
                     this.targetMotion = Math.max(this.targetMotion, PlayerMovementCalculator.getBaseMovementSpeedWithPotion());
                  }

                  PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  break;
               case 6:
                  minecraft.timer.timerSpeed = 1.0F;
                  if (var4) {
                     hA.setThirdValue(minecraft.thePlayer.motionY = PlayerMovementCalculator.getJumpMotion());
                     minecraft.timer.timerSpeed = 3.0F;
                     this.jumpStartSpeed = this.currentSpeed;
                     this.targetMotion = 0.0;
                  } else if (this.wasOnGround) {
                     this.targetMotion = Math.max(
                        Math.min(this.jumpStartSpeed + PlayerMovementCalculator.getJumpMotion(), this.vanillaSpeedSetting.getNumberValue()),
                        this.currentSpeed * 2.5
                     );
                  } else {
                     this.targetMotion = this.currentSpeed * 0.985;
                     this.targetMotion = Math.max(this.targetMotion, PlayerMovementCalculator.getBaseMovementSpeedWithPotion());
                  }

                  if (!var4) {
                     if (var3.fallDistance <= 0.0F) {
                        hA.setThirdValue(var3.motionY += 0.038);
                     } else if (var3.fallDistance < 1.2) {
                        hA.setThirdValue(var3.motionY += 0.032);
                     }
                  }

                  PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  break;
               case 7:
                  if (var4) {
                     if (this.jumpBounceToggle) {
                        this.targetMotion = this.currentSpeed * 2.145;
                     } else {
                        this.targetMotion = this.currentSpeed - 0.66 * (this.currentSpeed - PlayerMovementCalculator.getBaseMovementSpeedWithPotion()) - 1.0E-5;
                     }

                     PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  }
                  break;
               case 8:
                  if (var4) {
                     hA.setThirdValue(var3.motionY = 0.07999999821186066);
                     this.targetMotion = PlayerMovementCalculator.getBaseMovementSpeedWithPotion() * 6.0;
                  } else {
                     this.targetMotion = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
                  }

                  PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
                  break;
               case 9:
                  if (var3.onGround) {
                     hA.setThirdValue(var3.motionY = PlayerMovementCalculator.getJumpMotion());
                  }
               case 10:
                  this.targetMotion = this.vanillaSpeedSetting.getNumberValue();
                  PlayerMovementCalculator.setMotionValues(hA, this.targetMotion);
            }
         }

         this.wasOnGround = var4;
         this.groundTicks++;
      }
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionUpdate(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         EntityPlayerSP var3 = minecraft.thePlayer;
         switch (SpeedModeOrdinalTable.SPEED_MODE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
            case 3:
               if (minecraft.thePlayer.onGround && this.wasOnGround) {
                  hz.flag = false;
               }
               break;
            case 7:
               if (PlayerMovementCalculator.isSprinting() && var3.onGround) {
                  if (this.jumpBounceToggle) {
                     double var4 = PlayerMovementCalculator.getJumpMotion();
                     List var6 = minecraft.theWorld.getCollidingBoundingBoxes(var3, var3.getEntityBoundingBox().addCoordOffset(0.0, 0.0, 0.0, 0.0, var4, 0.0));
                     if (!var6.isEmpty()) {
                        double var7 = -1.0;

                        for (Object _obj_260 : var6) {
                           AxisAlignedBB var10 = (AxisAlignedBB)_obj_260;
                           if (var10.minY < var7 || var7 == -1.0) {
                              var7 = var10.minY;
                           }
                        }

                        var4 = var7 - var3.getEntityBoundingBox().maxY;
                     }

                     hz.setThirdDouble(hz.getFirstDouble() + var4);
                     hz.flag = false;
                  }

                  this.jumpBounceToggle = !this.jumpBounceToggle;
               }
               break;
            case 11:
               if (PlayerMovementCalculator.isSprinting()) {
                  if (var3.onGround) {
                     var3.jump();
                  } else {
                     var3.motionY -= 0.01495;
                  }
               }
         }
      }
   }

   @Override
   public void initializeModule() {
      if (minecraft.thePlayer != null) {
         this.targetMotion = this.currentSpeed = this.jumpStartSpeed = PlayerMovementCalculator.getBaseMovementSpeedWithPotion();
      }

      this.jumpBounceToggle = this.wasOnGround = false;
      this.groundTicks = 9;
      super.initializeModule();
   }

   @EventHandler(mc = BlankPacketHolder.class)
   public void onMotion(BlankPacketHolder io) {
      SpeedBypassMode var2 = this.modeSetting.getModeValue();
      if (var2 != SpeedBypassMode.OLDHOP && var2 != SpeedBypassMode.MINEPLEX && var2 != SpeedBypassMode.GUARDIAN) {
         io.setEnabled(true);
      }
   }
}
