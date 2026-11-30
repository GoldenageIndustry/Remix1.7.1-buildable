package me.remix.module.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import me.remix.util.RotationUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;

public class PredictionModule extends Module {
   private Map<UUID, Integer> detectionCountMap;
   private Map<UUID, Vec3> prevMotionMap = new HashMap<>();

   @Override
   public int getModuleId() {
      return 1;
   }

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      SprintDirectionDetector.getAliases();
      float var4 = iu.rotationYawHead;
      float var5 = iu.prevRotationYawHead;
      Vec3 var6 = new Vec3(iu.posX - iu.prevPosX, iu.posZ - iu.prevPosY, iu.posZ - iu.prevPosZ);
      Vec3 var7 = this.prevMotionMap.getOrDefault(uUID, var6);
      if (RotationUtils.getAngleDifference(var4, var5) > 45.0F && var6 != var7) {
         double var8 = var6.xCoord;
         double var10 = var6.yCoord;
         double var12 = var6.zCoord;
         double var14 = var7.xCoord;
         double var16 = var7.yCoord;
         double var18 = var7.zCoord;
         if (var8 != 0.0 && var12 != 0.0 && var8 == var14 && var12 == var18 && var10 == var16) {
            this.detectionCountMap.put(uUID, this.detectionCountMap.getOrDefault(uUID, 0) + 1);
         } else {
            this.detectionCountMap.put(uUID, 0);
         }
      }

      this.prevMotionMap.put(uUID, var6);
      return this.detectionCountMap.getOrDefault(uUID, 0) > 1;
   }

   public PredictionModule() {
      super("Prediction", "Prediction", "Movement-Prediction", ModuleCategory.COMBAT);
      this.detectionCountMap = new HashMap<>();
   }

   @Override
   public int getKeyBind() {
      return 6;
   }
}
