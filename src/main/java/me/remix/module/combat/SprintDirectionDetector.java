package me.remix.module.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import me.remix.util.CollisionUtils;
import me.remix.util.RotationUtils;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;

public class SprintDirectionDetector extends Module {
   private Map<UUID, Integer> violationCounts;
   private static String[] ALIASES;
   private Map<UUID, Float> lastYawDifferences = new HashMap<>();

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      boolean var4 = CollisionUtils.isCollidedHorizontally(iu, 0.15, 0.02);
      float var5 = RotationUtils.getRawRotationsBetween(iu.getPositionVector(), new Vec3(iu.prevPosX, iu.prevPosY, iu.prevPosZ))[0];
      float var6 = Math.abs(RotationUtils.getAngleDifference(iu.rotationYawHead, iu.prevRotationYawHead));
      getAliases();
      float var7 = RotationUtils.getAngleDifference(var5, iu.rotationYawHead);
      if (PlayerMovementCalculator.isEntityMoving(iu, 0.02) && iu.isSprinting() && iu.hurtTime == 0 && var4 && var7 > 90.0F + var6) {
         this.violationCounts.put(uUID, this.violationCounts.getOrDefault(uUID, 0) + 1);
      } else {
         this.violationCounts.remove(uUID);
      }

      this.lastYawDifferences.put(uUID, var6);
      return this.violationCounts.getOrDefault(uUID, 0) >= 8;
   }

   @Override
   public int getModuleId() {
      return 1;
   }

   @Override
   public int getKeyBind() {
      return 6;
   }

   public static void setAliases(String[] arr) {
      ALIASES = arr;
   }

   public static String[] getAliases() {
      return ALIASES;
   }

   public SprintDirectionDetector() {
      super("SprintDirection", "SprintDirection", "Omni-Sprint", ModuleCategory.COMBAT);
      this.violationCounts = new HashMap<>();
   }

   static {
      setAliases(null);
   }
}
