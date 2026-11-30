package me.remix.module.player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.holder.EmptyPacketHolder;
import me.remix.event.holder.InputPacketHolder;
import me.remix.event.impl.PacketDirection;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InputButtonType;
import me.remix.util.InventorySlotEntry;
import me.remix.util.InventoryUtils;
import me.remix.util.MathUtils;
import me.remix.util.MovementUtils;
import me.remix.util.RayCastUtils;
import me.remix.util.RotationUtils;
import me.remix.util.TargetModeOrdinalMap;
import me.remix.util.block.BlockSearchMode;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.event.EmptyToggleableEntityHolder;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.BooleanValueHolder;

public final class Scaffold extends ToggleableModule {
   private final Setting downStairSetting;
   private int placementTicks;
   private final Setting delaySetting;
   private final Setting sneakSetting;
   private final Setting smoothnessSetting;
   private final Setting keepYSetting;
   private List<InventorySlotEntry> availableBlockSlots;
   private int selectedSlot;
   private final Setting extendSetting;
   private float[] rotationAngles;
   private final Setting drawAmountSetting;
   private final Setting towerSetting;
   private final Setting fromInventorySetting;
   private MovingObjectPosition rayTraceResult;
   private double targetY;
   private final Setting jumpStairSetting;
   private final Setting randomizeSetting;
   private final Setting rayTraceSetting;
   private final Setting blockSlotSetting;
   private final Setting keepRotationSetting;
   private final Setting<BlockSearchMode> blockSearchModeSetting;
   private final Setting biggestStackSetting;
   private final Setting safewalkSetting;
   private boolean placingBlock;
   private final Setting stopSprintSetting;

