package me.remix.module.combat;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.SubscriptionPhase;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.movement.ScaffoldModeOrdinalMap;
import me.remix.module.movement.Speed;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MathUtils;
import me.remix.util.enums.PlacementTimingMode;
import me.remix.util.enums.ScaffoldBlockChangeMode;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.block.material.Material;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.potion.Potion;
import net.minecraft.util.MovingObjectPosition;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.BlockChangeMode;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Criticals extends ToggleableModule {
   private final double[] packetPacketOffsets;
   private final Setting<ScaffoldBlockChangeMode> modeSetting = new Setting<>("Mode", this, ScaffoldBlockChangeMode.PACKET2);
   private final double[] vanillaPacketOffsets;
   private final double[] noGroundPacketOffsets;
   private final Setting hurtTimeSetting;
   private double randomOffset;
   private boolean wasOnGround;
   private final double[] editPacketOffsets;
   private float lastFallDistance;
   private final Setting randomizeSetting;
   private final double[] ncpPacketOffsets;
   private final Setting<PlacementTimingMode> delayModeSetting = new Setting<>("DelayMode", this, PlacementTimingMode.CUSTOM);
   private boolean alternatePhase;
   private final Setting delaySetting = new Setting("Delay", this, 100.0, 0.0, 1000.0, 50.0);

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT) {
         ScaffoldBlockChangeMode var3 = this.modeSetting.getModeValue();
         if (ScaffoldBlockChangeMode.getBlockChangeMode(var3) != BlockChangeMode.PACKET && iq.getPacket() instanceof C0APacketAnimation) {
            EntityPlayerSP var4 = minecraft.thePlayer;
            KillAura var5 = RemixClientBootstrap.moduleManager.killAura;
            PlacementTimingMode var6 = this.delayModeSetting.getModeValue();
            MovingObjectPosition var7 = minecraft.objectMouseOver;
            Entity var8 = var5.targetEntity != null ? var5.targetEntity : (var7 != null ? var7.entityHit : null);
            if (var8 != null
               && this.canCritical()
               && (
                  var6 == PlacementTimingMode.CUSTOM
                        && var8.hurtResistantTime < this.hurtTimeSetting.getNumberValue()
                        && this.stopwatch.hasElapsedAndReset((long)this.delaySetting.getNumberValue())
                     || var6 == PlacementTimingMode.AFTER && var8.hurtResistantTime != 0
               )) {
               double[] var9;
               switch (ScaffoldModeOrdinalMap.ENUM_SCOREBOARD_MODES[var3.ordinal()]) {
                  case 1:
                     var9 = this.vanillaPacketOffsets;
                     break;
                  case 2:
                     var9 = this.packetPacketOffsets;
                     break;
                  case 3:
                     var9 = this.noGroundPacketOffsets;
                     break;
                  case 4:
                     var9 = this.ncpPacketOffsets;
                     break;
                  case 5:
                     var9 = this.editPacketOffsets;
                     break;
                  default:
                     var9 = new double[0];
               }

               double var10 = 0.0;
               float var12 = var4.fallDistance;
               boolean var13 = this.randomizeSetting.getBooleanValue();
               int var14 = 0;

               for (int var15 = var9.length; var14 < var15; var14++) {
                  double var16 = var9[var14];
                  if (var13) {
                     double var18 = 0.0625;
                     if (var16 + 2.0E-4 <= 0.0625 && var16 != 0.0) {
                        var16 += MathUtils.randomBetween(-2.0E-4, 2.0E-4);
                     } else if (var16 >= 0.0625) {
                        var16 += MathUtils.randomBetween(-2.0E-4F, 0.0F);
                     } else {
                        var16 += MathUtils.randomBetween(0.0, 2.0E-4);
                     }
                  }

                  this.onKeyInput(new C04PacketPlayerPosition(var4.posX, var4.posY + var16, var4.posZ, false));
                  if (var10 > var16) {
                     var12 = (float)(var12 + (var10 - var16));
                  }

                  var10 = var16;
               }

               if (var6 == PlacementTimingMode.AFTER) {
                  var8.hurtResistantTime = 0;
               }

               var4.fallDistance += var12;
               var4.prevPosY += var12;
            }
         }
      }
   }

   public Criticals() {
      super("Criticals", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.hurtTimeSetting = new Setting("HurtTime", this, 14.0, 0.0, 20.0, 1.0);
      this.randomizeSetting = new Setting("Randomize", this, false);
      this.vanillaPacketOffsets = new double[]{0.051, 0.0, 0.0125, 0.0};
      this.packetPacketOffsets = new double[]{-0.0125, 0.051, 0.0};
      this.noGroundPacketOffsets = new double[]{0.04500000178813934, 0.0010000283, 0.04360000044107437, 0.0010000283};
      this.ncpPacketOffsets = new double[]{0.051, -0.0015, 0.0125, 0.0};
      this.editPacketOffsets = new double[]{0.0, 0.06249999999999, 0.0011};
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         ScaffoldBlockChangeMode var3 = this.modeSetting.getModeValue();
         EntityPlayerSP var4 = minecraft.thePlayer;
         if (ScaffoldBlockChangeMode.getBlockChangeMode(var3) != BlockChangeMode.EDIT) {
            KillAura var5 = RemixClientBootstrap.moduleManager.killAura;
            EntityLivingBase var6 = var5.targetEntity;
            float var7 = 0.082F;
            float var8 = 0.002F;
            if (this.randomizeSetting.getBooleanValue()) {
               var7 += MathUtils.randomBetween(-0.005F, 0.005F);
               if (this.randomOffset == 0.0) {
                  this.randomOffset = MathUtils.randomBetween(-5.0E-4F, 5.0E-4F);
               }

               var8 = (float)(var8 + this.randomOffset);
            }

            switch (ScaffoldModeOrdinalMap.ENUM_SCOREBOARD_MODES[var3.ordinal()]) {
               case 5:
                  if (this.canCritical() && var6 != null && this.wasOnGround) {
                     hz.setThirdDouble(hz.getFirstDouble() + var8);
                     hz.flag = false;
                     var4.fallDistance += var8;
                  }
                  break;
               case 6:
                  if (this.canCritical() && var6 != null && this.wasOnGround) {
                     if (!this.alternatePhase) {
                        hz.setThirdDouble(hz.getFirstDouble() + PlayerMovementCalculator.getCollisionDistance(var7));
                        hz.flag = true;
                        this.alternatePhase = true;
                     } else {
                        var4.prevPosY += var7 - var8;
                        hz.setThirdDouble(hz.getFirstDouble() + var8);
                        hz.flag = false;
                        this.alternatePhase = false;
                     }
                  }
                  break;
               case 7:
                  if (this.canCritical() && var6 != null && this.wasOnGround) {
                     if (!this.alternatePhase) {
                        hz.setThirdDouble(hz.getFirstDouble() + PlayerMovementCalculator.getCollisionDistance(var7));
                        this.alternatePhase = true;
                     } else {
                        var4.prevPosY += var7 - var8;
                        hz.setThirdDouble(hz.getFirstDouble() + var8);
                     }

                     hz.flag = false;
                     break;
                  }

                  this.randomOffset = 0.0;
                  this.alternatePhase = false;
                  break;
               case 8:
                  hz.flag = false;
                  if (var4.fallDistance == 0.0F) {
                     var4.fallDistance = this.lastFallDistance;
                  } else {
                     this.lastFallDistance = var4.fallDistance;
                  }
            }
         }

         this.wasOnGround = var4.onGround;
      }
   }

   private boolean canCritical() {
      EntityPlayerSP var1 = minecraft.thePlayer;
      Speed var2 = RemixClientBootstrap.moduleManager.speed;
      return var1.onGround
         && !var2.isVisible()
         && var1.ridingEntity == null
         && !var1.isOnLadder()
         && !var1.isInWater()
         && !var1.isPotionActive(Potion.blindness)
         && !var1.isInsideOfMaterial(Material.lava);
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.modeSetting.getModeValue() == ScaffoldBlockChangeMode.HYPIXEL) {
         EntityPlayerSP var2 = minecraft.thePlayer;
         if (var2.onGround) {
            KillAura var3 = RemixClientBootstrap.moduleManager.killAura;
            if (var3.isVisible() && var3.targetEntity != null) {
               var2.jump();
            }
         }
      }
   }

   public boolean shouldPreserveCritState() {
      KillAura var1 = RemixClientBootstrap.moduleManager.killAura;
      return (!var1.isVisible() || var1.eventPhaseSetting.getModeValue() == SubscriptionPhase.PRE) == this.alternatePhase
         || this.modeSetting.getModeValue() != ScaffoldBlockChangeMode.EDIT;
   }

   @Override
   public void onToggle() {
      this.alternatePhase = false;
      super.onToggle();
   }
}
