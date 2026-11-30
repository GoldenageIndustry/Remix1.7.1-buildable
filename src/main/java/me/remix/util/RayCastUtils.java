package me.remix.util;

import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import optifine.Reflector;

public final class RayCastUtils {
   private static final Minecraft mc = Minecraft.getMinecraft();

   public static MovingObjectPosition rayTraceBlocks(double double1, float float2, float[] arr) {
      Vec3 var4 = mc.thePlayer.getPositionEyes(float2);
      Vec3 var5 = mc.thePlayer.getVectorForRotation(arr[1], arr[0]);
      Vec3 var6 = var4.addVector(var5.xCoord * double1, var5.yCoord * double1, var5.zCoord * double1);
      return mc.theWorld.rayTraceBlocks(var4, var6, false, false, true);
   }

   public static boolean isSameTeamColor(EntityLivingBase iC) {
      ScorePlayerTeam var1 = (ScorePlayerTeam)mc.thePlayer.getTeam();
      ScorePlayerTeam var2 = (ScorePlayerTeam)iC.getTeam();
      if (var1 != null && var2 != null) {
         String var3 = FontRenderer.getFormatFromString(var1.getColorPrefix());
         String var4 = FontRenderer.getFormatFromString(var2.getColorPrefix());
         if (var4.length() >= 2 && var3.length() >= 2) {
            int var5 = mc.fontRendererObj.getColorCode(var3.charAt(1));
            int var6 = mc.fontRendererObj.getColorCode(var4.charAt(1));
            return var5 == var6;
         } else {
            return var1.isSameTeam(var2);
         }
      } else {
         return false;
      }
   }

   public static MovingObjectPosition rayTrace(float[] arr, double double2, boolean boolean3, float float4) {
      Entity var6 = mc.getRenderViewEntity();
      Stopwatch.getHistory();
      MovingObjectPosition var7 = null;
      if (var6 != null && mc.theWorld != null) {
         double var9 = double2;
         if (!boolean3) {
            var7 = rayTraceBlocks(var9, float4, arr);
         }

         Vec3 var11 = var6.getPositionEyes(float4);
         if (var7 != null && var7.hitVec != null) {
            var9 = var7.hitVec.distanceTo(var11);
         }

         Vec3 var12 = var6.getVectorForRotation(arr[1], arr[0]);
         Vec3 var13 = var11.addVector(var12.xCoord * var9, var12.yCoord * var9, var12.zCoord * var9);
         Entity var8 = null;
         Vec3 var14 = null;
         List var15 = mc.theWorld
            .getEntitiesInAABBexcluding(
               var6,
               var6.getEntityBoundingBox().addCoord(var12.xCoord * var9, var12.yCoord * var9, var12.zCoord * var9).expand(1.0, 1.0, 1.0),
               Predicates.and(EntitySelectors.NOT_SPECTATING)
            );
         double var16 = var9;

         for (Object var19 : var15) {
            Entity var20 = (Entity)var19;
            float var21 = var20.getCollisionBorderSize();
            AxisAlignedBB var22 = var20.getEntityBoundingBox().expand(var21, var21, var21);
            MovingObjectPosition var23 = var22.calculateIntercept(var11, var13);
            if (var22.isVecInside(var11)) {
               if (var16 >= 0.0) {
                  var8 = var20;
                  var14 = var23 == null ? var11 : var23.hitVec;
                  var16 = 0.0;
               }
            } else if (var23 != null) {
               double var24 = var11.distanceTo(var23.hitVec);
               if (var24 < var16 || var16 == 0.0) {
                  boolean var26 = false;
                  if (Reflector.ForgeEntity_canRiderInteract.exists()) {
                     var26 = Reflector.callBoolean(var20, Reflector.ForgeEntity_canRiderInteract);
                  }

                  if (var20 != var6.ridingEntity || var26) {
                     var8 = var20;
                     var14 = var23.hitVec;
                     var16 = var24;
                  } else if (var16 == 0.0) {
                     var8 = var20;
                     var14 = var23.hitVec;
                  }
               }
            }
         }

         if (var8 != null && (var16 < var9 || var7 == null)) {
            var7 = new MovingObjectPosition(var8, var14);
         }
      }

      return var7;
   }

   public static boolean isEntityInReach(float[] arr, double double2, Entity gL, float float4) {
      Entity var5 = mc.getRenderViewEntity();
      if (var5 != null && mc.theWorld != null) {
         Vec3 var6 = var5.getPositionEyes(float4);
         Vec3 var7 = var5.getVectorForRotation(arr[1], arr[0]);
         Vec3 var8 = var6.addVector(var7.xCoord * double2, var7.yCoord * double2, var7.zCoord * double2);
         float var9 = gL.getCollisionBorderSize();
         AxisAlignedBB var10 = gL.getEntityBoundingBox().expand(var9, var9, var9);
         MovingObjectPosition var11 = var10.calculateIntercept(var6, var8);
         return var11 != null && var11.hitVec.distanceTo(mc.thePlayer.getPositionEyes(float4)) <= double2;
      } else {
         return false;
      }
   }
}
