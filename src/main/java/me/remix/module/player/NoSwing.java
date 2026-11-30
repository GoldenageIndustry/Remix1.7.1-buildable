package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.AnticheatMode;
import me.remix.util.enumval.PacketAndActionEnumOrdinals;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.EnumFacing;

public final class NoSwing extends ToggleableModule {
   private EnumFacing lastBlockFacing;
   private boolean suppressAnimation;
   private final Setting<AnticheatMode> modeSetting = new Setting<>("Mode", this, AnticheatMode.NCP);

   public NoSwing() {
      super("NoSwing", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("No Swing");
   }

   @Override
   public void onToggle() {
      super.onToggle();
      this.lastBlockFacing = null;
      this.suppressAnimation = false;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      switch (PacketAndActionEnumOrdinals.PACKET_STATE_ORDINALS[iq.getPacketDirection().ordinal()]) {
         case 1:
            Packet var3 = iq.getPacket();
            if (var3 instanceof C02PacketUseEntity) {
               C02PacketUseEntity var4 = (C02PacketUseEntity)var3;
               Entity var5 = var4.getEntityFromWorld(minecraft.theWorld);
               if (var5 != null) {
                  switch (PacketAndActionEnumOrdinals.USE_ENTITY_ACTION_ORDINALS[var4.getAction().ordinal()]) {
                     case 1:
                     case 2:
                        this.suppressAnimation = true;
                        return;
                     case 3:
                        this.onKeyInput(new C0APacketAnimation());
                  }
               }
            } else if (var3 instanceof C07PacketPlayerDigging) {
               C07PacketPlayerDigging var6 = (C07PacketPlayerDigging)var3;
               if (var6.getStatus() == Action.START_DESTROY_BLOCK) {
                  this.lastBlockFacing = var6.getFacing();
                  this.suppressAnimation = true;
               }
            } else if (var3 instanceof C08PacketPlayerBlockPlacement) {
               ItemStack var7 = minecraft.thePlayer.getHeldItem();
               this.suppressAnimation = var7 != null && !(var7.getItem() instanceof ItemBlock);
            } else if (var3 instanceof C0APacketAnimation) {
               switch (PacketAndActionEnumOrdinals.VANILLA_NCP_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
                  case 1:
                     this.suppressAnimation = true;
                     iq.toggle();
                     return;
                  case 2:
                     if (minecraft.playerController.curBlockDamageMP < 0.01F) {
                        this.onKeyInput(var3);
                     } else {
                        this.suppressAnimation = true;
                     }

                     iq.setEnabled(this.suppressAnimation);
               }
            }
            break;
         case 2:
            if (minecraft.playerController.getIsHittingBlock() && this.lastBlockFacing != null) {
               this.onKeyInput(new C07PacketPlayerDigging(Action.ABORT_DESTROY_BLOCK, minecraft.playerController.currentBlock, this.lastBlockFacing));
            }
      }
   }

   public boolean shouldSuppressAnimation() {
      return this.suppressAnimation;
   }
}
