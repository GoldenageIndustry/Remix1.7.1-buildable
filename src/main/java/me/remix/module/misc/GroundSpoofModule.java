package me.remix.module.misc;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import me.remix.util.CollisionUtils;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.player.EntityPlayer;

public class GroundSpoofModule extends Module {
   private static int[] detectionTicks;
   private Map<UUID, Integer> groundHitsByPlayer;
   private final Map<UUID, Double> lastYByPlayer;
   private Map<UUID, Integer> airHitsByPlayer;

   public static int[] getDetectionTicks() {
      return detectionTicks;
   }

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      boolean var4 = CollisionUtils.isCollidedHorizontally(iu, 0.15, Math.max(this.lastYByPlayer.getOrDefault(uUID, iu.posY) - iu.posY, 0.025));
      getDetectionTicks();
      double var5 = Math.abs(iu.posY - iu.prevPosY);
      boolean var7 = iu.onGround && !var4 && PlayerMovementCalculator.isEntityMoving(iu, 0.075);
      boolean var8 = !iu.onGround && var4 && PlayerMovementCalculator.isEntityMoving(iu, 0.075) && var5 < 0.025;
      if (!iu.isRiding()) {
         if (var8) {
            this.groundHitsByPlayer.put(uUID, this.airHitsByPlayer.getOrDefault(uUID, 0) + 1);
         } else {
            this.groundHitsByPlayer.remove(uUID);
         }

         if (var7) {
            this.airHitsByPlayer.put(uUID, this.airHitsByPlayer.getOrDefault(uUID, 0) + 1);
         } else {
            this.airHitsByPlayer.remove(uUID);
         }
      }

      this.lastYByPlayer.put(uUID, iu.posY);
      return this.groundHitsByPlayer.getOrDefault(uUID, 0) > 7 || this.airHitsByPlayer.getOrDefault(uUID, 0) > 7;
   }

   public GroundSpoofModule() {
      super("GroundSpoof", "GroundSpoof", "Ground-Spoof", ModuleCategory.MISC);
      getDetectionTicks();
      this.lastYByPlayer = new HashMap<>();
      this.groundHitsByPlayer = new HashMap<>();
      this.airHitsByPlayer = new HashMap<>();
   }

   @Override
   public int getKeyBind() {
      return 5;
   }

   @Override
   public int getModuleId() {
      return 1;
   }

   public static void setDetectionTicks(int[] arr) {
      detectionTicks = arr;
   }

   static {
      setDetectionTicks(new int[3]);
   }
}