   @EventHandler(mc = InputPacketHolder.class)
   public void onInputButton(InputPacketHolder im) {
      if (im.getInputButtonType() == InputButtonType.ENUM_2
         && this.downStairSetting.getBooleanValue()
         && minecraft.inGameHasFocus
         && Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())
         && im.getButtonCode() == minecraft.gameSettings.keyBindCommand.getKeyCode()) {
         minecraft.gameSettings.keyBindCommand.pressed = false;
      }
   }

   @EventHandler(mc = EmptyToggleableEntityHolder.class)
   public void onSafeWalkCheck(EmptyToggleableEntityHolder hr) {
      if (this.safewalkSetting.getBooleanValue()) {
         hr.setEnabled(true);
      }
   }

   private static double getInventorySlotStackSize(InventorySlotEntry cD) {
      return -cD.itemStack.stackSize;
   }

   @EventHandler(mc = EmptyPacketHolder.class)
   public void onPacketTick(EmptyPacketHolder in) {
      if (minecraft.thePlayer != null) {
         this.placementTicks++;
         ItemStack var3 = minecraft.thePlayer.inventory.getStackInSlot(this.selectedSlot);
         if (var3 != null && this.placementTicks * 50 >= this.delaySetting.getNumberValue() && this.rayTraceResult != null) {
            if (this.rayTraceSetting.getBooleanValue()) {
               double var4 = minecraft.playerController.getBlockReachDistance();
               MovingObjectPosition var6 = RayCastUtils.rayTrace(this.rotationAngles, var4, false, 1.0F);
               if (var6 != null && var6.sideHit == this.rayTraceResult.sideHit && this.isSameBlockPos(var6.getBlockPos(), this.rayTraceResult.getBlockPos())) {
                  this.rayTraceResult = var6;
               }

               return;
            }

            if (this.sneakSetting.getBooleanValue()) {
               if (!minecraft.thePlayer.isSneaking()) {
                  minecraft.gameSettings.keyBindCommand.pressed = true;
                  return;
               }

               minecraft.gameSettings.keyBindCommand.pressed = false;
            }

            if (this.rayTraceResult != null
               && minecraft.playerController
                  .onPlayerRightClick(
                     minecraft.thePlayer, minecraft.theWorld, var3, this.rayTraceResult.getBlockPos(), this.rayTraceResult.sideHit, this.rayTraceResult.hitVec
                  )) {
               if (this.rayTraceResult.sideHit == EnumFacing.UP
                  && minecraft.gameSettings.keyBindJump.isKeyDown()
                  && minecraft.theWorld.checkBlockCollision(minecraft.thePlayer.getEntityBoundingBox().addCoord(0.0, -0.0626, 0.0))) {
                  if (this.towerSetting.getBooleanValue() && !PlayerMovementCalculator.isSprinting()) {
                     minecraft.thePlayer.motionY = this.getAdjustedJumpMotion();
                     PlayerMovementCalculator.setPlayerMotion(0.0);
                  }

                  if (this.jumpStairSetting.getBooleanValue() && PlayerMovementCalculator.isSprinting()) {
                     minecraft.thePlayer.motionY = this.getAdjustedJumpMotion();
                  }
               }

               this.onRender(new C0APacketAnimation());
               this.placementTicks = 0;
            }
         }

         this.rayTraceResult = null;
      }
   }

   public Scaffold() {
      super("Scaffold", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      ProxyServerEntry.f();
      this.blockSearchModeSetting = new Setting<>("Mode", this, BlockSearchMode.RAYTRACE);
      this.extendSetting = new Setting("Extend", this, 0.0, 0.0, 6.0, 0.1);
      this.blockSlotSetting = new Setting("BlockSlot", this, 9.0, 1.0, 9.0, 1.0);
      this.delaySetting = new Setting("Delay", this, 0.0, 0.0, 1000.0, 50.0);
      this.smoothnessSetting = new Setting("Smoothness", this, 0.0, 0.0, 100.0, 1.0);
      this.fromInventorySetting = new Setting("FromInventory", this, false);
      this.keepRotationSetting = new Setting("KeepRotation", this, true);
      this.sneakSetting = new Setting("Sneak", this, false);
      this.biggestStackSetting = new Setting("BiggestStack", this, true);
      this.downStairSetting = new Setting("DownStair", this, true);
      this.towerSetting = new Setting("Tower", this, true);
      this.drawAmountSetting = new Setting("DrawAmount", this, true);
      this.keepYSetting = new Setting("KeepY", this, false);
      this.jumpStairSetting = new Setting("JumpStair", this, false);
      this.rayTraceSetting = new Setting("RayTrace", this, false);
      this.randomizeSetting = new Setting("Randomize", this, false);
      this.safewalkSetting = new Setting("Safewalk", this, false);
      this.stopSprintSetting = new Setting("StopSprint", this, false);
      this.availableBlockSlots = new ArrayList<>();
      this.rotationAngles = new float[2];
   }

   private double getAdjustedJumpMotion() {
      return PlayerMovementCalculator.getJumpMotion() - 4.54352838557992E-4;
   }

   private int getTotalBlockCount() {
      int var2 = 0;
      ProxyServerEntry.f();

      for (InventorySlotEntry var4 : this.availableBlockSlots) {
         var2 += var4.itemStack.stackSize;
      }

      return var2;
   }

   private Vec3 findExtendedPlacementVec(Vec3 xu, double double2) {
      ProxyServerEntry.f();
      double var5 = 0.0;
      if (var5 < double2) {
         Vec3 var7 = MovementUtils.offsetByMovementYaw(xu, var5);
         if (this.isReplaceableBlock(new BlockPos(var7))) {
            return var7;
         }

         var5 += this.extendSetting.getMinValue();
      }

      return xu;
   }

   private boolean isSameBlockPos(BlockPos xw1, BlockPos xw2) {
      return xw1.getX() == xw2.getX() && xw1.getY() == xw2.getY() && xw1.getZ() == xw2.getZ();
   }

   @EventHandler(mc = Render2DEvent.class)
   public void onSprintCheck(Render2DEvent lpT2) {
      if (this.drawAmountSetting.getBooleanValue()) {
         int var2 = this.getTotalBlockCount();
         String var3 = minecraft.playerController.isInCreativeMode() ? "Unlimited!" : String.format("%s %s", var2, var2 != 1 ? "blocks" : "block");
         RemixClientSecurityBootstrap.fontManager.comfortaa18.drawStringAt(var3, lpT2.getScaledWidth() / 2 + 7, lpT2.getScaledHeight() / 2 - 2, -1);
      }
   }

   private boolean isReplaceableBlock(BlockPos xw) {
      Block var2 = minecraft.theWorld.getBlockState(xw).getBlock();
      return var2 instanceof BlockAir
         || var2 instanceof BlockLiquid
         || var2 instanceof BlockBush
         || var2 instanceof BlockSnow && minecraft.theWorld.getBlockState(xw).getValue(BlockSnow.LAYERS) == 1;
   }

   private boolean isSolidBlock(Block lG) {
      return lG.getMaterial() != Material.air;
   }

   @Override
   public void onToggle() {
      if (this.selectedSlot != minecraft.thePlayer.inventory.currentItem) {
         this.onKeyInput(new C09PacketHeldItemChange(this.selectedSlot = minecraft.thePlayer.inventory.currentItem));
      }

      super.onToggle();
   }

   private Vec3 randomizeHitVector(MovingObjectPosition vZ) {
      float var2 = 0.1F;
      Vec3 var3 = vZ.hitVec;
      BlockPos var4 = vZ.getBlockPos();
      IBlockState var5 = minecraft.theWorld.getBlockState(var4);
      AxisAlignedBB var6 = var5.getBlock().getCollisionBoundingBox(minecraft.theWorld, var4, var5);
      double var7 = var3.xCoord != var6.minX && var3.xCoord != var6.maxX
         ? Math.min(Math.max(var3.xCoord + MathUtils.randomBetween(-var2, var2), var6.minX), var6.maxX)
         : var3.xCoord;
      double var9 = var3.yCoord != var6.minY && var3.zCoord != var6.maxY
         ? Math.min(Math.max(var3.yCoord + MathUtils.randomBetween(-var2, var2), var6.minY), var6.maxY)
         : var3.yCoord;
      double var11 = var3.zCoord != var6.minZ && var3.zCoord != var6.maxZ
         ? Math.min(Math.max(var3.zCoord + MathUtils.randomBetween(-var2, var2), var6.minZ), var6.maxZ)
         : var3.zCoord;
      return new Vec3(var7, var9, var11);
   }

   @Override
   public void initializeModule() {
      if (minecraft.thePlayer != null) {
         this.selectedSlot = minecraft.thePlayer.inventory.currentItem;
         this.rayTraceResult = null;
         this.targetY = minecraft.thePlayer.posY;
      }

      this.placingBlock = true;
      this.placementTicks = 0;
      super.initializeModule();
   }

   private static double sendSlotChangePacket(InventorySlotEntry cD) {
      return -cD.itemStack.stackSize;
   }

   @EventHandler(mc = BooleanValueHolder.class)
   public void onRender2D(BooleanValueHolder lPT2) {
      if (this.stopSprintSetting.getBooleanValue()
         && lPT2.getValue()
         && RotationUtils.getAngleDifference(MovementUtils.getMovementYaw(), this.rotationAngles[0]) > 45.0) {
         lPT2.setValue(false);
      }
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotionPhase(PositionPhasedEventListener hz) {
      ProxyServerEntry.f();
      ItemStack var3 = minecraft.thePlayer.inventory.getStackInSlot(this.selectedSlot);
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         this.availableBlockSlots = this.collectBlockSlots(36, 44);
         if (!this.availableBlockSlots.isEmpty()) {
            this.availableBlockSlots.sort(Comparator.comparingDouble(Scaffold::getInventorySlotStackSize));
         }

         if (this.fromInventorySetting.getBooleanValue()) {
            List var4 = this.collectBlockSlots(9, 35);
            if (!var4.isEmpty() && this.availableBlockSlots.isEmpty()) {
               GuiInventory var5 = new GuiInventory(minecraft.thePlayer);
               var4.sort(Comparator.comparingDouble(Scaffold::sendSlotChangePacket));
               InventorySlotEntry var6 = (InventorySlotEntry)var4.get(0);
               if (minecraft.thePlayer.inventory.currentItem != this.selectedSlot) {
                  InventoryUtils.clickContainerSlot(var5, var6.slotIndex, this.selectedSlot, 2);
                  ((InventorySlotEntry)var4.get(0)).slotIndex = 36 + this.selectedSlot;
               }

               int var7 = (int)this.blockSlotSetting.getNumberValue() - 1;
               InventoryUtils.clickContainerSlot(var5, var6.slotIndex, var7, 2);
               ((InventorySlotEntry)var4.get(0)).slotIndex = 36 + var7;
            }

            this.availableBlockSlots.addAll(var4);
         }

         if ((var3 == null || !InventoryUtils.isEdibleItem(var3.getItem()) || this.biggestStackSetting.getBooleanValue())
            && !this.availableBlockSlots.isEmpty()) {
            InventorySlotEntry var11 = this.availableBlockSlots.get(0);
            if (this.selectedSlot != var11.slotIndex - 36) {
               this.onKeyInput(new C09PacketHeldItemChange(this.selectedSlot = var11.slotIndex - 36));
            }
         }

         if (var3 != null && var3.getItem() instanceof ItemBlock) {
            boolean var12 = this.downStairSetting.getBooleanValue()
               && Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())
               && minecraft.thePlayer.motionY < 0.0;
            boolean var13 = this.jumpStairSetting.getBooleanValue() && minecraft.gameSettings.keyBindJump.isKeyDown() && PlayerMovementCalculator.isSprinting();
            double var14 = (int)minecraft.thePlayer.posY;
            if (var12) {
               var14 -= 1.5;
            }

            var14 -= 0.5;
            if (this.keepYSetting.getBooleanValue() && PlayerMovementCalculator.isSprinting() && !var13 && !var12) {
               if (minecraft.thePlayer.onGround || Math.abs(minecraft.thePlayer.posY - this.targetY) > 5.0) {
                  this.targetY = minecraft.thePlayer.posY - 0.5;
               }

               var14 = this.targetY;
            }

            if (var13) {
               this.targetY = minecraft.thePlayer.posY - 0.5;
            }

            Vec3 var8 = this.findExtendedPlacementVec(
               new Vec3(minecraft.thePlayer.posX, var14, minecraft.thePlayer.posZ),
               this.towerSetting.getBooleanValue() && minecraft.gameSettings.keyBindJump.isKeyDown() && !PlayerMovementCalculator.isSprinting()
                  ? 0.0
                  : this.extendSetting.getNumberValue()
            );
            if (this.keepRotationSetting.getBooleanValue()) {
               hz.setCurrentY(this.rotationAngles[0]);
               hz.setCurrentX(this.rotationAngles[1]);
            }

            if (this.isReplaceableBlock(new BlockPos(var8))) {
               this.rayTraceResult = this.rayTracePlacement(var8);
               if (this.rayTraceResult != null && this.randomizeSetting.getBooleanValue()) {
                  this.rayTraceResult.hitVec = this.randomizeHitVector(this.rayTraceResult);
               }
            }

            if (this.rayTraceResult != null) {
               float[] var9 = new float[]{hz.getPreviousX(), hz.getCurrentX()};
               float[] var10 = RotationUtils.getRotationsTowards(this.rayTraceResult.hitVec, var9, (float)this.smoothnessSetting.getNumberValue());
               hz.setCurrentY(var10[0] + ThreadLocalRandom.current().nextFloat());
               hz.setCurrentX(var10[1]);
               this.placingBlock = !this.placingBlock;
            }
         }

         this.rotationAngles = new float[]{hz.getPreviousX(), hz.getCurrentX()};
      }
   }

   private List<InventorySlotEntry> collectBlockSlots(int integer1, int integer2) {
      ProxyServerEntry.isInitialized();
      ArrayList var4 = new ArrayList();
      int var5 = integer2;
      if (var5 >= integer1) {
         ItemStack var6 = minecraft.thePlayer.inventoryContainer.getSlot(var5).getStack();
         if (var6 != null && var6.stackSize > 0 && InventoryUtils.isEdibleItem(var6.getItem())) {
            var4.add(new InventorySlotEntry(var6, var5));
         }

         var5--;
      }

      return var4;
   }

   private MovingObjectPosition rayTracePlacement(Vec3 xu) {
      ProxyServerEntry.f();
      Vec3 var3 = xu;
      boolean var4 = this.downStairSetting.getBooleanValue()
         && Keyboard.isKeyDown(minecraft.gameSettings.keyBindCommand.getKeyCode())
         && minecraft.thePlayer.motionY < 0.0;
      boolean var5 = this.jumpStairSetting.getBooleanValue() && minecraft.gameSettings.keyBindJump.isKeyDown() && PlayerMovementCalculator.isSprinting();
      switch (TargetModeOrdinalMap.ORDINAL_LOOKUP[this.blockSearchModeSetting.getModeValue().ordinal()]) {
         case 1:
            if (var4) {
               double[] var10000 = new double[]{1.0, 0.0, -1.0};
            }

            if (minecraft.thePlayer.isPotionActive(Potion.jump)) {
               double[] var19 = new double[]{0.0, -1.0, -2.0};
            }

            double[] var6 = new double[]{0.0, -1.0};
            if (!this.isReplaceableBlock(new BlockPos(var3.addVector(0.0, -1.0, 0.0)))) {
               var3 = var3.addVector(0.0, -1.0, 0.0);
            }

            double[] var7 = var6;
            int var8 = var7.length;
            int var9 = 0;
            if (var9 < var8) {
               double var10 = var7[var9];
               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(0.0, var10, 0.0)))) {
                  var3 = var3.addVector(0.0, var10, 0.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(1.0, var10, 0.0)))) {
                  var3 = var3.addVector(1.0, var10, 0.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(0.0, var10, 1.0)))) {
                  var3 = var3.addVector(0.0, var10, 1.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(-1.0, var10, 0.0)))) {
                  var3 = var3.addVector(-1.0, var10, 0.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(0.0, var10, -1.0)))) {
                  var3 = var3.addVector(0.0, var10, -1.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(1.0, var10, 1.0)))) {
                  var3 = var3.addVector(1.0, var10, 1.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(1.0, var10, -1.0)))) {
                  var3 = var3.addVector(1.0, var10, -1.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(-1.0, var10, -1.0)))) {
                  var3 = var3.addVector(-1.0, var10, -1.0);
               }

               if (!this.isReplaceableBlock(new BlockPos(var3.addVector(-1.0, var10, 1.0)))) {
                  var3 = var3.addVector(-1.0, var10, 1.0);
               }

               if (var3 != xu) {
               }

               var9++;
            }
         case 2:
            double var14 = minecraft.playerController.getBlockReachDistance();
            double var17 = minecraft.thePlayer.prevPosY - minecraft.thePlayer.posY;
            if (this.keepYSetting.getBooleanValue() && PlayerMovementCalculator.isSprinting() && !var5) {
               var17 = 0.0;
            }

            if (var4) {
               var17 = 0.25;
            }

            Vec3 var11 = new Vec3(minecraft.thePlayer.prevPosX - minecraft.thePlayer.posX, var17, minecraft.thePlayer.prevPosZ - minecraft.thePlayer.posZ);
            Vec3 var12 = new Vec3(var11.xCoord * var14, var11.yCoord * var14, var11.zCoord * var14);
            var3 = xu.add(var12);
         default:
            MovingObjectPosition var13 = minecraft.theWorld.rayTraceBlocks(xu, var3);
            if (var13 != null && var13.typeOfHit == MovingObjectType.BLOCK) {
               Block var15 = minecraft.theWorld.getBlockState(var13.getBlockPos()).getBlock();
               if (this.isSolidBlock(var15)) {
                  return var13;
               }
            }

            return null;
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onInputPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT && iq.getPacket() instanceof C09PacketHeldItemChange) {
         iq.setEnabled(true);
      }
   }
}
