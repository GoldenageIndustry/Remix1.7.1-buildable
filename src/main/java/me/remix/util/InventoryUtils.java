package me.remix.util;

import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEnchantmentTable;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockNote;
import net.minecraft.block.BlockPackedIce;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;

public final class InventoryUtils {
   private static final Minecraft MINECRAFT = Minecraft.getMinecraft();

   public static int findBestSwordHotbarIndex() {
      EntityPlayerSP var1 = MINECRAFT.thePlayer;
      Stopwatch.getHistory();
      InventoryPlayer var2 = var1.inventory;
      int var3 = var2.currentItem;
      int var4 = -1;
      float var5 = 1.0F;

      for (int var6 = 0; var6 < 9; var6++) {
         var2.currentItem = var6;
         ItemStack var7 = var1.getHeldItem();
         if (var7 != null) {
            float var8 = getSwordDamage(var7);
            if (var8 > var5) {
               var5 = var8;
               var4 = var6;
            }
         }
      }

      return var4 != -1 ? var4 : var3;
   }

   public static int getEnchantmentWeight(ItemStack nZ) {
      if (nZ == null) {
         return 0;
      }

      int var2 = 0;
      NBTTagList var3 = nZ.getEnchantmentTagList();
      if (var3 != null) {
         int var4 = 0;

         for (int var5 = var3.tagCount(); var4 < var5; var4++) {
            NBTTagCompound var6 = var3.getCompoundTagAt(var4);
            int var7 = var6.getInteger("lvl");
            int var8 = var6.getInteger("id");
            var2 += EnchantmentWeight.getWeightForEnchantment(Enchantment.getEnchantmentById(var8)) * var7;
         }
      }

      return var2;
   }

   public static ItemStack[] findBestArmorInContainers(List<Container> list) {
      ItemStack[] var2 = new ItemStack[4];
      Stopwatch.getHistory();
      int var3 = 0;

      for (int var4 = list.size(); var3 < var4; var3++) {
         List var5 = list.get(var3).inventorySlots;
         int var6 = 0;

         for (int var7 = var5.size(); var6 < var7; var6++) {
            Slot var8 = (Slot)var5.get(var6);
            if (var8.getHasStack()) {
               ItemStack var9 = var8.getStack();
               Item var10 = var9.getItem();
               if (var10 instanceof ItemArmor) {
                  ItemArmor var11 = (ItemArmor)var10;
                  int var12 = var11.armorType;
                  ItemStack var13 = var2[var12];
                  if (var13 == null || getArmorProtectionValue(var9) > getArmorProtectionValue(var13)) {
                     var2[var12] = var9;
                  }
               }
            }
         }
      }

      return var2;
   }

   public static <I extends Item> InventorySlotEntry findMatchingSlotInRange(I mZ, int integer2, int integer3) {
      return findMatchingHotbarSlot(mZ, integer2, integer3, InventoryUtils::isThrowablePotion);
   }

   public static double getArmorProtectionValue(ItemStack nZ) {
      int var1 = ((ItemArmor)nZ.getItem()).damageReduceAmount;
      var1 += EnchantmentHelper.getEnchantmentModifierDamage(new ItemStack[]{nZ}, DamageSource.causePlayerDamage(MINECRAFT.thePlayer));
      return var1;
   }

   public static InventorySlotEntry findBestToolForBlockInRange(BlockPos xw, int integer2, int integer3) {
      IBlockState var4 = MINECRAFT.theWorld.getBlockState(xw);
      EntityPlayerSP var5 = MINECRAFT.thePlayer;
      Container var6 = var5.inventoryContainer;
      Stopwatch.getHistory();
      float var7 = 1.0F;
      InventorySlotEntry var8 = new InventorySlotEntry(var5.getCurrentEquippedItem(), var5.inventory.currentItem + 36);

      for (int var9 = integer3; var9 >= integer2; var9--) {
         ItemStack var10 = var6.getSlot(var9).getStack();
         if (var10 != null && var4 != Blocks.air && getBlockBreakSpeed(var4, var10) > var7) {
            var8 = new InventorySlotEntry(var10, var9);
            var7 = getBlockBreakSpeed(var4, var10);
         }
      }

      return var8;
   }

   private static float getBlockBreakSpeed(IBlockState dF, ItemStack nZ) {
      float var2 = nZ.getStrVsBlock(dF.getBlock());
      int var3 = Enchantment.efficiency.effectId;
      if (var2 != 1.0F && EnchantmentHelper.getEnchantments(nZ).containsKey(var3)) {
         int var4 = EnchantmentHelper.getEnchantmentLevel(var3, nZ);
         return var2 + (var4 * var4 + 1);
      } else {
         return var2;
      }
   }

