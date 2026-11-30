package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventoryUtils;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AutoFish extends ToggleableModule {
   private boolean waitingForCatch;
   private final Setting waitDelaySetting;
   private final Setting throwDistanceSetting = new Setting("ThrowDistance", this, 20.0, 1.0, 20.0, 1.0);
   private final Setting hookDelaySetting;

   public AutoFish() {
      super("AutoFish", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.waitDelaySetting = new Setting("WaitDelay", this, 2000.0, 1000.0, 10000.0, 1000.0);
      this.hookDelaySetting = new Setting("HookDelay", this, 100.0, 100.0, 1000.0, 100.0);
      this.setDisplayName("Auto Fish");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      int var3 = Item.getIdFromItem(Items.fishing_rod);
      int var4 = InventoryUtils.getBestSwordSlot(var3);
      EntityPlayerSP var5 = minecraft.thePlayer;
      if (this.waitingForCatch) {
         double var6 = this.throwDistanceSetting.getNumberValue();
         Vec3 var8 = var5.getPositionEyes(1.0F);
         Vec3 var9 = var5.getLook(1.0F);
         Vec3 var10 = var8.addVector(var9.xCoord * var6, var9.yCoord * var6, var9.zCoord * var6);
         MovingObjectPosition var11 = minecraft.theWorld.rayTraceBlocks(var8, var10, true, false, false);
         if (var11 != null && var11.typeOfHit == MovingObjectType.BLOCK) {
            IBlockState var12 = minecraft.theWorld.getBlockState(var11.getBlockPos());
            if (var12.getBlock().getMaterial() == Material.water && this.stopwatch.hasElapsed((long)this.waitDelaySetting.getNumberValue())) {
               if (var4 != -1) {
                  var5.inventory.currentItem = var4;
                  minecraft.playerController.updateController();
               }

               minecraft.rightClickMouse();
               this.waitingForCatch = false;
               this.stopwatch.reset();
            }
         }
      } else if (var5.fishEntity != null) {
         EntityFishHook var13 = var5.fishEntity;
         boolean var7 = var13.motionX == 0.0 && var13.motionZ == 0.0 && var13.motionY > -0.03 && var13.getAngler() == var5;
         if (var7 && this.stopwatch.hasElapsed((long)this.hookDelaySetting.getNumberValue())) {
            minecraft.rightClickMouse();
            this.waitingForCatch = true;
            this.stopwatch.reset();
         }
      } else {
         this.waitingForCatch = true;
      }
   }
}
