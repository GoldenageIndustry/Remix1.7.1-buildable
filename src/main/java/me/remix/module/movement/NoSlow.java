package me.remix.module.movement;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.combat.KillAura;
import me.remix.network.packet.DoublePacketHolder;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enums.ChatBypassMode;
import me.remix.util.enumval.ServerModeOrdinalTable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class NoSlow extends ToggleableModule {
   private static final C07PacketPlayerDigging RELEASE_USE_ITEM_PACKET = new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN);
   public final Setting soulSandSetting;
   private int slimeBounceStage;
   private final Setting wetGroundSetting;
   private final Setting slimeBlockSetting;
   private final Setting slowdownSetting;
   private final Setting<ChatBypassMode> chatBypassModeSetting = new Setting<>("Mode", this, ChatBypassMode.VANILLA);
   private final Setting noWebSetting;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhase(PositionPhasedEventListener hz) {
      BlockUpdateStrategy.getOrdinalTable();
      KillAura var3 = RemixClientBootstrap.moduleManager.killAura;
      switch (ServerModeOrdinalTable.ORDINAL_LOOKUP[this.chatBypassModeSetting.getModeValue().ordinal()]) {
         case 1:
         case 2:
            if (minecraft.thePlayer.isBlocking() && !var3.blocking) {
               if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
                  this.onKeyInput(RELEASE_USE_ITEM_PACKET);
               } else if (this.chatBypassModeSetting.getModeValue() == ChatBypassMode.NCP) {
                  this.onKeyInput(new C08PacketPlayerBlockPlacement(BlockPos.ORIGIN, 255, null, 0.0F, 0.0F, 0.0F));
               } else {
                  this.onKeyInput(
                     new C08PacketPlayerBlockPlacement(new BlockPos(-1, -1, -1), 255, minecraft.thePlayer.getCurrentEquippedItem(), 0.0F, 0.0F, 0.0F)
                  );
               }
            }
            break;
         case 3:
            if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
               if (minecraft.thePlayer.isBlocking() && minecraft.thePlayer.onGround) {
                  switch (this.slimeBounceStage) {
                     case 0:
                        hz.setThirdDouble(hz.getFirstDouble() + 0.24);
                        hz.flag = false;
                        this.slimeBounceStage = 1;
                        break;
                     case 1:
                        hz.setThirdDouble(hz.getFirstDouble() + 0.0626);
                        hz.flag = false;
                        this.slimeBounceStage = 0;
                        break;
                     default:
                        this.slimeBounceStage = 0;
                  }
               } else {
                  this.slimeBounceStage = 0;
               }
            }
      }
   }

   @EventHandler(mc = DoublePacketHolder.class)
   public void onSlowdownMultiplier(DoublePacketHolder ip) {
      ip.setValue(this.slowdownSetting.getNumberValue());
   }

   @EventHandler(mc = PhasedTripleDoubleState.class)
   public void onMovementMultiplier(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES) {
         if (minecraft.thePlayer.isInsideOfMaterial(Material.web) && this.noWebSetting.getBooleanValue()) {
            hA.setFirstValue(hA.getSecondValue() * 2.0);
            hA.setSecondValue(hA.getFirstValue() * 2.0);
         } else if (this.isBoundingBoxOnBlock(minecraft.thePlayer.getEntityBoundingBox(), Blocks.slime_block) && this.slimeBlockSetting.getBooleanValue()) {
            if (Math.abs(minecraft.thePlayer.motionY) < 0.1 && !minecraft.thePlayer.isSneaking()) {
               hA.setFirstValue(hA.getSecondValue() * 3.0);
               hA.setSecondValue(hA.getFirstValue() * 3.0);
            }
         } else if (minecraft.thePlayer.isWet()
            && this.wetGroundSetting.getBooleanValue()
            && !minecraft.thePlayer.isInsideOfMaterial(Material.air)
            && minecraft.thePlayer.ticksExisted % 2 == 0) {
            hA.setFirstValue(hA.getSecondValue() * 2.5);
            hA.setSecondValue(hA.getFirstValue() * 2.5);
         }
      }
   }

   public NoSlow() {
      super("NoSlowDown", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
      this.slowdownSetting = new Setting("Slowdown", this, 1.0, 0.1, 1.0, 0.1);
      this.soulSandSetting = new Setting("Soulsand", this, true);
      this.noWebSetting = new Setting("NoWeb", this, true);
      this.slimeBlockSetting = new Setting("Slime", this, true);
      this.wetGroundSetting = new Setting("Wet", this, true);
      this.setDisplayName("No Slow Down");
   }

   @Override
   public String getSuffix() {
      return this.chatBypassModeSetting.getModeValue().getDisplayName();
   }

   private boolean isBoundingBoxOnBlock(AxisAlignedBB uk, Block lG) {
      BlockUpdateStrategy.getOrdinalTable();
      boolean var4 = false;
      int var5 = MathHelper.floor_double(uk.maxX + 1.0);
      int var6 = MathHelper.floor_double(uk.maxZ + 1.0);
      int var7 = (int)uk.addCoord(0.0, -0.01, 0.0).minY;

      for (int var8 = MathHelper.floor_double(uk.minX); var8 < var5; var8++) {
         for (int var9 = MathHelper.floor_double(uk.minZ); var9 < var6; var9++) {
            Block var10 = minecraft.theWorld.getBlockState(new BlockPos(var8, var7, var9)).getBlock();
            if (var10 != Blocks.air) {
               if (Block.getIdFromBlock(var10) != Block.getIdFromBlock(lG)) {
                  return false;
               }

               var4 = true;
            }
         }
      }

      return var4;
   }
}
