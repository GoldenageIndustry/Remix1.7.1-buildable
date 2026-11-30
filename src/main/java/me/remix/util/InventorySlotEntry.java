package me.remix.util;

import net.minecraft.item.ItemStack;

public final class InventorySlotEntry {
   public int slotIndex;
   public ItemStack itemStack;

   public InventorySlotEntry(ItemStack nZ, int integer) {
      this.itemStack = nZ;
      this.slotIndex = integer;
   }

   InventorySlotEntry() {
   }
}
