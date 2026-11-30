package me.remix.module.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class AutoArmorDetectionModule extends Module {
   private Map<UUID, Integer> prevArmorValueMap;
   private Map<UUID, ItemStack> prevHeldItemMap = new HashMap<>();
   private Map<UUID, Boolean> prevMovingMap;
   private Map<UUID, Integer> detectionCountMap;

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      int var4 = iu.getTotalArmorValue();
      SprintDirectionDetector.getAliases();
      int var5 = this.prevArmorValueMap.getOrDefault(uUID, var4);
      boolean var6 = PlayerMovementCalculator.isEntityMoving(iu, 0.2);
      boolean var7 = this.prevMovingMap.getOrDefault(uUID, var6);
      ItemStack var8 = iu.getCurrentEquippedItem();
      ItemStack var9 = this.prevHeldItemMap.getOrDefault(uUID, var8);
      if (var4 > var5) {
         if (var7 && var6 && !this.isArmorItem(var8) && !this.isArmorItem(var9)) {
            this.detectionCountMap.put(uUID, this.detectionCountMap.getOrDefault(uUID, 0) + 1);
            return this.detectionCountMap.getOrDefault(uUID, 0) >= 3;
         }

         this.detectionCountMap.put(uUID, 0);
      }

      this.prevArmorValueMap.put(uUID, var4);
      this.prevMovingMap.put(uUID, var6);
      this.prevHeldItemMap.put(uUID, var8);
      return false;
   }

   private boolean isArmorItem(ItemStack nZ) {
      return nZ != null && nZ.getItem() instanceof ItemArmor;
   }

   @Override
   public int getModuleId() {
      return 1;
   }

   public AutoArmorDetectionModule() {
      super("AutoArmor", "AutoArmor", "Auto-Armor", ModuleCategory.COMBAT);
      this.prevArmorValueMap = new HashMap<>();
      this.prevMovingMap = new HashMap<>();
      this.detectionCountMap = new HashMap<>();
   }

   @Override
   public int getKeyBind() {
      return 6;
   }
}