   public static float getAttackDamageAgainstEntity(ItemStack nZ, Entity gL) {
      Stopwatch.getHistory();
      float var3 = 1.0F;
      if (nZ != null) {
         Multimap var4 = nZ.getAttributeModifiers();
         if (!var4.isEmpty()) {
            for (Object _obj_172 : var4.get(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName())) {
               AttributeModifier var7 = (AttributeModifier)_obj_172;
               var3 = (float)(var3 + var7.getAmount());
            }
         }
      }

      EnumCreatureAttribute var8 = gL instanceof EntityLivingBase ? ((EntityLivingBase)gL).getCreatureAttribute() : EnumCreatureAttribute.UNDEFINED;
      return var3 + EnchantmentHelper.func_152377_a(nZ, var8);
   }

   public static void clickContainerSlot(GuiContainer pu, int integer2, int integer3, int integer4) {
      Slot var4 = pu.inventorySlots.getSlot(integer2);
      pu.handleMouseClick(var4, var4.slotNumber, integer3, integer4);
   }

   public static <I extends Item, A extends I> InventorySlotEntry findMatchingHotbarSlot(I mZ, Predicate<A> predicate) {
      EntityPlayerSP var3 = MINECRAFT.thePlayer;
      InventoryPlayer var4 = var3.inventory;
      InventorySlotEntry var5 = new InventorySlotEntry(var3.getCurrentEquippedItem(), var4.currentItem + 36);
      Stopwatch.getHistory();

      for (byte var6 = 0; var6 < 9; var6++) {
         var4.currentItem = var6;
         ItemStack var7 = var3.getHeldItem();
         if (var7 != null) {
            Item var8 = var7.getItem();
            if (var8 == mZ && predicate.test((A)var8)) {
               var5 = new InventorySlotEntry(var7, var6);
            }
         }
      }

      return var5;
   }

   public static double getItemAttackDamage(ItemStack nZ) {
      double var1 = 0.0;
      if (nZ != null) {
         Optional var3 = Optional.empty();
         Collection var4 = nZ.getAttributeModifiers().values();
         Iterator var5 = var4.iterator();
         if (var5.hasNext()) {
            AttributeModifier var6 = (AttributeModifier)var5.next();
            var3 = Optional.of(var6);
         }

         if (var3.isPresent()) {
            var1 = ((AttributeModifier)var3.get()).getAmount();
         }

         var1 += EnchantmentHelper.func_152377_a(nZ, EnumCreatureAttribute.UNDEFINED);
      }

      return var1;
   }

   public static ItemStack[] findBestArmorInOpenContainer() {
      ItemStack[] var1 = new ItemStack[4];
      Stopwatch.getHistory();
      Container var2 = MINECRAFT.thePlayer.inventoryContainer;
      if (var2 != null) {
         List var3 = var2.inventorySlots;
         int var4 = 0;

         for (int var5 = var3.size(); var4 < var5; var4++) {
            Slot var6 = (Slot)var3.get(var4);
            if (var6.getHasStack()) {
               ItemStack var7 = var6.getStack();
               Item var8 = var7.getItem();
               if (var8 instanceof ItemArmor) {
                  ItemArmor var9 = (ItemArmor)var8;
                  int var10 = var9.armorType;
                  ItemStack var11 = var1[var10];
                  if (var11 == null || getArmorProtectionValue(var7) > getArmorProtectionValue(var11)) {
                     var1[var10] = var7;
                  }
               }
            }
         }
      }

      return var1;
   }

   public static <I extends Item> InventorySlotEntry findItemSlot(I mZ) {
      return findMatchingHotbarSlot(mZ, InventoryUtils::isPotionItem);
   }

   private static boolean isThrowablePotion(Item mZ) {
      return true;
   }

   private static boolean isPotionItem(Item mZ) {
      return true;
   }

