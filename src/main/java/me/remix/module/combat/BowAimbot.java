package me.remix.module.combat;

import java.util.ArrayList;
import me.remix.client.RemixClientBootstrap;
import me.remix.command.TargetCommand;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RayCastUtils;
import me.remix.util.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBow;
import net.minecraft.util.MathHelper;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class BowAimbot extends ToggleableModule {
   private final Setting smoothnessSetting;
   private int targetIndex;
   private final Setting animalsSetting;
   private final Setting teamsSetting;
   private final Setting neutralSetting;
   private final Setting mobsSetting;
   private float[] lastRotations;
   private final Setting invisiblesSetting;
   private final Setting playersSetting;
   private final Setting predictSetting = new Setting("Predict", this, true);
   private final Setting lockViewSetting = new Setting("Lockview", this, true);

   private static int compareEntityDistance(EntityLivingBase iC1, EntityLivingBase iC2) {
      double var2 = minecraft.thePlayer.getDistanceSqToEntity(iC1);
      double var4 = minecraft.thePlayer.getDistanceSqToEntity(iC2);
      return Double.compare(var2, var4);
   }

   public BowAimbot() {
      super("BowAimbot", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.smoothnessSetting = new Setting("Smoothness", this, 0.0, 0.0, 100.0, 1.0);
      this.playersSetting = new Setting("Players", this, true);
      this.mobsSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.neutralSetting = new Setting("Neutral", this, false);
      this.teamsSetting = new Setting("Teams", this, false);
      this.invisiblesSetting = new Setting("Invisibles", this, false);
      this.lastRotations = new float[2];
      this.targetIndex = 0;
      this.setDisplayName("Bow Aimbot");
   }

   private boolean isValidTarget(EntityLivingBase iC) {
      if (iC == null) {
         return false;
      }

      AntiBot var2 = RemixClientBootstrap.moduleManager.antiBot;
      EntityPlayerSP var3 = minecraft.thePlayer;
      boolean var4 = iC instanceof EntityPlayer;
      return iC != var3
         && !iC.isDead
         && (iC.getHealth() != 0.0F || Float.isNaN(iC.getHealth()))
         && (!iC.isInvisible() || this.invisiblesSetting.getBooleanValue())
         && (
            var4 && this.playersSetting.getBooleanValue() && (!var2.isVisible() || !var2.isBot(iC))
               || iC instanceof EntityAnimal && this.animalsSetting.getBooleanValue()
               || (iC instanceof EntityMob || iC instanceof EntityGolem || iC instanceof EntitySlime) && this.mobsSetting.getBooleanValue()
               || (iC instanceof EntityBat || iC instanceof EntitySquid || iC instanceof EntityVillager) && this.neutralSetting.getBooleanValue()
         )
         && (!var4 || !RemixClientBootstrap.nameAliasRegistry.hasAlias(iC.getName()))
         && (!RayCastUtils.isSameTeamColor(iC) || !this.teamsSetting.getBooleanValue());
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onRotationUpdate(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         ArrayList var3 = new ArrayList();

         for (Entity var5 : minecraft.theWorld.loadedEntityList) {
            if (var5 instanceof EntityLivingBase) {
               EntityLivingBase var6 = (EntityLivingBase)var5;
               if (this.isValidTarget(var6)) {
                  var3.add(var6);
               }
            }
         }

         if (!var3.isEmpty()) {
            ArrayList var16 = new ArrayList();
            int var17 = 0;

            for (int var7 = var3.size(); var17 < var7; var17++) {
               EntityLivingBase var8 = (EntityLivingBase)var3.get(var17);
               if (TargetCommand.isTarget(var8)) {
                  var16.add(var8);
               }
            }

            EntityLivingBase var15;
            if (var16.size() == 1) {
               var3 = var16;
               var15 = (EntityLivingBase)var3.get(0);
            } else {
               if (!var16.isEmpty()) {
                  var3 = var16;
               }

               var3.sort((var1x, var2x) -> compareEntityDistance((EntityLivingBase)var1x, (EntityLivingBase)var2x));
               if (this.targetIndex >= var3.size()) {
                  this.targetIndex = 0;
               }

               var15 = (EntityLivingBase)var3.get(this.targetIndex);
            }

            if ((minecraft.thePlayer.isUsingItem() || minecraft.gameSettings.keyBindTogglePerspective.pressed)
               && minecraft.thePlayer.inventory.getCurrentItem() != null
               && minecraft.thePlayer.inventory.getCurrentItem().getItem() instanceof ItemBow) {
               if (minecraft.thePlayer.canEntityBeSeen(var15)) {
                  FastBow var18 = RemixClientBootstrap.moduleManager.fastBow;
                  int var19 = var18.isVisible() ? 20 : minecraft.thePlayer.getItemInUseDuration();
                  float var20 = var19 / 20.0F;
                  var20 = (var20 * var20 + var20 * 2.0F) / 3.0F;
                  var20 = MathHelper.clamp_float(var20, 0.0F, 1.0F);
                  double var9 = var20 * 3.0F;
                  double var11 = 0.05000000074505806;
                  float[] var13 = this.lockViewSetting.getBooleanValue()
                     ? new float[]{minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch}
                     : this.lastRotations;
                  float[] var14 = RotationUtils.getRotationsToEntity(
                     var15, this.smoothnessSetting.getNumberValue(), this.predictSetting.getBooleanValue(), var13, var9, 0.05000000074505806
                  );
                  if (Double.isNaN(var14[1])) {
                     return;
                  }

                  hz.setCurrentY(var14[0]);
                  hz.setCurrentX(var14[1]);
                  if (this.lockViewSetting.getBooleanValue()) {
                     minecraft.thePlayer.rotationYaw = var14[0];
                     minecraft.thePlayer.rotationPitch = var14[1];
                  }
               } else {
                  this.targetIndex++;
                  if (this.targetIndex >= var3.size()) {
                     this.targetIndex = 0;
                  }
               }
            }
         }

         this.lastRotations = new float[]{hz.getPreviousX(), hz.getCurrentX()};
      }
   }
}
