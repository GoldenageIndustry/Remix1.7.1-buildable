package me.remix.module.render;

import java.awt.Color;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.command.TargetCommand;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.combat.AntiBot;
import me.remix.module.misc.AutoHypixel;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RenderUtils;
import me.remix.util.enums.HudColorTheme;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class Tracers extends ToggleableModule {
   private final Setting invisiblesSetting;
   private final Setting lineWidthSetting;
   private final Setting mobsSetting = new Setting("Line Width", this, 1.0, 1.0, 3.0, 1.0);
   private final Setting animalsSetting;
   private final Setting playersSetting = new Setting("Players", this, true);
   private final Setting neutralSetting;

   public boolean shouldTraceEntity(Entity gL) {
      AntiBot var2 = RemixClientBootstrap.moduleManager.antiBot;
      return gL != minecraft.thePlayer
         && (!gL.isInvisible() || this.invisiblesSetting.getBooleanValue())
         && (
            gL instanceof EntityPlayer && this.playersSetting.getBooleanValue() && (!var2.isVisible() || !var2.isBot(gL))
               || gL instanceof EntityAnimal && this.animalsSetting.getBooleanValue()
               || (gL instanceof EntityMob || gL instanceof EntityGolem || gL instanceof EntitySlime) && this.lineWidthSetting.getBooleanValue()
               || (gL instanceof EntityBat || gL instanceof EntitySquid || gL instanceof EntityVillager) && this.neutralSetting.getBooleanValue()
         );
   }

   public Tracers() {
      super("Tracers", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.lineWidthSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.neutralSetting = new Setting("Neutral", this, false);
      this.invisiblesSetting = new Setting("Invisibles", this, false);
   }

   @EventHandler(mc = WeightedPhasedEventListener.class)
   public void onRender3D(WeightedPhasedEventListener hE) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (hE.getEventPhase() == EventPhase.POST) {
         for (Entity var4 : minecraft.theWorld.loadedEntityList) {
            if (this.shouldTraceEntity(var4)
               && var4 != minecraft.thePlayer
               && var4.getEntityId() != -420
               && (this.invisiblesSetting.getBooleanValue() || !var4.isInvisible())) {
               label61: {
                  RenderUtils.disableTexture2D();
                  GL11.glLineWidth((float)this.mobsSetting.getNumberValue());
                  RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                  AutoHypixel var5 = RemixClientBootstrap.moduleManager.autoHypixel;
                  if (var5.isVisible() && var5.bountyHunterSetting.getBooleanValue() && var5.hasGoldAmount(var4)) {
                     Color var6 = new Color(-662245);
                     float var7 = var6.getAlpha() / 255.0F;
                     float var8 = var6.getRed() / 255.0F;
                     float var9 = var6.getGreen() / 255.0F;
                     float var10 = var6.getBlue() / 255.0F;
                     GlStateManager.color(var8, var9, var10, var7);
                     if (var2 != null) {
                        break label61;
                     }
                  }

                  if (TargetCommand.isTarget(var4)) {
                     Color var19 = HudColorTheme.getRainbowColor(15000.0, 1);
                     float var21 = var19.getAlpha() / 255.0F;
                     float var22 = var19.getRed() / 255.0F;
                     float var24 = var19.getGreen() / 255.0F;
                     float var25 = var19.getBlue() / 255.0F;
                     GlStateManager.color(var22, var24, var25, var21);
                     if (var2 != null) {
                        break label61;
                     }
                  }

                  if (RemixClientBootstrap.nameAliasRegistry.hasAlias(var4.getName())) {
                     GlStateManager.color(0.1F, 0.3F, 1.0F, 1.0F);
                     if (var2 != null) {
                        break label61;
                     }
                  }

                  GlStateManager.color(
                     1.0F - Math.min(minecraft.thePlayer.getDistanceToEntity(var4) / 100.0F, 1.0F),
                     Math.min(minecraft.thePlayer.getDistanceToEntity(var4) / 100.0F, 1.0F),
                     0.0F,
                     0.75F
                  );
               }

               double var20 = var4.lastTickPosX + (var4.posX - var4.lastTickPosX) * minecraft.timer.renderPartialTicks;
               double var23 = var4.lastTickPosY + (var4.posY - var4.lastTickPosY) * minecraft.timer.renderPartialTicks;
               double var26 = var4.lastTickPosZ + (var4.posZ - var4.lastTickPosZ) * minecraft.timer.renderPartialTicks;
               double var12 = var20 - minecraft.getRenderManager().getViewerPosY();
               double var14 = var23 - minecraft.getRenderManager().getRenderPosY();
               double var16 = var26 - minecraft.getRenderManager().getViewerPosZ();
               Vec3 var18 = new Vec3(0.0, 0.0, 1.0)
                  .rotatePitch(-((float)Math.toRadians(minecraft.thePlayer.rotationPitch)))
                  .rotateYaw(-((float)Math.toRadians(minecraft.thePlayer.rotationYaw)));
               GlStateManager.begin(3);
               GlStateManager.vertex3d((float)var18.xCoord, minecraft.thePlayer.getEyeHeight() + (float)var18.yCoord, (float)var18.zCoord);
               GlStateManager.vertex3d((float)var12, (float)var14, (float)var16);
               GlStateManager.end();
               RenderUtils.enableLightmap();
            }

            if (var2 == null) {
               break;
            }
         }
      }
   }
}
