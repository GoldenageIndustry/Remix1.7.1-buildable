package me.remix.module.player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventoryUtils;
import me.remix.util.Stopwatch;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.util.BlockPos;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class ChestStealer extends ToggleableModule {
   private final List<Item> skippableItems;
   private final Setting autoCloseSetting;
   private final Setting chestCheckSetting;
   private final Setting randomSetting;
   private final Setting smartSkipSetting;
   private final Setting delaySetting = new Setting("Delay", this, 150.0, 0.0, 1000.0, 50.0);

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      GuiScreen var3 = minecraft.currentScreen;
      if (var3 instanceof GuiChest) {
         GuiChest var4 = (GuiChest)var3;
         ContainerChest var5 = (ContainerChest)var4.inventorySlots;
         ArrayList var6 = new ArrayList();
         minecraft.playerController.updateController();
         Stopwatch var7 = this.stopwatch;
         double var8 = this.delaySetting.getNumberValue();
         if (!this.chestCheckSetting.getBooleanValue() || this.isStealableChest(var5)) {
            if (var7.hasElapsed((long)var8)) {
               int var10 = var5.getLowerChestInventory().getSizeInventory();
               boolean var11 = this.smartSkipSetting.getBooleanValue();

               for (int var12 = 0; var12 < var10; var12++) {
                  Slot var13 = var5.getSlot(var12);
                  ItemStack var14 = var13.getStack();
                  if (!var11 || this.shouldSkipItem(var14, var5)) {
                     var6.add(var13);
                  }
               }

               int var15 = var6.size();

               while (var15 != 0) {
                  Slot var16 = this.randomSetting.getBooleanValue() ? (Slot)var6.get(ThreadLocalRandom.current().nextInt(var15)) : (Slot)var6.get(0);
                  InventoryUtils.clickContainerSlot(var4, var16.slotNumber, 0, 1);
                  minecraft.playerController.updateController();
                  var6.remove(var16);
                  var15 = var8 == 0.0 ? var6.size() : 0;
                  var7.reset();
               }
            }

            if (this.autoCloseSetting.getBooleanValue() && var7.hasElapsedAndReset((long)var8)) {
               minecraft.thePlayer.closeScreen();
            }
         }
      }
   }

   public ChestStealer() {
      super("ChestStealer", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.autoCloseSetting = new Setting("AutoClose", this, true);
      this.randomSetting = new Setting("Random", this, true);
      this.smartSkipSetting = new Setting("SmartSkip", this, true);
      this.chestCheckSetting = new Setting("ChestCheck", this, true);
      this.setDisplayName("Chest Stealer");
      this.skippableItems = Arrays.asList(Items.ender_pearl, Item.getItemFromBlock(Blocks.ice), Item.getItemFromBlock(Blocks.packed_ice), Items.arrow);
   }

   private boolean isStealableChest(ContainerChest lC) {
      String var2 = lC.getLowerChestInventory().getName();
      return var2.contains("Chest") || var2.contains("LOW");
   }

   private boolean shouldSkipItem(ItemStack nZ, Container mi) {
      if (nZ == null) {
         return false;
      }

      List var3 = Arrays.asList(minecraft.thePlayer.inventoryContainer, mi);
      List var4 = Arrays.asList(InventoryUtils.findBestArmorInContainers(var3));
      ItemStack var5 = InventoryUtils.findBestSlotInList(ItemPickaxe.class, InventoryManager.ATTACK_DAMAGE_COMPARATOR, var3).itemStack;
      ItemStack var6 = InventoryUtils.findBestSlotInList(ItemAxe.class, InventoryManager.ATTACK_DAMAGE_COMPARATOR, var3).itemStack;
      ItemStack var7 = InventoryUtils.findBestSlotInList(ItemSword.class, InventoryManager.SWORD_DAMAGE_COMPARATOR, var3).itemStack;
      ItemStack var8 = InventoryUtils.findBestSlotInList(ItemSpade.class, InventoryManager.ATTACK_DAMAGE_COMPARATOR, var3).itemStack;
      ItemStack var9 = InventoryUtils.findBestSlotInList(ItemBow.class, InventoryManager.ATTACK_DAMAGE_BONUS_COMPARATOR, var3).itemStack;
      Item var10 = nZ.getItem();
      return nZ == var5
         || nZ == var6
         || nZ == var7
         || nZ == var8
         || nZ == var9
         || var4.contains(nZ)
         || this.skippableItems.contains(var10)
         || var10 instanceof ItemPotion && !InventoryUtils.isArmorPiece(nZ)
         || InventoryUtils.isEdibleItem(var10)
         || var10 instanceof ItemFood;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S2DPacketOpenWindow) {
         this.stopwatch.reset();
      }
   }
}
