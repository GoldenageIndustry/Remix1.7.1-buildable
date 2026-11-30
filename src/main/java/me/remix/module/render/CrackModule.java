package me.remix.module.render;

import me.remix.alt.AlteningServiceManager;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.MathUtils;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.security.reflection.StaticFieldAccessor;
import xyz.vladymyr.velix.util.NoArgObjectFactory;

public final class CrackModule extends ToggleableModule {
   private final Setting criticalSetting;
   private final Setting bloodSetting;
   private final Setting enchantmentSetting;
   private final Setting amountSetting = new Setting("Amount", this, 5.0, 1.0, 10.0, 1.0);
   private final Setting hitSoundSetting;

   public CrackModule() {
      super("Crack", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.enchantmentSetting = new Setting("Enchantment", this, true);
      this.criticalSetting = new Setting("Critical", this, false);
      this.bloodSetting = new Setting("Blood", this, true);
      this.hitSoundSetting = new Setting("HitSound", this, true);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (iq.getPacketDirection() == PacketDirection.SENT) {
         if (!(iq.getPacket() instanceof C02PacketUseEntity)) {
            return;
         }

         boolean var3 = this.enchantmentSetting.getBooleanValue();
         boolean var4 = this.criticalSetting.getBooleanValue();
         if (var3 || var4) {
            C02PacketUseEntity var5 = (C02PacketUseEntity)iq.getPacket();
            if (var5.getAction() == Action.ATTACK) {
               Entity var6 = var5.getEntityFromWorld(minecraft.theWorld);
               if (var6 != null) {
                  int var7 = 0;

                  while (var7 < this.amountSetting.getNumberValue()) {
                     if (var3) {
                        minecraft.thePlayer.onEnchantmentCritical(var6);
                     }

                     if (var4) {
                        minecraft.thePlayer.onCriticalHit(var6);
                     }

                     var7++;
                     if (var2 == null) {
                        break;
                     }
                  }
               }
            }
         }

         if (var2 != null) {
            return;
         }
      }

      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S29PacketSoundEffect) {
         S29PacketSoundEffect var8 = (S29PacketSoundEffect)iq.getPacket();
         if (this.bloodSetting.getBooleanValue() && var8.getSoundName().equals("game.player.hurt")) {
            if (var8.getVolume() != 0.0F) {
               Vec3 var9 = new Vec3(var8.getX(), var8.getY(), var8.getZ());
               int var10 = 0;

               while (var10 < this.amountSetting.getNumberValue()) {
                  double var11 = 0.0;

                  while (var11 < 2.0) {
                     minecraft.effectRenderer
                        .spawnEffectParticle(
                           37,
                           var9.xCoord,
                           var9.yCoord + var11,
                           var9.zCoord,
                           MathUtils.nextFloat(),
                           1.0,
                           MathUtils.nextFloat(),
                           Block.getIdFromBlock(Blocks.redstone_block)
                        );
                     var11 += 0.1;
                     if (var2 == null) {
                        break;
                     }
                  }

                  var10++;
                  if (var2 == null) {
                     break;
                  }
               }
            }

            if (this.hitSoundSetting.getBooleanValue()) {
               minecraft.theWorld.playSound(var8.getX(), var8.getY(), var8.getZ(), "dig.stone", 1.0F, 0.8F, false);
            }
         }
      }
   }
}
