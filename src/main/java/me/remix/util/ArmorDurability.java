package me.remix.util;

import net.minecraft.item.ItemArmor.ArmorMaterial;

public enum ArmorDurability {
   enumSelf3(ArmorMaterial.LEATHER, 50),
   enumSelf5(ArmorMaterial.GOLD, 100),
   enumSelf2(ArmorMaterial.CHAIN, 200),
   enumSelf4(ArmorMaterial.IRON, 300),
   enumSelf1(ArmorMaterial.DIAMOND, 400);

   private static final ArmorDurability[] VALUES = new ArmorDurability[]{enumSelf3, enumSelf5, enumSelf2, enumSelf4, enumSelf1};
   private final int durability;
   private final ArmorMaterial armorMaterial;

   public int getDurability() {
      return this.durability;
   }

   public ArmorMaterial getArmorMaterial() {
      return this.armorMaterial;
   }

   public static int getDurabilityForMaterial(ArmorMaterial jD) {
      ArmorDurability[] var2 = values();
      Stopwatch.getHistory();
      int var3 = 0;

      for (int var4 = var2.length; var3 < var4; var3++) {
         ArmorDurability var5 = var2[var3];
         if (var5.getArmorMaterial() == jD) {
            return var5.getDurability();
         }
      }

      return 0;
   }

   ArmorDurability(ArmorMaterial jD, int integer4) {
      this.durability = integer4;
      this.armorMaterial = jD;
   }
}
