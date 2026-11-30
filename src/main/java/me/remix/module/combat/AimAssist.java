package me.remix.module.combat;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RayCastUtils;
import net.minecraft.block.Block;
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
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AimAssist extends ToggleableModule {
   private final Setting playersSetting;
   private final Setting mobsSetting;
   private final Setting neutralSetting;
   private final Setting teamsSetting;
   private final Setting invisiblesSetting;
   private final Setting stepsSetting = new Setting("Steps", this, 3.0, 1.0, 10.0, 1.0);
   private final Setting animalsSetting;

   public AimAssist() {
      super("AimAssist", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.playersSetting = new Setting("Players", this, true);
      this.mobsSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.neutralSetting = new Setting("Neutral", this, false);
      this.teamsSetting = new Setting("Teams", this, false);
      this.invisiblesSetting = new Setting("Invisibles", this, false);
      this.setDisplayName("Aim Assist");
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

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      MovingObjectPosition var2 = minecraft.objectMouseOver;
      EntityPlayerSP var3 = minecraft.thePlayer;
      if (var3 != null && minecraft.theWorld != null && var2 != null && var2.typeOfHit == MovingObjectType.ENTITY) {
         Entity var4 = var2.entityHit;
         if (var4 instanceof EntityLivingBase) {
            EntityLivingBase var5 = (EntityLivingBase)var4;
            if (this.isValidTarget(var5)) {
               float var6 = this.calculateYawDifference(var3, var4);
               if (var6 == 0.0F / 0.0F) {
                  var3.rotationYaw = (float)(var3.rotationYaw + var6 / this.stepsSetting.getNumberValue());
               }
            }
         }
      }
   }

   private float calculateYawDifference(Entity gL1, Entity gL2) {
      double var4 = gL2.posX - gL1.posX;
      double var6 = gL2.posZ - gL1.posZ;
      double var10 = Math.toDegrees(Math.atan(var6 / var4));
      double var8;
      if (var6 < 0.0 && var4 < 0.0) {
         var8 = 90.0 + var10;
      } else if (var6 < 0.0 && var4 > 0.0) {
         var8 = -90.0 + var10;
      } else {
         var8 = Math.toDegrees(-Math.atan(var4 / var6));
      }

      return MathHelper.wrapAngleTo180_float(-(gL1.rotationYaw - (float)var8));
   }
}
