package me.remix.util.target;

import me.remix.module.combat.KillAura;
import me.remix.util.InventoryUtils;
import me.remix.util.RotationUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import xyz.vladymyr.velix.util.function.StringSupplier;
import xyz.vladymyr.velix.util.function.TriFunction;

public enum TargetSortMode implements StringSupplier {
   ANGLE("Angle", TargetSortMode::compareAngle),
   DISTANCE("Distance", TargetSortMode::compareDistance),
   HEALTH("Health", TargetSortMode::compareHealth),
   SMART("Smart", TargetSortMode::compareSmart),
   HURTTIME("HurtTime", TargetSortMode::compareHurtTime);

   private String displayName;
   private static final TargetSortMode[] ENUM_VALUES = new TargetSortMode[]{ANGLE, DISTANCE, HEALTH, SMART, HURTTIME};
   private TriFunction<EntityLivingBase, EntityLivingBase, float[], Integer> comparatorFunction;

   public int compare(EntityLivingBase iC1, EntityLivingBase iC2, float[] arr) {
      return this.comparatorFunction.apply(iC1, iC2, arr);
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   private static Integer compareDistance(EntityLivingBase iC1, EntityLivingBase iC2, float[] arr) {
      double var3 = iC1.getDistanceToEntity(Minecraft.getMinecraft().thePlayer);
      double var5 = iC2.getDistanceToEntity(Minecraft.getMinecraft().thePlayer);
      return Double.compare(var3, var5);
   }

   private static Integer compareSmart(EntityLivingBase iC1, EntityLivingBase iC2, float[] arr) {
      EntityPlayerSP var3 = KillAura.getRotationHandler().thePlayer;
      float var4 = InventoryUtils.calculateFinalDamage(iC1, var3.getHeldItem());
      float var5 = iC1.getHealth();
      float var6 = var5 - var4;
      float var7 = InventoryUtils.calculateFinalDamage(iC2, var3.getHeldItem());
      float var8 = iC2.getHealth();
      float var9 = var8 - var7;
      return Float.compare(var6, var9);
   }

   private static Integer compareHealth(EntityLivingBase iC1, EntityLivingBase iC2, float[] arr) {
      double var3 = iC1.getHealth();
      double var5 = iC2.getHealth();
      return Double.compare(var3, var5);
   }

   private static Integer compareHurtTime(EntityLivingBase iC1, EntityLivingBase iC2, float[] arr) {
      double var3 = iC1.hurtTime;
      double var5 = iC2.hurtTime;
      return Double.compare(var3, var5);
   }

   TargetSortMode(String string3, TriFunction<EntityLivingBase, EntityLivingBase, float[], Integer> adI) {
      this.comparatorFunction = adI;
      this.displayName = string3;
   }

   private static Integer compareAngle(EntityLivingBase iC1, EntityLivingBase iC2, float[] arr) {
      float var3 = RotationUtils.getYawToEntity(iC1);
      float var4 = RotationUtils.getYawToEntity(iC2);
      return Float.compare(var3, var4);
   }
}
