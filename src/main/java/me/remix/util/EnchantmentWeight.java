package me.remix.util;

import net.minecraft.enchantment.Enchantment;

public enum EnchantmentWeight {
   THORNS(Enchantment.unbreaking, 25),
   SILK_TOUCH(Enchantment.efficiency, 50),
   EFFICIENCY(Enchantment.silkTouch, 25),
   AQUA_AFFINITY(Enchantment.fortune, 25),
   PROJECTILE_PROTECTION(Enchantment.protection, 100),
   BLAST_PROTECTION(Enchantment.fireProtection, 50),
   BANE_OF_ARTHROPODS(Enchantment.blastProtection, 30),
   FEATHER_FALLING(Enchantment.projectileProtection, 30),
   SHARPNESS(Enchantment.respiration, 20),
   SMITE(Enchantment.aquaAffinity, 30),
   DEPTH_STRIDER(Enchantment.featherFalling, 50),
   KNOCKBACK(Enchantment.thorns, 40),
   RESPIRATION(Enchantment.depthStrider, 30),
   FIRE_ASPECT(Enchantment.sharpness, 100),
   UNBREAKING(Enchantment.smite, 50),
   FIRE_PROTECTION(Enchantment.baneOfArthropods, 20),
   FORTUNE(Enchantment.knockback, 75),
   PROTECTION(Enchantment.fireAspect, 80),
   LOOTING(Enchantment.looting, 40);

   private final int weight;
   private static final EnchantmentWeight[] VALUES = new EnchantmentWeight[]{
      THORNS,
      SILK_TOUCH,
      EFFICIENCY,
      AQUA_AFFINITY,
      PROJECTILE_PROTECTION,
      BLAST_PROTECTION,
      BANE_OF_ARTHROPODS,
      FEATHER_FALLING,
      SHARPNESS,
      SMITE,
      DEPTH_STRIDER,
      KNOCKBACK,
      RESPIRATION,
      FIRE_ASPECT,
      UNBREAKING,
      FIRE_PROTECTION,
      FORTUNE,
      PROTECTION,
      LOOTING
   };
   private final Enchantment enchantment;

   public int getWeight() {
      return this.weight;
   }

   public Enchantment getEnchantment() {
      return this.enchantment;
   }

   EnchantmentWeight(Enchantment gV, int integer4) {
      this.enchantment = gV;
      this.weight = integer4;
   }

   public static int getWeightForEnchantment(Enchantment gV) {
      Stopwatch.getHistory();
      EnchantmentWeight[] var2 = values();
      int var3 = 0;

      for (int var4 = var2.length; var3 < var4; var3++) {
         EnchantmentWeight var5 = var2[var3];
         if (var5.getEnchantment() == gV) {
            return var5.getWeight();
         }
      }

      return 0;
   }
}
