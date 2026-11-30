package me.remix.module.player;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.world.Fucker;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventorySlotEntry;
import me.remix.util.InventoryUtils;
import me.remix.util.enums.UseEntityActionOrdinalTable;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AutoTool extends ToggleableModule {
   private final Setting targetSlotSetting;
   private final Setting attackSetting;
   private final Setting blockSetting;
   private InventorySlotEntry targetToolSlot;
   private final Setting grabDelaySetting = new Setting("GrabDelay", this, 150.0, 0.0, 1000.0, 50.0);
   private final Setting swordOnlySetting;
   private final Setting switchBackSetting;
   private final Setting interactSetting;
   private int previousHeldSlot;
   private boolean toolSwapped;
   private final Setting fromInventorySetting;

   private static boolean isEmptyBucket(ItemBucket ns) {
      return ns.getContainedBlock() == Blocks.air;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (minecraft.thePlayer != null && minecraft.theWorld != null && iq.getPacketDirection() == PacketDirection.SEND) {
         boolean var3 = RemixClientBootstrap.moduleManager.killAura.targetEntity != null;
         Container var4 = minecraft.thePlayer.inventoryContainer;
         int var5 = this.fromInventorySetting.getBooleanValue() && minecraft.thePlayer.openContainer == var4 ? 9 : 36;
         byte var6 = 44;
         if (iq.getPacket() instanceof C07PacketPlayerDigging && !var3) {
            C07PacketPlayerDigging var12 = (C07PacketPlayerDigging)iq.getPacket();
            if (var12.getStatus() == Action.START_DESTROY_BLOCK && !minecraft.thePlayer.capabilities.isCreativeMode) {
               BlockPos var13 = var12.getPosition();
               if (this.blockSetting.getBooleanValue()) {
                  this.targetToolSlot = InventoryUtils.findBestToolForBlockInRange(var13, var5, var6);
                  this.toolSwapped = false;
                  this.stopwatch.reset();
               }
            }
         } else if (iq.getPacket() instanceof C02PacketUseEntity) {
            C02PacketUseEntity var7 = (C02PacketUseEntity)iq.getPacket();
            Entity var8 = var7.getEntityFromWorld(minecraft.theWorld);
            boolean var9 = this.attackSetting.getBooleanValue();
            boolean var10 = this.interactSetting.getBooleanValue();
            if (var8 instanceof EntityLivingBase && (var9 || var10)) {
               switch (UseEntityActionOrdinalTable.ACTION_ORDINALS[var7.getAction().ordinal()]) {
                  case 1:
                     if (!var10) {
                        return;
                     }

                     this.targetToolSlot = var8 instanceof EntityCow
                        ? (
                           minecraft.thePlayer.isCreative() && ((EntityCow)var8).isChild()
                              ? null
                              : InventoryUtils.findMatchingHotbarSlot(Items.bucket, var5, var6, AutoTool::isEmptyBucket)
                        )
                        : (
                           var8 instanceof EntitySheep
                              ? (
                                 ((EntitySheep)var8).getSheared() && ((EntitySheep)var8).isChild()
                                    ? null
                                    : InventoryUtils.findMatchingSlotInRange(Items.shears, var5, var6)
                              )
                              : null
                        );
                     if (this.targetToolSlot != null) {
                        this.toolSwapped = false;
                        this.stopwatch.reset();
                     }
                     break;
                  case 2:
                     if (!var9) {
                        return;
                     }

                     boolean var11 = false;
                     if (!var11) {
                        if (this.swordOnlySetting.getBooleanValue()) {
                           this.targetToolSlot = InventoryUtils.findBestSlotByComparator(ItemSword.class, InventoryManager.SWORD_DAMAGE_COMPARATOR);
                        }

                        if (this.targetToolSlot.itemStack == null) {
                           this.targetToolSlot = InventoryUtils.findBestSlotInRangeForEntity(var5, var6, var8);
                        }

                        this.toolSwapped = false;
                        this.stopwatch.reset();
                     }
               }
            }
         }
      }
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.playerController.getIsHittingBlock()) {
         this.stopwatch.reset();
      }

      Fucker var3 = RemixClientBootstrap.moduleManager.fucker;
      boolean var4 = minecraft.playerController.getIsHittingBlock() || var3.isVisible() && var3.targetBlockPos != null;
      if (!this.toolSwapped && this.targetToolSlot != null) {
         if (this.previousHeldSlot == -1) {
            this.previousHeldSlot = minecraft.thePlayer.inventory.currentItem;
         }

         if (this.targetToolSlot.slotIndex < 36) {
            if (!InventoryActionsModule.INVENTORY_ACTION_STOPWATCH.hasElapsed((long)this.grabDelaySetting.getNumberValue())) {
               return;
            }

            GuiInventory var7 = minecraft.currentScreen instanceof GuiInventory ? (GuiInventory)minecraft.currentScreen : new GuiInventory(minecraft.thePlayer);
            minecraft.playerController.updateController();
            InventoryUtils.clickContainerSlot(var7, this.targetToolSlot.slotIndex, (int)this.targetSlotSetting.getNumberValue() - 1, 2);
            this.targetToolSlot.slotIndex = 36 + (int)this.targetSlotSetting.getNumberValue() - 1;
            InventoryActionsModule.INVENTORY_ACTION_STOPWATCH.reset();
         }

         minecraft.thePlayer.inventory.currentItem = this.targetToolSlot.slotIndex - 36;
         this.toolSwapped = true;
         this.stopwatch.reset();
      } else if (this.previousHeldSlot != -1 && this.switchBackSetting.getBooleanValue() && !var4 && this.toolSwapped && this.stopwatch.hasElapsed(150L)) {
         if (this.targetToolSlot != null && this.targetToolSlot.itemStack != null) {
            boolean var5 = RemixClientBootstrap.moduleManager.killAura.targetEntity == null;
            Item var6 = this.targetToolSlot.itemStack.getItem();
            if (!(var6 instanceof ItemSword) && !(var6 instanceof ItemBucket) && !(var6 instanceof ItemShears) && var5) {
               minecraft.thePlayer.inventory.currentItem = this.previousHeldSlot;
            }
         }

         this.targetToolSlot = null;
         this.previousHeldSlot = -1;
      }
   }

   public AutoTool() {
      super("AutoTool", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.targetSlotSetting = new Setting("Slot", this, 8.0, 1.0, 9.0, 1.0);
      this.fromInventorySetting = new Setting("FromInventory", this, true);
      this.switchBackSetting = new Setting("SwitchBack", this, true);
      this.blockSetting = new Setting("Block", this, true);
      this.attackSetting = new Setting("Attack", this, true);
      this.interactSetting = new Setting("Interact", this, true);
      this.swordOnlySetting = new Setting("SwordOnly", this, true);
      this.previousHeldSlot = -1;
      this.setDisplayName("Auto Tool");
   }
}
