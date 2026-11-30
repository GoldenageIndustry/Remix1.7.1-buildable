package me.remix.module.combat;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.WTapMode;
import me.remix.util.enumval.EnumSprintModeMapping;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.util.MovingObjectPosition;

public final class KnockbackPlus extends ToggleableModule {
   private final Setting<WTapMode> modeSetting = new Setting<>("Mode", this, WTapMode.W_TAP);
   private final Setting packetsSetting = new Setting("Packets", this, 200.0, 50.0, 1000.0, 50.0);

   public KnockbackPlus() {
      super("KnockbackPlus", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.setDisplayName("Knockback+");
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT && iq.getPacket() instanceof C0APacketAnimation) {
         Entity var3 = null;
         KillAura var4 = RemixClientBootstrap.moduleManager.killAura;
         if (var4.targetEntity != null) {
            var3 = var4.targetEntity;
         } else {
            MovingObjectPosition var5 = minecraft.objectMouseOver;
            if (var5 != null) {
               Entity var6 = var5.entityHit;
               if (var6 instanceof EntityLivingBase) {
                  var3 = var6;
               }
            }
         }

         if (var3 != null) {
            EntityPlayerSP var11 = minecraft.thePlayer;
            double var12 = this.packetsSetting.getNumberValue();
            WTapMode var8 = this.modeSetting.getModeValue();
            boolean var9 = var11.getDistanceToEntity(var3) <= var3.width / 2.0F || var11.getEntityBoundingBox().intersectsWith(var3.getEntityBoundingBox());
            switch (EnumSprintModeMapping.ORDINAL_LOOKUP[var8.ordinal()]) {
               case 1:
                  if (var9) {
                     for (int var13 = 0; var13 < var12; var13++) {
                        this.onKeyInput(new C03PacketPlayer(true));
                     }
                  }
                  break;
               case 2:
                  this.onKeyInput(new C0BPacketEntityAction(var11, Action.START_SPRINTING));
                  break;
               case 3:
                  if (var9) {
                     for (int var10 = 0; var10 < var12 / 2.0; var10++) {
                        this.onKeyInput(new C04PacketPlayerPosition(var11.posX, var11.posY - 999.0, var11.posZ, true));
                        this.onKeyInput(new C04PacketPlayerPosition(var11.posX, var11.posY, var11.posZ, true));
                     }
                  }
            }
         }
      }
   }
}
