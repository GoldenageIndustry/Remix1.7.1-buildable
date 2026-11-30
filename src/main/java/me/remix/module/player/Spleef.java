package me.remix.module.player;

import java.util.ArrayList;
import java.util.List;
import me.remix.alt.ProxyServerEntry;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MotionPhaseOrdinalMap;
import me.remix.util.RotationUtils;
import net.minecraft.block.BlockSnowBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class Spleef extends ToggleableModule {
   private final Setting rangeSetting = new Setting("Range", this, 5.0, 1.0, 6.0, 1.0);
   private EntityPlayer targetPlayer;
   private BlockPos targetSnowPos;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotionPhase(PositionPhasedEventListener hz) {
      switch (MotionPhaseOrdinalMap.ORDINAL_LOOKUP[hz.getEventPhase().ordinal()]) {
         case 1:
            List var3 = this.getNearbyPlayers(this.rangeSetting.getNumberValue());
            if (!var3.isEmpty()) {
               this.targetPlayer = (EntityPlayer)var3.get(0);
               List var4 = this.sortSnowBlocksByDistance(this.targetPlayer, this.findNearbySnowBlocks(this.targetPlayer, 4));
               if (!var4.isEmpty()) {
                  this.targetSnowPos = (BlockPos)var4.get(0);
                  float[] var5 = RotationUtils.getRotationsToVec(new Vec3(this.targetSnowPos));
                  hz.setCurrentY(var5[0]);
                  hz.setCurrentX(var5[1]);
               }
            }

            this.targetPlayer = null;
            this.targetSnowPos = null;
         case 2:
            if (this.targetPlayer != null && this.targetSnowPos != null) {
               minecraft.thePlayer.swingItem();
               minecraft.playerController
                  .clickBlock(this.targetSnowPos, EnumFacing.getHorizontal((int)RotationUtils.getRotationsToVec(new Vec3(this.targetSnowPos))[0]));
            }
      }
   }

   private static int comparePlayerDistance(EntityPlayer iu1, EntityPlayer iu2) {
      float var2 = iu1.getDistanceToEntity(minecraft.thePlayer);
      float var3 = iu2.getDistanceToEntity(minecraft.thePlayer);
      return Float.compare(var2, var3);
   }

   private List<EntityPlayer> sortPlayersByDistance(List<EntityPlayer> list) {
      list.sort(Spleef::comparePlayerDistance);
      return list;
   }

   public Spleef() {
      super("Spleef", CategoryPanelState.create(ClientModuleCategory.PLAYER));
   }

   private static int compareBlockDistance(EntityPlayer iu, BlockPos xw2, BlockPos xw3) {
      double var3 = iu.getDistanceSq(xw2);
      double var5 = iu.getDistanceSq(xw3);
      return Double.compare(var3, var5);
   }

   private List<EntityPlayer> getNearbyPlayers(double double1) {
      ProxyServerEntry.isInitialized();
      ArrayList var4 = new ArrayList();

      for (Entity var6 : minecraft.theWorld.loadedEntityList) {
         if (var6 instanceof EntityPlayer && var6 != minecraft.thePlayer) {
            EntityPlayer var7 = (EntityPlayer)var6;
            if (var7.getDistanceToEntity(minecraft.thePlayer) <= double1) {
               var4.add(var7);
            }
         }
      }

      return this.sortPlayersByDistance(var4);
   }

   private List<BlockPos> sortSnowBlocksByDistance(EntityPlayer iu, List<BlockPos> list) {
      list.sort((xw2, xw3) -> compareBlockDistance(iu, xw2, xw3));
      return list;
   }

   private List<BlockPos> findNearbySnowBlocks(EntityPlayer iu, int integer) {
      ProxyServerEntry.isInitialized();
      ArrayList var4 = new ArrayList();
      int var5 = -integer;
      if (var5 < integer) {
         int var6 = integer;
         if (var6 > -integer) {
            int var7 = -integer;
            if (var7 < integer) {
               double var8 = iu.posX + var5;
               double var10 = iu.posY + var6;
               double var12 = iu.posZ + var7;
               BlockPos var14 = new BlockPos(var8, var10, var12);
               if (iu.getDistanceSq(var14) <= integer && minecraft.theWorld.getBlockState(var14).getBlock() instanceof BlockSnowBlock) {
                  var4.add(var14);
               }

               var7++;
            }

            var6--;
         }

         var5++;
      }

      return var4;
   }
}
