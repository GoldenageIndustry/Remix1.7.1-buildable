package me.remix.module.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public class NoSlowdownModule extends Module {
   private Map<UUID, Integer> slowdownHitsByPlayer = new HashMap<>();

   @Override
   public int getKeyBind() {
      return 6;
   }

   @Override
   public int getModuleId() {
      return 1;
   }

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      SprintDirectionDetector.getAliases();
      ItemStack var4 = iu.getCurrentEquippedItem();
      boolean var5 = var4 != null && (var4.getItem() instanceof ItemFood || var4.getItem() instanceof ItemSword || var4.getItem() instanceof ItemBow);
      if (iu.isSprinting() && PlayerMovementCalculator.isEntityMoving(iu, 0.075) && (iu.isUsingItem() && var5 || iu.isSneaking())) {
         this.slowdownHitsByPlayer.put(uUID, this.slowdownHitsByPlayer.getOrDefault(uUID, 0) + 1);
      } else {
         this.slowdownHitsByPlayer.put(uUID, 0);
      }

      return this.slowdownHitsByPlayer.getOrDefault(uUID, 0) > 6;
   }

   public NoSlowdownModule() {
      super("NoSlowdown", "NoSlowDown", "No Slowdown", ModuleCategory.COMBAT);
   }
}
