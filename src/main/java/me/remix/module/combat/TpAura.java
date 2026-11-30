package me.remix.module.combat;

import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MathUtils;
import me.remix.util.RayCastUtils;
import me.remix.util.RenderUtils;
import me.remix.util.RotationUtils;
import me.remix.util.pathfinding.AStarPathFinder;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer.C05PacketPlayerLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class TpAura extends ToggleableModule {
   private List<Entity> targetEntities;
   private List<List<Vec3>> renderedPaths;
   private final Setting rangeSetting;
   private final Setting attacksPerSecondSetting = new Setting("APS", this, 13.0, 1.0, 20.0, 1.0);
   private final Setting maxTargetsSetting;
   private final Setting teamsSetting;

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      this.targetEntities = this.collectTargets();
      if (!this.targetEntities.isEmpty()) {
         this.targetEntities.sort(TpAura::compareEntityDistance);
         if (this.stopwatch.hasElapsedAndReset(1000L / (long)this.attacksPerSecondSetting.getNumberValue())) {
            int var3 = 0;
            if (!this.renderedPaths.isEmpty()) {
               this.renderedPaths.clear();
            }

            for (Entity var5 : this.targetEntities) {
               if (!(var3 < this.maxTargetsSetting.getNumberValue())) {
                  break;
               }

               AStarPathFinder var6 = new AStarPathFinder(new BlockPos(minecraft.thePlayer), new BlockPos(var5));
               var6.findPath();
               List var7 = var6.getPathPoints();
               if (var7.isEmpty()) {
                  return;
               }

               this.renderedPaths.add(var7);

               for (Object _obj_66 : var7) {
                  Vec3 var9 = (Vec3)_obj_66;
                  this.onKeyInput(new C04PacketPlayerPosition(var9.xCoord, var9.yCoord, var9.zCoord, true));
               }

               Vec3 var13 = ((Vec3)var7.get(var7.size() - 1)).addVector(0.0, minecraft.thePlayer.getEyeHeight(), 0.0);
               Vec3 var14 = new Vec3(var13.xCoord, var13.yCoord, var13.zCoord);
               float[] var10 = RotationUtils.getRawRotationsBetween(var5.getPositionEyes(1.0F), var14);
               this.onKeyInput(new C05PacketPlayerLook(var10[0], var10[1], true));
               minecraft.thePlayer.swingItem();
               this.onKeyInput(new C02PacketUseEntity(var5, Action.ATTACK));

               for (int var11 = var7.size() - 1; var11 >= 0; var11--) {
                  Vec3 var12 = (Vec3)var7.get(var11);
                  this.onKeyInput(new C04PacketPlayerPosition(var12.xCoord, var12.yCoord, var12.zCoord, true));
               }

               var3++;
            }
         }
      } else if (!this.renderedPaths.isEmpty()) {
         this.renderedPaths.clear();
      }
   }

   public TpAura() {
      super("TPAura", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.rangeSetting = new Setting("Range", this, 50.0, 6.0, 250.0, 1.0);
      this.maxTargetsSetting = new Setting("MaxTargets", this, 9.0, 1.0, 10.0, 1.0);
      this.teamsSetting = new Setting("Teams", this, true);
      this.targetEntities = new ArrayList<>();
      this.renderedPaths = new ArrayList<>();
      this.setDisplayName("TP Aura");
   }

   private boolean isValidTarget(Entity gL) {
      if (!(gL instanceof EntityLivingBase)) {
         return false;
      }

      EntityLivingBase var2 = (EntityLivingBase)gL;
      return var2 instanceof EntityPlayer
            && var2.getDistanceToEntity(minecraft.thePlayer) <= this.rangeSetting.getNumberValue()
            && var2 != minecraft.thePlayer
            && !var2.isInvisible()
            && !var2.isDead
            && !RemixClientBootstrap.nameAliasRegistry.hasAlias(var2.getName())
            && !RayCastUtils.isSameTeamColor(var2)
         || !this.teamsSetting.getBooleanValue();
   }

   private List<Entity> collectTargets() {
      ArrayList var2 = new ArrayList();

      for (Entity var4 : minecraft.theWorld.loadedEntityList) {
         if (this.isValidTarget(var4)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   private static int compareEntityDistance(Entity gL1, Entity gL2) {
      double var2 = MathUtils.getDistanceSqToEntity(gL1);
      double var4 = MathUtils.getDistanceSqToEntity(gL2);
      return Double.compare(var2, var4);
   }

   @EventHandler(mc = WeightedPhasedEventListener.class)
   public void onRender3D(WeightedPhasedEventListener hE) {
      if (hE.getEventPhase() == EventPhase.ENUM_VALUES) {
         for (List var4 : this.renderedPaths) {
            RenderUtils.disableTexture2D();
            GlStateManager.color(1.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(
               -minecraft.getRenderManager().getViewerPosY(), -minecraft.getRenderManager().getRenderPosY(), -minecraft.getRenderManager().getViewerPosZ()
            );
            GlStateManager.setFogStart(1.0F);
            GlStateManager.begin(3);

            for (Object _obj_147 : var4) {
               Vec3 var6 = (Vec3)_obj_147;
               GlStateManager.vertex3d(var6.xCoord, var6.yCoord, var6.zCoord);
            }

            GlStateManager.end();
            RenderUtils.enableLightmap();
         }
      }
   }
}
