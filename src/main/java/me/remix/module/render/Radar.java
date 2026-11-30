package me.remix.module.render;

import java.awt.Color;
import java.util.Map.Entry;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.misc.AutoHypixel;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RenderUtils;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.renderer.WorldRenderer;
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
import org.lwjgl.opengl.GL11;

public final class Radar extends ToggleableModule {
   private final Setting mobsSetting;
   private final Setting throughWallsSetting;
   private final Setting outOfViewSetting;
   private final Setting playersSetting;
   private final Setting invisiblesSetting;
   private final Setting animalsSetting;
   private final Setting distanceSetting;
   private final Setting radiusSetting = new Setting("Radius", this, 30.0, 10.0, 100.0, 1.0);
   private final Setting sizeSetting = new Setting("Size", this, 5.0, 5.0, 20.0, 1.0);
   private final Setting neutralSetting;

   public Radar() {
      super("OnScreenRadar", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.distanceSetting = new Setting("Distance", this, 150.0, 10.0, 300.0, 1.0);
      this.throughWallsSetting = new Setting("ThroughWalls", this, true);
      this.outOfViewSetting = new Setting("OutOfView", this, true);
      this.playersSetting = new Setting("Players", this, true);
      this.mobsSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.neutralSetting = new Setting("Neutral", this, false);
      this.invisiblesSetting = new Setting("Invisibles", this, false);
      this.setDisplayName("On Screen Radar");
   }

   public boolean isRadarTarget(Entity gL) {
      return gL != minecraft.thePlayer
         && minecraft.thePlayer.getDistanceToEntity(gL) <= this.distanceSetting.getNumberValue()
         && (this.throughWallsSetting.getBooleanValue() || minecraft.thePlayer.canEntityBeSeen(gL))
         && (!gL.isInvisible() || this.invisiblesSetting.getBooleanValue())
         && (
            gL instanceof EntityPlayer && this.playersSetting.getBooleanValue()
               || gL instanceof EntityAnimal && this.animalsSetting.getBooleanValue()
               || (gL instanceof EntityMob || gL instanceof EntityGolem || gL instanceof EntitySlime) && this.mobsSetting.getBooleanValue()
               || (gL instanceof EntityBat || gL instanceof EntitySquid || gL instanceof EntityVillager) && this.neutralSetting.getBooleanValue()
         );
   }

   @EventHandler(mc = Render2DEvent.class)
   public void onRender2D(Render2DEvent lpT2) {
      int var3 = lpT2.getScaledWidth();
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      int var4 = lpT2.getScaledHeight();
      String var2 = var10000;
      GL11.glEnable(3042);
      GL11.glLineWidth(1.0F);
      GL11.glEnable(2848);
      GL11.glTranslatef(var3 / 2.0F, var4 / 2.0F, 0.0F);

      for (Entry var6 : RemixClientBootstrap.moduleManager.trajectories.entityProjectionMap.entrySet()) {
         EntityLivingBase var7 = (EntityLivingBase)var6.getKey();
         if (this.isRadarTarget(var7)) {
            double[][] var8 = (double[][])var6.getValue();
            double var9 = -1.0;
            double var11 = -1.0;
            double var13 = -1.0;
            double var15 = -1.0;
            double var17 = -1.0;
            double var19 = -1.0;

            for (double[] var23 : var8) {
               var9 = var23[0];
               var11 = var23[1];
               var13 = var23[2];
               var15 = var23[0];
               var17 = var23[1];
               var19 = var23[2];
               if (var2 == null) {
                  break;
               }
            }

            double var40 = (var9 + var15) / 2.0;
            double var25 = (var11 + var17) / 2.0;
            boolean var27 = var13 <= -10.0 || var13 >= 1.0 || var19 <= -10.0 || var19 >= 1.0;
            boolean var28 = var9 < 0.0 || var11 < 0.0 || var9 > var3 * 2 || var11 > var4 * 2;
            if (!this.outOfViewSetting.getBooleanValue() || var27 || var28) {
               float var32;
               label62: {
                  Vector2f var29 = new Vector2f((int)var40 - var3 / 2, (int)var25 - var4 / 2);
                  Vector2f var30 = new Vector2f(var29.x - var3 / 2.0F, var29.y - var4 / 2.0F);
                  Vector2f var31 = new Vector2f(0.0F, 1.0F);
                  var32 = var30.angle(var31);
                  if (var30.x < 0.0F) {
                     var32 = (float)Math.toDegrees(var32) - 180.0F;
                     if (var2 != null) {
                        break label62;
                     }
                  }

                  var32 = (float)(-Math.toDegrees(var32)) + 180.0F;
               }

               if (var27) {
                  var32 -= 180.0F;
               }

               GL11.glRotated(var32, 0.0, 0.0, 1.0);
               RemixClientBootstrap var41 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               AutoHypixel var33 = RemixClientBootstrap.moduleManager.autoHypixel;
               int var34 = WorldRenderer.withAlpha(-662245, 0.75F);
               boolean var35 = var33.isVisible() && var33.bountyHunterSetting.getBooleanValue() && var33.hasGoldAmount(var7);
               int var36 = (int)(Math.min(minecraft.thePlayer.getDistanceToEntity(var7), 50.0F) / 50.0F * 255.0F);
               int var37 = var35 ? var34 : new Color(255 - var36, var36, 0).getRGB();
               double var38 = this.sizeSetting.getNumberValue();
               RenderUtils.drawCircle(-1.5, -this.radiusSetting.getNumberValue() - 1.5, var38, true, var37);
               GL11.glRotated(-var32, 0.0, 0.0, 1.0);
            }
         }

         if (var2 == null) {
            break;
         }
      }

      GL11.glTranslatef(-(var3 / 2.0F), -(var4 / 2.0F), 0.0F);
   }
}
