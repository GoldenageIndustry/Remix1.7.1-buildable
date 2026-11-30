package me.remix.module.player;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventorySlotEntry;
import me.remix.util.InventoryUtils;
import me.remix.util.Stopwatch;
import me.remix.util.enums.ContainerInteractMode;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.util.BlockPos;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class InventoryManager extends ToggleableModule {
   private List<Item> projectileItems;
   private final Setting armorSetting;
   private final Setting delaySetting;
   private List<Item> uhcItems;
   public static final Comparator<ItemStack> SWORD_DAMAGE_COMPARATOR = Comparator.comparingDouble(InventoryUtils::getSwordDamage);
   private List<Item> protectedItems;
   private final Setting cleanerSetting;
   public static final Comparator<ItemStack> ATTACK_DAMAGE_COMPARATOR = Comparator.comparingDouble(InventoryUtils::getItemAttackDamage);
   public static final Comparator<ItemStack> ATTACK_DAMAGE_BONUS_COMPARATOR = Comparator.comparingDouble(InventoryUtils::getItemAttackDamageBonus);
   private final Setting swordSlotSetting;
   private final Setting<ContainerInteractMode> modeSetting = new Setting<>("Mode", this, ContainerInteractMode.VANILLA);
   private final Setting uhcSetting;
   private long currentDelayMs;
   private final Setting projectilesSetting;
   private int armorCycleIndex;
   private final Setting swordSetting;
   private final Setting colorCodesSetting;

   private boolean isProtectedItem(ItemStack nZ) {
      if (nZ == null) {
         return false;
      }

      Item var2 = nZ.getItem();
      List var3 = Arrays.asList(InventoryUtils.findBestArmorInOpenContainer());
      ItemStack var4 = InventoryUtils.findBestSlotByComparator(ItemSpade.class, ATTACK_DAMAGE_COMPARATOR).itemStack;
      ItemStack var5 = InventoryUtils.findBestSlotByComparator(ItemPickaxe.class, ATTACK_DAMAGE_COMPARATOR).itemStack;
      ItemStack var6 = InventoryUtils.findBestSlotByComparator(ItemAxe.class, ATTACK_DAMAGE_COMPARATOR).itemStack;
      ItemStack var7 = InventoryUtils.findBestSlotByComparator(ItemSword.class, SWORD_DAMAGE_COMPARATOR).itemStack;
      ItemStack var8 = InventoryUtils.findBestSlotByComparator(ItemBow.class, ATTACK_DAMAGE_BONUS_COMPARATOR).itemStack;
      return nZ == var4
         || nZ == var5
         || nZ == var6
         || nZ == var7
         || nZ == var8
         || this.protectedItems.contains(var2)
         || var3.contains(nZ)
         || this.uhcSetting.getBooleanValue() && this.uhcItems.contains(var2)
         || this.projectilesSetting.getBooleanValue() && this.projectileItems.contains(var2)
         || RemixClientBootstrap.moduleManager.autoMlg.isVisible() && (var2 == Items.water_bucket || var2 == Items.bucket)
         || this.colorCodesSetting.getBooleanValue() && nZ.getDisplayName().contains("§")
         || var2 instanceof ItemFood
         || var2 instanceof ItemPotion && !InventoryUtils.isArmorPiece(nZ)
         || InventoryUtils.isEdibleItem(var2);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT && iq.getPacket() instanceof C0EPacketClickWindow) {
         this.stopwatch.reset();
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      minecraft.playerController.updateController();
      Stopwatch var3 = this.stopwatch;
      GuiScreen var4 = minecraft.currentScreen;
      boolean var5 = var4 instanceof GuiInventory;
      boolean var6 = this.modeSetting.getModeValue() == ContainerInteractMode.OPENINV;
      if (var5 || !var6 && minecraft.inGameHasFocus) {
         if (var3.hasElapsed(this.currentDelayMs)) {
            EntityPlayerSP var7 = minecraft.thePlayer;
            Container var8 = var7.inventoryContainer;
            this.currentDelayMs = (long)this.delaySetting.getNumberValue();
            GuiInventory var9 = var5 ? (GuiInventory)var4 : new GuiInventory(var7);
            if (this.swordSetting.getBooleanValue()) {
               InventorySlotEntry var10 = InventoryUtils.findBestSlotByComparator(ItemSword.class, SWORD_DAMAGE_COMPARATOR);
               ItemStack var11 = var10.itemStack;
               double var12 = this.swordSlotSetting.getNumberValue();
               if (var11 != null
                  && var10.slotIndex - 35 != var12
                  && InventoryUtils.getSwordDamage(var11) > InventoryUtils.getSwordDamage(var8.getSlot(35 + (int)var12).getStack())) {
                  InventoryUtils.clickContainerSlot(var9, var10.slotIndex, (int)var12 - 1, 2);
                  var3.reset();
                  return;
               }
            }

            if (this.armorSetting.getBooleanValue()) {
               int var18 = -1;
               int var20 = 0;
               int var22 = this.armorCycleIndex;

               for (int var13 = 5; var13 <= 44; var13++) {
                  Slot var14 = var8.getSlot(var13);
                  if (var14 != null) {
                     ItemStack var15 = var14.getStack();
                     if (var15 != null) {
                        Item var16 = var15.getItem();
                        if (var16 instanceof ItemArmor && (Item.getIdFromItem(var16) - 2) % 4 == var22) {
                           int var17 = InventoryUtils.getArmorTypeIndex(var15);
                           if (var17 > var20) {
                              var20 = var17;
                              var18 = var13;
                           }
                        }
                     }
                  }
               }

               if (var18 != -1) {
                  if (var18 >= 9) {
                     Slot var24 = var8.getSlot(5 + this.armorCycleIndex);
                     if (var24 == null || !var24.getHasStack()) {
                        InventoryUtils.clickContainerSlot(var9, var18, 0, 1);
                        this.armorCycleIndex++;
                     } else if (InventoryUtils.isHoldingSword()) {
                        InventoryUtils.clickContainerSlot(var9, 5 + this.armorCycleIndex, 1, 4);
                     } else {
                        InventoryUtils.clickContainerSlot(var9, 5 + this.armorCycleIndex, 0, 1);
                     }

                     var3.reset();
                     return;
                  }

                  this.armorCycleIndex++;
               } else {
                  this.armorCycleIndex++;
               }

               this.armorCycleIndex %= 4;
            }

            if (this.cleanerSetting.getBooleanValue()) {
               List var19 = var8.inventorySlots;
               int var21 = 0;

               for (int var23 = var19.size(); var21 < var23; var21++) {
                  Slot var25 = (Slot)var19.get(var21);
                  ItemStack var26 = var25.getStack();
                  if (var26 != null && !this.isProtectedItem(var26)) {
                     InventoryUtils.clickContainerSlot(var9, var25.slotNumber, 1, 4);
                     var3.reset();
                     return;
                  }
               }
            }
         }
      } else if (var4 instanceof GuiChest) {
         this.currentDelayMs = (long)Math.max(350.0, this.delaySetting.getNumberValue());
         var3.reset();
      }
   }

   public InventoryManager() {
      super("InvManager", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.delaySetting = new Setting("Delay", this, 100.0, 0.0, 1000.0, 50.0);
      this.swordSlotSetting = new Setting("SwordSlot", this, 1.0, 1.0, 9.0, 1.0);
      this.armorSetting = new Setting("Armor", this, true);
      this.swordSetting = new Setting("Sword", this, true);
      this.cleanerSetting = new Setting("Cleaner", this, true);
      this.colorCodesSetting = new Setting("ColorCodes", this, true);
      this.projectilesSetting = new Setting("Projectiles", this, true);
      this.uhcSetting = new Setting("UHC", this, true);
      this.projectileItems = Arrays.asList(Items.egg, Items.snowball);
      this.protectedItems = Arrays.asList(Items.ender_pearl, Item.getItemFromBlock(Blocks.ice), Item.getItemFromBlock(Blocks.packed_ice), Items.arrow);
      this.uhcItems = Arrays.asList(Items.diamond, Items.iron_ingot, Items.gold_ingot, Items.coal, Items.stick, Item.getItemFromBlock(Blocks.enchanting_table));
      this.setDisplayName("Inventory Manager");
   }
}
