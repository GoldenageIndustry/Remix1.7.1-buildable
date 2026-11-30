package me.remix.module.player;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.holder.EmptyPacketHolder;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventorySlotEntry;
import me.remix.util.InventoryUtils;
import me.remix.util.MovementUtils;
import me.remix.util.RayCastUtils;
import me.remix.util.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class AutoMlg extends ToggleableModule {
   private BlockPos waterPlacementPos;
   private final Setting grabDelaySetting;
   private final Setting noFallPassiveSetting = new Setting("NoFallPassive", this, false);
   private final Setting slotSetting;

   public AutoMlg() {
      super("AutoMLG", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.grabDelaySetting = new Setting("GrabDelay", this, 150.0, 0.0, 1000.0, 50.0);
      this.slotSetting = new Setting("Slot", this, 8.0, 1.0, 9.0, 1.0);
      this.setDisplayName("Auto MLG");
   }

   @EventHandler(mc = EmptyPacketHolder.class, afS = EventPriority.LOW)
   public void onPacket(EmptyPacketHolder in) {
      EntityPlayerSP var3 = minecraft.thePlayer;
      WorldClient var4 = minecraft.theWorld;
      boolean var5 = !this.noFallPassiveSetting.getBooleanValue() || !RemixClientBootstrap.moduleManager.noFall.isVisible();
      if (var5 && var3 != null && var4 != null && !minecraft.playerController.isInCreativeMode()) {
         float var7 = MovementUtils.getJumpHeight();
         if (var3.fallDistance >= var7) {
            InventorySlotEntry var8 = InventoryUtils.findMatchingSlotInRange(Items.water_bucket, 9, 44);
            if (var8.slotIndex < 36) {
               if (!InventoryActionsModule.INVENTORY_ACTION_STOPWATCH.hasElapsed((long)this.grabDelaySetting.getNumberValue())) {
                  return;
               }

               GuiScreen var9 = minecraft.currentScreen;
               GuiInventory var10 = var9 instanceof GuiInventory ? (GuiInventory)var9 : new GuiInventory(var3);
               InventoryUtils.clickContainerSlot(var10, var8.slotIndex, (int)this.slotSetting.getNumberValue() - 1, 2);
               var8.slotIndex = 36 + (int)this.slotSetting.getNumberValue() - 1;
               InventoryActionsModule.INVENTORY_ACTION_STOPWATCH.reset();
            }

            var3.inventory.currentItem = var8.slotIndex - 36;
            ItemStack var6 = var3.getCurrentEquippedItem();
            if (var6 != null && var6.getItem() == Items.water_bucket) {
               Vec3 var15 = MovementUtils.getInterpolatedPosition(var3, 2.0F);
               float[] var17 = new float[]{var3.rotationYaw, var3.rotationPitch};
               float[] var11 = RotationUtils.getRotationsTowards(var15, var17, 0.0F);
               MovingObjectPosition var12 = RayCastUtils.rayTraceBlocks(6.0, 1.0F, var11);
               if (var12 != null && var12.typeOfHit == MovingObjectType.BLOCK) {
                  minecraft.objectMouseOver = var12;
                  var3.rotationYaw = var11[0];
                  var3.rotationPitch = var11[1];
                  minecraft.playerController.sendUseItem(var3, var4, var6);
                  this.waterPlacementPos = var12.getBlockPos();
                  this.stopwatch.reset();
               }
            }
         } else if (this.waterPlacementPos != null && this.stopwatch.hasElapsedAndReset(100L)) {
            ItemStack var13 = var3.getCurrentEquippedItem();
            if (var13 != null && var13.getItem() instanceof ItemBucket) {
               float[] var14 = new float[]{var3.rotationYaw, var3.rotationPitch};
               float[] var16 = RotationUtils.getRotationsTowards(new Vec3(this.waterPlacementPos), var14, 0.0F);
               MovingObjectPosition var18 = RayCastUtils.rayTraceBlocks(6.0, 1.0F, var16);
               if (var18 != null) {
                  var3.rotationYaw = var16[0];
                  var3.rotationPitch = var16[1];
                  minecraft.playerController.sendUseItem(var3, var4, var13);
               }
            }

            this.waterPlacementPos = null;
         }
      }
   }
}