   public static InventorySlotEntry findBestToolForBlock(BlockPos xw) {
      IBlockState var2 = MINECRAFT.theWorld.getBlockState(xw);
      EntityPlayerSP var3 = MINECRAFT.thePlayer;
      Container var4 = var3.inventoryContainer;
      InventorySlotEntry var5 = new InventorySlotEntry(var3.getCurrentEquippedItem(), var3.inventory.currentItem + 36);
      float var6 = 0.1F;
      Stopwatch.getHistory();

      for (int var7 = 36; var7 < 45; var7++) {
         ItemStack var8 = var4.getSlot(var7).getStack();
         if (var8 != null && var2 != Blocks.air && getBlockBreakSpeed(var2, var8) > var6) {
            var5 = new InventorySlotEntry(var8, var7 - 36);
            var6 = getBlockBreakSpeed(var2, var8);
         }
      }

      return var5;
   }

   public static float calculateFinalDamage(EntityLivingBase iC, ItemStack nZ) {
      return calculateFinalDamage(iC, nZ, 0.0F);
   }

   public static float getSwordDamage(ItemStack nZ) {
      return getAttackDamageAgainstEntity(nZ, null);
   }

   public static float calculateFinalDamage(EntityLivingBase iC, ItemStack nZ, float float3) {
      Stopwatch.getHistory();
      EntityPlayerSP var4 = MINECRAFT.thePlayer;
      DamageSource var5 = DamageSource.causePlayerDamage(var4);
      float var6 = (float)var4.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue();
      if (iC.isEntityInvulnerable(var5) || MINECRAFT.theWorld.isRemote || iC == var4) {
         return 0.0F;
      }

      if (nZ == null) {
         return var6;
      }

      Multimap var7 = nZ.getAttributeModifiers();

      for (Object _obj_310 : var7.get(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName())) {
         AttributeModifier var10 = (AttributeModifier)_obj_310;
         var6 = (float)(var6 + var10.getAmount());
      }

      float var15 = EnchantmentHelper.func_152377_a(nZ, iC.getCreatureAttribute());
      if (!(var6 > 0.0F) && !(var15 > 0.0F)) {
         return 0.0F;
      }

      boolean var16 = var4.velocityChanged;
      boolean var11 = var16
         && var4.fallDistance > 0.0F
         && !var4.onGround
         && !var4.isOnLadder()
         && !var4.isInWater()
         && !var4.isPotionActive(Potion.blindness)
         && !var4.isRiding();
      var11 = var11 && !var4.isSprinting();
      if (var11) {
         var6 *= 1.5F;
      }

      var6 += var15;
      if (iC.hurtResistantTime > iC.maxHurtResistantTime / 2.0F && var6 <= iC.lastDamage) {
         return 0.0F;
      }

      var6 = iC.applyArmorCalculations(var5, var6);
      var6 = iC.applyPotionDamageCalculations(var5, var6);
      return Math.max(var6 - iC.getAbsorptionAmount(), 0.0F);
   }

   public static <T> InventorySlotEntry findBestSlotByComparator(T object, Comparator comparator) {
      Stopwatch.getHistory();
      InventorySlotEntry var3 = new InventorySlotEntry();
      ArrayList var4 = new ArrayList<>(MINECRAFT.thePlayer.inventoryContainer.inventorySlots);
      Collections.reverse(var4);

      for (Object _obj_348 : var4) {
         Slot var6 = (Slot)_obj_348;
         ItemStack var7 = var6.getStack();
         if (var7 != null && var7.getItem().getClass().equals(object)) {
            int var8 = comparator.compare(var7, var3.itemStack);
            if (var8 > 0 || var8 == 0 && getEnchantmentWeight(var7) > getEnchantmentWeight(var3.itemStack)) {
               var3 = new InventorySlotEntry(var7, var6.slotNumber);
            }
         }
      }

      return var3;
   }

