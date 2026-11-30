package me.remix.module.combat;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.remix.client.RemixClientBootstrap;
import me.remix.command.TargetCommand;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.SubscriptionPhase;
import me.remix.event.holder.InputPacketHolder;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.movement.ScaffoldEnumLookups;
import me.remix.network.PacketMode;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InputButtonType;
import me.remix.util.MathUtils;
import me.remix.util.RayCastUtils;
import me.remix.util.RotationUtils;
import me.remix.util.enums.ServerCompatibilityMode;
import me.remix.util.rotation.RotationMode;
import me.remix.util.target.TargetSortMode;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class KillAura extends ToggleableModule {
   private final Setting neutralSetting;
   private final Setting switchHitsSetting;
   private final Setting animalsSetting;
   private final Setting randomizeApsSetting;
   private final Setting apsSetting;
   private final Setting<TargetSortMode> sortModeSetting;
   public EntityLivingBase targetEntity;
   private float[] serverRotations;
   public boolean blocking;
   private final Setting teamsSetting;
   private final Setting rayTraceSetting;
   private final Setting criticalsSetting;
   private final Setting aimYSetting;
   private final Setting smoothnessSetting;
   private final Setting<RotationMode> rotationModeSetting;
   private final Setting blockRangeSetting;
   private float apsVariation;
   private List<EntityLivingBase> multiTargets;
   private List<EntityLivingBase> excludedTargets;
   private final Setting<ServerCompatibilityMode> serverModeSetting;
   public boolean attackReady;
   public final Setting blockingSetting;
   private final Setting rangeSetting;
   private final Setting cancelInputSetting;
   private final Setting multiTargetSetting;
   private final Setting hitRateSetting;
   private final Setting mobsSetting;
   private final Setting angleSetting;
   private final Setting criticalEffectsSetting;
   public final Setting hitboxOffsetSetting;
   private final Setting playersSetting;
   private final Setting smartTargetingSetting;
   private final C07PacketPlayerDigging blockingDigPacket;
   private int priorityAttackCount;
   public final Setting<SubscriptionPhase> eventPhaseSetting;
   public int attackTicks;
   private final Setting failRateSetting;
   private final Setting invisiblesSetting;
   private final Setting<PacketMode> packetModeSetting;
   private final Setting keepSprintSetting;

   @Override
   public String getSuffix() {
      return this.packetModeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = InputPacketHolder.class)
   public void onInputPacket(InputPacketHolder im) {
      InputButtonType var2 = im.getInputButtonType();
      if (this.targetEntity != null && this.cancelInputSetting.getBooleanValue() && (var2 == InputButtonType.ENUM_4 || var2 == InputButtonType.ENUM_3)) {
         im.toggle();
      }
   }

   private List<EntityLivingBase> collectTargets(double double1, double double2, boolean boolean3) {
      ArrayList var7 = new ArrayList();
      List var8 = minecraft.theWorld.loadedEntityList;
      int var9 = 0;

      for (int var10 = var8.size(); var9 < var10; var9++) {
         Entity var11 = (Entity)var8.get(var9);
         if (var11 instanceof EntityLivingBase) {
            EntityLivingBase var12 = (EntityLivingBase)var11;
            if (this.isValidTarget(var12, double1, double2, boolean3)) {
               var7.add(var12);
            }
         }
      }

      return var7;
   }

   @Override
   public void onToggle() {
      super.onToggle();
      minecraft.getItemRenderer().renderHandActive = false;
      if (this.blocking && minecraft.thePlayer != null && this.isSword(minecraft.thePlayer.getCurrentEquippedItem())) {
         this.onRender(this.blockingDigPacket);
         this.blocking = false;
      }

      this.targetEntity = null;
   }

   private boolean canAttack() {
      Criticals var1 = RemixClientBootstrap.moduleManager.criticals;
      AutoHeal var2 = RemixClientBootstrap.moduleManager.autoHeal;
      long var3 = (long)Math.max(this.apsSetting.getNumberValue() + (this.randomizeApsSetting.getBooleanValue() ? this.apsVariation : 0.0F), 1.0);
      NetworkPlayerInfo var5 = minecraft.getNetHandler().getPlayerInfo(minecraft.thePlayer.getUniqueID());
      boolean var6 = !var1.isVisible() || var1.shouldPreserveCritState();
      PacketMode var7 = this.packetModeSetting.getModeValue();
      boolean var10000;
      if (var7 == PacketMode.SWITCH) {
         var10000 = this.attackTicks >= 2 && this.targetEntity.hurtResistantTime <= 14.0 - (var5 != null ? var5.getResponseTime() / 50 : 0);
      } else {
         long var8 = this.attackTicks * 50;
         var10000 = var8 > 1000L / var3
            && var6
            && var2.selectedSlot == null
            && (
               !this.blocking
                  || this.serverModeSetting.getModeValue() == ServerCompatibilityMode.MMC
                  || this.serverModeSetting.getModeValue() == ServerCompatibilityMode.HYPIXEL
                  || this.serverModeSetting.getModeValue() == ServerCompatibilityMode.NCP
            );
      }

      return var10000;
   }

   public boolean isValidTarget(EntityLivingBase iC, double double2, double double3, boolean boolean4) {
      if (iC == null) {
         return false;
      }

      EntityPlayerSP var7 = minecraft.thePlayer;
      AntiBot var8 = RemixClientBootstrap.moduleManager.antiBot;
      boolean var9 = iC instanceof EntityPlayer;
      boolean var10 = iC != var7
         && !iC.isDead
         && (iC.getHealth() != 0.0F || Float.isNaN(iC.getHealth()))
         && (!iC.isInvisible() || this.invisiblesSetting.getBooleanValue())
         && (
            var9 && this.playersSetting.getBooleanValue()
               || iC instanceof EntityAnimal && this.animalsSetting.getBooleanValue()
               || (iC instanceof EntityMob || iC instanceof EntityGolem || iC instanceof EntitySlime || iC instanceof EntityDragon)
                  && this.mobsSetting.getBooleanValue()
               || (iC instanceof EntityBat || iC instanceof EntitySquid || iC instanceof EntityVillager) && this.neutralSetting.getBooleanValue()
         )
         && (!var8.isVisible() || !var8.isBot(iC))
         && (!var9 || !RemixClientBootstrap.nameAliasRegistry.hasAlias(iC.getName()))
         && (!boolean4 || !this.excludedTargets.contains(iC))
         && (!RayCastUtils.isSameTeamColor(iC) || !this.teamsSetting.getBooleanValue())
         && !Objects.equals(iC.getName(), var7.getName())
         && !iC.getUniqueID().toString().equals(iC.getName())
         && !iC.getUniqueID().equals(var7.getUniqueID())
         && iC.getEntityId() != var7.getEntityId()
         && RotationUtils.getAngleDifference(this.serverRotations[0], RotationUtils.getYawToEntity(iC)) <= double3;
      if (var10) {
         AxisAlignedBB var11 = iC.getEntityBoundingBox();
         Vec3 var12 = new Vec3(
            (var11.minX + var11.maxX) / 2.0,
            var11.minY + (var11.maxY - var11.minY) / 100.0 * this.aimYSetting.getNumberValue(),
            (var11.minZ + var11.maxZ) / 2.0
         );
         float[] var13 = RotationUtils.getRotationsTowards(var12, this.serverRotations, 0.0F);
         boolean var14 = RayCastUtils.isEntityInReach(var13, double2, iC, 1.0F);
         if (this.rayTraceSetting.getBooleanValue()) {
            MovingObjectPosition var15 = RayCastUtils.rayTrace(var13, double2, false, 1.0F);
            return var15 != null && var15.typeOfHit == MovingObjectType.ENTITY && var14;
         }

         var10 = var14;
      }

      return var10;
   }

   private void attackTarget(EntityLivingBase iC) {
      EntityPlayerSP var3 = minecraft.thePlayer;
      boolean var4 = var3.fallDistance > 0.0F && !var3.isOnLadder() && !var3.isInWater() && !var3.isPotionActive(Potion.blindness) && var3.ridingEntity == null;
      boolean var5 = EnchantmentHelper.func_152377_a(var3.getCurrentEquippedItem(), iC.getCreatureAttribute()) > 0.0F;
      if (this.criticalsSetting.getBooleanValue()) {
         MovingObjectPosition var6 = RayCastUtils.rayTrace(
            this.serverRotations, this.rangeSetting.getNumberValue(), !this.rayTraceSetting.getBooleanValue(), 1.0F
         );
         if (var6 == null) {
            var3.swingItem();
            this.attackTicks = 0;
            return;
         }

         if (!(var6.entityHit instanceof EntityLivingBase)) {
            if (var6.typeOfHit == MovingObjectType.BLOCK) {
               var3.swingItem();
               BlockPos var10 = var6.getBlockPos();
               if (minecraft.theWorld.getBlockState(var10).getBlock().getMaterial() != Material.air) {
                  minecraft.playerController.onPlayerDamageBlock(var10, var6.sideHit);
               }

               this.attackTicks = 0;
               return;
            }

            var3.swingItem();
            this.attackTicks = 0;
            return;
         }

         iC = (EntityLivingBase)var6.entityHit;
      }

      if (this.criticalEffectsSetting.getBooleanValue()) {
         if (var4) {
            var3.onCriticalHit(iC);
         }

         if (var5) {
            var3.onEnchantmentCritical(iC);
         }
      }

      if (MathUtils.RANDOM.nextDouble() <= this.hitRateSetting.getNumberValue() / 100.0) {
         if (this.blocking && this.serverModeSetting.getModeValue() == ServerCompatibilityMode.MMC) {
            this.onRender(this.blockingDigPacket);
         }

         if (this.serverModeSetting.getModeValue() == ServerCompatibilityMode.NCP) {
            this.blocking = false;
         }

         if (this.packetModeSetting.getModeValue() == PacketMode.MULTI) {
            for (EntityLivingBase var7 : this.multiTargets) {
               var3.swingItem();
               this.onRender(new C02PacketUseEntity(var7, Action.ATTACK));
            }
         } else {
            var3.swingItem();
            this.onRender(new C02PacketUseEntity(iC, Action.ATTACK));
         }

         if (this.keepSprintSetting.getBooleanValue()) {
            int var9 = EnchantmentHelper.getKnockbackModifier(var3);
            if (var3.isSprinting()) {
               var9++;
            }

            if (var9 > 0) {
               var3.motionX *= 0.6;
               var3.motionZ *= 0.6;
               var3.setSprinting(false);
            }
         }

         if (this.packetModeSetting.getModeValue() == PacketMode.PRIORITY) {
            this.priorityAttackCount++;
         }
      } else {
         var3.swingItem();
      }

      this.apsVariation = MathUtils.randomBetween(-2.5F, 2.5F);
      this.attackTicks = 0;
   }

   private boolean isSword(ItemStack nZ) {
      return nZ != null && nZ.getItem() instanceof ItemSword;
   }

   public static Minecraft getRotationHandler() {
      return minecraft;
   }

   public KillAura() {
      super("Aura", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.packetModeSetting = new Setting<>("Mode", this, PacketMode.PRIORITY);
      this.eventPhaseSetting = new Setting<>("Event", this, SubscriptionPhase.POST);
      this.sortModeSetting = new Setting<>("Sorting", this, TargetSortMode.ANGLE);
      this.serverModeSetting = new Setting<>("Block", this, ServerCompatibilityMode.VANILLA);
      this.rotationModeSetting = new Setting<>("Rotation", this, RotationMode.SILENT);
      this.apsSetting = new Setting("APS", this, 13.0, 1.0, 20.0, 1.0);
      this.rangeSetting = new Setting("Range", this, 4.25, 1.0, 6.0, 0.05);
      this.blockRangeSetting = new Setting("BlockRange", this, 6.0, 1.0, 8.0, 0.05);
      this.switchHitsSetting = new Setting("SwitchHits", this, 3.0, 1.0, 20.0, 1.0);
      this.hitRateSetting = new Setting("HitRate", this, 100.0, 0.0, 100.0, 1.0);
      this.smoothnessSetting = new Setting("Smoothness", this, 0.0, 0.0, 100.0, 1.0);
      this.angleSetting = new Setting("Angle", this, 180.0, 0.0, 180.0, 1.0);
      this.aimYSetting = new Setting("AimY", this, 50.0, 0.0, 100.0, 1.0);
      this.hitboxOffsetSetting = new Setting("HitboxOffset", this, 0.35, 0.0, 1.0, 0.1);
      this.playersSetting = new Setting("Players", this, true);
      this.mobsSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.neutralSetting = new Setting("Neutral", this, false);
      this.teamsSetting = new Setting("Teams", this, false);
      this.invisiblesSetting = new Setting("Invisibles", this, false);
      this.smartTargetingSetting = new Setting("AutoBlock", this, true);
      this.failRateSetting = new Setting("DisableOnDeath", this, false);
      this.blockingSetting = new Setting("DisableOnWorldChange", this, false);
      this.cancelInputSetting = new Setting("BlockInput", this, true);
      this.keepSprintSetting = new Setting("StopSprint", this, true);
      this.multiTargetSetting = new Setting("Predict", this, false);
      this.criticalsSetting = new Setting("RayTrace", this, false);
      this.rayTraceSetting = new Setting("WallCheck", this, false);
      this.randomizeApsSetting = new Setting("Randomize", this, false);
      this.criticalEffectsSetting = new Setting("Particles", this, false);
      this.blockingDigPacket = new C07PacketPlayerDigging(
         net.minecraft.network.play.client.C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN
      );
      this.serverRotations = new float[2];
      this.multiTargets = new ArrayList<>();
      this.excludedTargets = new ArrayList<>();
   }

   private int compareTargets(TargetSortMode iu, EntityLivingBase iC2, EntityLivingBase iC3) {
      return iu.compare(iC2, iC3, this.serverRotations);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onRender(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT) {
         if (iq.getPacket() instanceof C08PacketPlayerBlockPlacement) {
            C08PacketPlayerBlockPlacement var2 = (C08PacketPlayerBlockPlacement)iq.getPacket();
            if (var2.getPosition() == BlockPos.ORIGIN) {
               this.blocking = true;
            }
         }

         if (iq.getPacket() instanceof C07PacketPlayerDigging) {
            C07PacketPlayerDigging var3 = (C07PacketPlayerDigging)iq.getPacket();
            if (var3 == this.blockingDigPacket) {
               this.blocking = false;
            }
         }

         if (iq.getPacket() instanceof C09PacketHeldItemChange) {
            this.blocking = false;
         }
      }
   }

   @EventHandler(mc = PositionPhasedEventListener.class, afS = EventPriority.HIGH)
   public void onMotion(PositionPhasedEventListener hz) {
      EntityPlayerSP var3 = minecraft.thePlayer;
      if (!this.failRateSetting.getBooleanValue() || var3 != null && var3.isEntityAlive() && !var3.isDead && !(var3.getHealth() <= 0.0F)) {
         List var4 = this.collectTargets(this.blockRangeSetting.getNumberValue(), 180.0, false);
         double var5 = this.rangeSetting.getNumberValue() + this.hitboxOffsetSetting.getNumberValue();
         double var7 = this.angleSetting.getNumberValue();
         BlockPos var9 = BlockPos.ORIGIN;
         ItemStack var10 = var3.getCurrentEquippedItem();
         ServerCompatibilityMode var11 = this.serverModeSetting.getModeValue();
         boolean var12 = this.smartTargetingSetting.getBooleanValue();
         boolean var13 = var12 && this.isSword(var10) && !var4.isEmpty();
         switch (ScaffoldEnumLookups.PHASE_LOOKUP[hz.getEventPhase().ordinal()]) {
            case 1:
               this.attackTicks++;
               if (!var13 && this.blocking && var11 != ServerCompatibilityMode.FAKE) {
                  this.onRender(this.blockingDigPacket);
                  return;
               }

               if (var12 && this.isSword(var10)) {
                  switch (ScaffoldEnumLookups.MODE_LOOKUP[var11.ordinal()]) {
                     case 1:
                     case 2:
                        if (this.blocking) {
                           this.onRender(this.blockingDigPacket);
                        }
                        break;
                     case 3:
                        if (!this.blocking && var13 && minecraft.objectMouseOver != null) {
                           this.onRender(new C08PacketPlayerBlockPlacement(var9, 255, var10, 0.0F, 0.0F, 0.0F));
                        }
                        break;
                     case 4:
                        if (!this.blocking && var13) {
                           this.onRender(new C08PacketPlayerBlockPlacement(var9, 255, var10, 0.0F, 0.0F, 0.0F));
                        }
                        break;
                     case 5:
                        if (this.blocking) {
                           this.onRender(this.blockingDigPacket);
                        } else if (var13) {
                           this.onRender(new C08PacketPlayerBlockPlacement(var10));
                        }
                  }
               }

               if (this.priorityAttackCount >= this.switchHitsSetting.getNumberValue()) {
                  this.excludedTargets.add(this.targetEntity);
                  this.targetEntity = null;
                  this.priorityAttackCount = 0;
               }

               this.multiTargets = this.collectTargets(var5, var7, this.packetModeSetting.getModeValue() == PacketMode.PRIORITY);
               if (this.multiTargets.isEmpty() && !this.excludedTargets.isEmpty()) {
                  this.multiTargets = this.collectTargets(var5, var7, false);
                  this.excludedTargets.clear();
               }

               if (this.multiTargets.isEmpty()) {
                  this.targetEntity = null;
               } else {
                  TargetSortMode var14 = this.sortModeSetting.getModeValue();
                  ArrayList var15 = new ArrayList();
                  int var16 = 0;

                  for (int var17 = this.multiTargets.size(); var16 < var17; var16++) {
                     EntityLivingBase var18 = this.multiTargets.get(var16);
                     if (TargetCommand.isTarget(var18)) {
                        var15.add(var18);
                     }
                  }

                  var16 = var15.size();
                  if (var16 == 1) {
                     this.multiTargets = var15;
                     this.targetEntity = this.multiTargets.get(0);
                  } else {
                     if (var16 != 0) {
                        this.multiTargets = var15;
                     }

                     this.multiTargets.sort((a, b) -> this.compareTargets(var14, a, b));
                     if (this.packetModeSetting.getModeValue() == PacketMode.SINGLE || !this.isValidTarget(this.targetEntity, var5, var7, false)) {
                        this.targetEntity = this.multiTargets.get(0);
                     }
                  }

                  AxisAlignedBB var23 = this.targetEntity.getEntityBoundingBox();
                  Vec3 var24 = new Vec3(
                     (var23.minX + var23.maxX) / 2.0,
                     var23.minY + (var23.maxY - var23.minY) / 100.0 * this.aimYSetting.getNumberValue(),
                     (var23.minZ + var23.maxZ) / 2.0
                  );
                  if (this.multiTargetSetting.getBooleanValue()) {
                     var24.addVector(this.targetEntity.motionX, this.targetEntity.motionY, this.targetEntity.motionZ);
                  }

                  int var25 = (int)this.smoothnessSetting.getNumberValue();
                  float[] var19 = this.rotationModeSetting.getModeValue() != RotationMode.SILENT
                     ? new float[]{var3.rotationYaw, var3.rotationPitch}
                     : this.serverRotations;
                  float[] var20 = RotationUtils.getRotationsTowards(var24, var19, var25);
                  RotationMode var21 = this.rotationModeSetting.getModeValue();
                  if (var21 == RotationMode.SILENT) {
                     hz.setCurrentY(var20[0]);
                     hz.setCurrentX(var20[1]);
                  } else if (var21 == RotationMode.LOCK_VIEW) {
                     minecraft.thePlayer.rotationYaw = var20[0];
                     minecraft.thePlayer.rotationPitch = var20[1];
                  }

                  if (SubscriptionPhase.resolveEventPhase(this.eventPhaseSetting.getModeValue()) == hz.getEventPhase() && this.canAttack()) {
                     this.attackTarget(this.targetEntity);
                  }
               }

               this.serverRotations = new float[]{hz.getPreviousX(), hz.getCurrentX()};
               break;
            case 2:
               if (SubscriptionPhase.resolveEventPhase(this.eventPhaseSetting.getModeValue()) == hz.getEventPhase()
                  && this.isValidTarget(
                     this.targetEntity, var5, var7, this.packetModeSetting.getModeValue() == PacketMode.PRIORITY && !this.multiTargets.isEmpty()
                  )
                  && this.canAttack()) {
                  this.attackTarget(this.targetEntity);
               }

               if (var13) {
                  switch (ScaffoldEnumLookups.MODE_LOOKUP[var11.ordinal()]) {
                     case 1:
                        if (!this.blocking) {
                           this.onRender(new C08PacketPlayerBlockPlacement(var9, 255, null, 0.0F, 0.0F, 0.0F));
                        }
                        break;
                     case 2:
                     case 3:
                        if (!this.blocking) {
                           this.onRender(new C08PacketPlayerBlockPlacement(var9, -1, null, 0.0F, 0.0F, 0.0F));
                        }
                     case 4:
                     case 5:
                     default:
                        break;
                     case 6:
                        if (!this.blocking) {
                           this.onRender(new C08PacketPlayerBlockPlacement(var9, -1, var10, 0.0F, 0.0F, 0.0F));
                        }
                  }
               }

               minecraft.getItemRenderer().renderHandActive = this.blocking || var11 == ServerCompatibilityMode.FAKE && var13;
         }
      } else {
         this.toggle();
      }
   }
}
