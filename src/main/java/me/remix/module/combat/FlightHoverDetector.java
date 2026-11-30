package me.remix.module.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import me.remix.util.CollisionUtils;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.player.EntityPlayer;

public class FlightHoverDetector extends Module {
   private Map<UUID, Integer> hoverTickCounts = new HashMap<>();

   public FlightHoverDetector() {
      super("FlightHover", "Flight", "Flight (Hover)", ModuleCategory.COMBAT);
   }

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      SprintDirectionDetector.getAliases();
      double var4 = Math.abs(iu.posY - iu.prevPosY);
      boolean var6 = CollisionUtils.isCollidedHorizontally(iu, 0.15, 0.025);
      if (PlayerMovementCalculator.isEntityMoving(iu, 0.075) && !iu.isInWeb && !iu.isInWater() && !iu.isInLava() && !iu.isOnLadder() && var4 < 0.005 && !var6) {
         this.hoverTickCounts.put(uUID, this.hoverTickCounts.getOrDefault(uUID, 0) + 1);
         return this.hoverTickCounts.getOrDefault(uUID, 0) > 6;
      } else {
         this.hoverTickCounts.remove(uUID);
         return false;
      }
   }

   @Override
   public int getKeyBind() {
      return 6;
   }

   @Override
   public int getModuleId() {
      return 1;
   }
}