   public static boolean isArmorPiece(ItemStack nZ) {
      if (nZ != null && nZ.getItem() instanceof ItemPotion) {
         ItemPotion var2 = (ItemPotion)nZ.getItem();
         if (ItemPotion.isSplash(nZ.getItemDamage()) && var2.hasEffect(nZ)) {
            Potion[] var3 = Potion.potionTypes;
            List var4 = ((ItemPotion)nZ.getItem()).getEffects(nZ);
            int var5 = 0;

            for (int var6 = var4.size(); var5 < var6; var5++) {
               Potion var7 = var3[((PotionEffect)var4.get(var5)).getPotionID()];
               if (var7.isBadEffect()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean isEdibleItem(Item mZ) {
      if (!(mZ instanceof ItemBlock)) {
         return false;
      }

      Block var1 = ((ItemBlock)mZ).getBlock();
      return (var1.isFullBlock() || var1 instanceof BlockIce || var1 instanceof BlockPackedIce || var1 instanceof BlockGlass)
         && !(var1 instanceof BlockNote)
         && !(var1 instanceof BlockSand)
         && !(var1 instanceof BlockTNT)
         && !(var1 instanceof BlockFurnace)
         && !(var1 instanceof BlockEnchantmentTable)
         && var1 != Blocks.crafting_table;
   }

   public static int getArmorTypeIndex(ItemStack nZ) {
      Item var1 = nZ.getItem();
      if (!(var1 instanceof ItemArmor)) {
         return 0;
      }

      ItemArmor var2 = (ItemArmor)var1;
      ArmorMaterial var3 = var2.getArmorMaterial();
      int var4 = ArmorDurability.getDurabilityForMaterial(var3);
      int var5 = getEnchantmentWeight(nZ);
      return var4 + var5;
   }

   public static <I extends Item, A extends I> InventorySlotEntry findMatchingHotbarSlot(I mZ, int integer2, int integer3, Predicate<A> predicate) {
      EntityPlayerSP var5 = MINECRAFT.thePlayer;
      InventoryPlayer var6 = var5.inventory;
      Container var7 = var5.inventoryContainer;
      Stopwatch.getHistory();
      InventorySlotEntry var8 = new InventorySlotEntry(var5.getCurrentEquippedItem(), var6.currentItem + 36);

      for (int var9 = integer3; var9 >= integer2; var9--) {
         ItemStack var10 = var7.getSlot(var9).getStack();
         if (var10 != null) {
            Item var11 = var10.getItem();
            if (var11 == mZ && predicate.test((A)var11)) {
               var8 = new InventorySlotEntry(var10, var9);
            }
         }
      }

      return var8;
   }

   public static int getBestSwordSlot(int integer) {
      InventoryPlayer var2 = MINECRAFT.thePlayer.inventory;
      Stopwatch.getHistory();

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var2.getStackInSlot(var3);
         if (var4 != null && Item.getIdFromItem(var4.getItem()) == integer) {
            return var3;
         }
      }

      return -1;
   }

   public static <T> InventorySlotEntry findBestSlotInList(T object, Comparator comparator, List<Container> list) {
      Stopwatch.getHistory();
      InventorySlotEntry var4 = new InventorySlotEntry();

      for (Container var6 : list) {
         for (Slot var8 : var6.inventorySlots) {
            ItemStack var9 = var8.getStack();
            if (var9 != null && var9.getItem().getClass().equals(object)) {
               int var10 = comparator.compare(var9, var4.itemStack);
               if (var10 > 0 || var10 == 0 && getEnchantmentWeight(var9) > getEnchantmentWeight(var4.itemStack)) {
                  var4 = new InventorySlotEntry(var9, var8.slotNumber);
               }
            }
         }
      }

      return var4;
   }

   public static boolean isHoldingSword() {
      boolean var1 = true;
      Stopwatch.getHistory();
      Container var2 = MINECRAFT.thePlayer.inventoryContainer;

      for (int var3 = 9; var3 <= 44; var3++) {
         Slot var4 = var2.getSlot(var3);
         if (!var4.getHasStack()) {
            var1 = false;
         }
      }

      return var1;
   }

   public static double getItemAttackDamageBonus(ItemStack nZ) {
      double var1 = 0.0;
      if (nZ != null && nZ.getItem() instanceof ItemBow) {
         var1 = 0.5;
         int var3 = Enchantment.power.effectId;
         if (EnchantmentHelper.getEnchantments(nZ).containsKey(var3)) {
            int var4 = EnchantmentHelper.getEnchantmentLevel(var3, nZ);
            var1 += var4 * 0.5;
         }
      }

      return var1;
   }

   public static InventorySlotEntry findBestSlotInRangeForEntity(int integer1, int integer2, Entity gL) {
      EntityPlayerSP var4 = MINECRAFT.thePlayer;
      Stopwatch.getHistory();
      Container var5 = var4.inventoryContainer;
      InventorySlotEntry var6 = new InventorySlotEntry(var4.getCurrentEquippedItem(), var4.inventory.currentItem + 36);
      float var7 = 1.0F;

      for (int var8 = integer2; var8 >= integer1; var8--) {
         ItemStack var9 = var5.getSlot(var8).getStack();
         if (var9 != null) {
            float var10 = getAttackDamageAgainstEntity(var9, gL);
            if (var10 > var7) {
               var7 = var10;
               var6 = new InventorySlotEntry(var9, var8);
            }
         }
      }

      return var6;
   }
}
